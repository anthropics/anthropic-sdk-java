package com.anthropic.helpers

import com.anthropic.core.JsonObject
import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.messages.BashCodeExecutionToolResultBlock
import com.anthropic.models.messages.CitationCharLocation
import com.anthropic.models.messages.CitationContentBlockLocation
import com.anthropic.models.messages.CitationPageLocation
import com.anthropic.models.messages.CitationsDelta
import com.anthropic.models.messages.CitationsSearchResultLocation
import com.anthropic.models.messages.CitationsWebSearchResultLocation
import com.anthropic.models.messages.CodeExecutionToolResultBlock
import com.anthropic.models.messages.ContainerUploadBlock
import com.anthropic.models.messages.ContentBlock
import com.anthropic.models.messages.InputJsonDelta
import com.anthropic.models.messages.Message
import com.anthropic.models.messages.MessageDeltaUsage
import com.anthropic.models.messages.RawContentBlockDelta
import com.anthropic.models.messages.RawContentBlockDelta.Type.Value as DeltaType
import com.anthropic.models.messages.RawContentBlockStartEvent
import com.anthropic.models.messages.RawMessageStreamEvent
import com.anthropic.models.messages.RedactedThinkingBlock
import com.anthropic.models.messages.ServerToolUseBlock
import com.anthropic.models.messages.SignatureDelta
import com.anthropic.models.messages.StructuredMessage
import com.anthropic.models.messages.TextBlock
import com.anthropic.models.messages.TextCitation
import com.anthropic.models.messages.TextDelta
import com.anthropic.models.messages.TextEditorCodeExecutionToolResultBlock
import com.anthropic.models.messages.ThinkingBlock
import com.anthropic.models.messages.ThinkingDelta
import com.anthropic.models.messages.ToolSearchToolResultBlock
import com.anthropic.models.messages.ToolUseBlock
import com.anthropic.models.messages.Usage
import com.anthropic.models.messages.WebFetchToolResultBlock
import com.anthropic.models.messages.WebSearchToolResultBlock
import com.fasterxml.jackson.databind.node.ObjectNode

/** Checks if a content block is one that tracks tool input via input_json_delta events */
@JvmSynthetic
internal fun ContentBlock.tracksToolInput(): Boolean = isToolUse() || isServerToolUse()

/**
 * An accumulator that constructs a [Message] from a sequence of streamed events. Pass all events
 * from the `message_start` event to the `message_stop` event to [accumulate] and then call
 * [message] to get the final accumulated message. The final [Message] will be similar to what would
 * have been received had the non-streaming API been used.
 *
 * A [MessageAccumulator] may only be used to accumulate _one_ message. To accumulate another
 * message, create another instance of [MessageAccumulator].
 */
class MessageAccumulator private constructor() {
    /**
     * The final accumulated message. Created from the [messageBuilder] when the `message_stop`
     * event is notified.
     */
    private var message: Message? = null

    /**
     * The message builder used to accumulate the message details. Created when the `message_start`
     * event is notified.
     */
    private var messageBuilder: Message.Builder? = null

    /**
     * The message usage that accumulates the details of input and output tokens used when creating
     * the message. Created when the `message_start` event is notified.
     */
    private var messageUsage: Usage? = null

    /**
     * The indexed collection of content blocks accumulated so far. As `content_block_delta` events
     * are received, immutable elements here may be replaced with updated instances that hold the
     * latest accumulation. The keys correspond to the `index` identified in each of the
     * `content_block_delta` events.
     */
    private val messageContent: MutableMap<Long, ContentBlock> = mutableMapOf()

    /**
     * Accumulations of partial JSON strings from `tool_use` content block deltas to form complete
     * strings on the `content_block_stop` events, as valid JSON strings are required before each
     * final `tool_use` content block can be created. Only on the `content_block_stop` events are
     * such blocks created (based on the blocks from the `content_block_start` events); there are
     * _no_ incremental updates to the starting content blocks as the `tool_use` delta events are
     * notified. The keys correspond to the `index` identified in each of the `content_block_delta`
     * events.
     */
    private val messageContentInputJson: MutableMap<Long, StringBuilder> = mutableMapOf()

    /**
     * Text and thinking delta strings buffered per content block index. The buffer is folded into
     * the content block once, when the block stops, so accumulation stays linear in the streamed
     * text rather than re-copying the block's whole text for every delta. The keys correspond to
     * the `index` identified in each of the `content_block_delta` events.
     */
    private val messageContentDeltaText: MutableMap<Long, StringBuilder> = mutableMapOf()

    companion object {
        private val JSON_MAPPER = jsonMapper()

        @JvmStatic fun create() = MessageAccumulator()

        @JvmSynthetic
        internal fun mergeMessageUsage(usage: Usage, deltaUsage: MessageDeltaUsage): Usage {
            val builder = usage.toBuilder()

            // Each `message_delta` usage value is a cumulative whole-message total, so it
            // overwrites (never adds to) the accumulated value. A counter that does not apply to
            // the response is omitted from the event, in which case the `message_start` value
            // stands.
            if (!deltaUsage._outputTokens().isMissing()) {
                builder.outputTokens(deltaUsage.outputTokens())
            }

            deltaUsage.inputTokens().ifPresent { builder.inputTokens(it) }
            deltaUsage.cacheCreationInputTokens().ifPresent { builder.cacheCreationInputTokens(it) }
            deltaUsage.cacheReadInputTokens().ifPresent { builder.cacheReadInputTokens(it) }
            deltaUsage.serverToolUse().ifPresent { builder.serverToolUse(it) }
            deltaUsage.outputTokensDetails().ifPresent { builder.outputTokensDetails(it) }

            return builder.build()
        }

        @JvmSynthetic
        internal fun mergeTextDelta(
            contentBlock: ContentBlock,
            textDelta: TextDelta,
        ): ContentBlock = mergeText(contentBlock, textDelta.text())

        @JvmSynthetic
        internal fun mergeText(contentBlock: ContentBlock, text: String): ContentBlock {
            require(contentBlock.isText()) { "Content block is not a text block." }
            val oldTextBlock = contentBlock.asText()
            val newTextBlock =
                oldTextBlock
                    .toBuilder()
                    .text(oldTextBlock.text() + text)
                    // A streamed `content_block_start` payload omits the `citations` field, but
                    // `toBuilder()` drops a missing `citations` while `build()` requires it to be
                    // set — carry the raw field through so the rebuild does not throw.
                    .citations(oldTextBlock._citations())
                    .build()

            return ContentBlock.ofText(newTextBlock)
        }

        @JvmSynthetic
        internal fun mergeCitationsDelta(
            contentBlock: ContentBlock,
            citationsDelta: CitationsDelta,
        ): ContentBlock {
            require(contentBlock.isText()) { "Content block is not a text block." }
            val oldTextBlock = contentBlock.asText()
            val newTextBlock =
                oldTextBlock
                    .toBuilder()
                    .addCitation(citationsDeltaToTextCitation(citationsDelta))
                    .build()

            return ContentBlock.ofText(newTextBlock)
        }

        @JvmSynthetic
        internal fun mergeThinkingDelta(
            contentBlock: ContentBlock,
            thinkingDelta: ThinkingDelta,
        ): ContentBlock = mergeThinking(contentBlock, thinkingDelta.thinking())

        @JvmSynthetic
        internal fun mergeThinking(contentBlock: ContentBlock, thinking: String): ContentBlock {
            require(contentBlock.isThinking()) { "Content block is not a thinking block." }
            val oldThinkingBlock = contentBlock.asThinking()
            val newThinkingBlock =
                oldThinkingBlock
                    .toBuilder()
                    .thinking(oldThinkingBlock.thinking() + thinking)
                    .build()

            return ContentBlock.ofThinking(newThinkingBlock)
        }

        @JvmSynthetic
        internal fun mergeSignatureDelta(
            contentBlock: ContentBlock,
            signatureDelta: SignatureDelta,
        ): ContentBlock {
            // Anthropic Streaming Messages API: "For thinking content, a special `signature_delta`
            // event is sent just before the `content_block_stop` event. This signature is used to
            // verify the integrity of the thinking block."
            //
            // Therefore, the "merge" here does not concatenate with the existing value of the
            // `signature` on the `oldThinkingBlock`; the signature is simply set from the given
            // `signatureDelta`, as there will be only one such delta for the content block.
            require(contentBlock.isThinking()) { "Content block is not a thinking block." }
            val oldThinkingBlock = contentBlock.asThinking()
            val newThinkingBlock =
                oldThinkingBlock.toBuilder().signature(signatureDelta.signature()).build()

            return ContentBlock.ofThinking(newThinkingBlock)
        }

        private fun mergeIntoUnknownBlock(
            contentBlock: ContentBlock,
            delta: RawContentBlockDelta,
        ): ContentBlock =
            contentBlock.withJson {
                when (delta.type().value()) {
                    DeltaType.TEXT_DELTA ->
                        put("text", path("text").asText("") + delta.asText().text())
                    DeltaType.THINKING_DELTA ->
                        put("thinking", path("thinking").asText("") + delta.asThinking().thinking())
                    DeltaType.SIGNATURE_DELTA -> put("signature", delta.asSignature().signature())
                    DeltaType.CITATIONS_DELTA ->
                        putPOJO("citations", path("citations") + delta.asCitations().citation())
                    DeltaType.INPUT_JSON_DELTA,
                    DeltaType._UNKNOWN -> {}
                }
            }

        private fun ContentBlock.isUnknown(): Boolean = _json().isPresent

        private fun ContentBlock.withJson(edit: ObjectNode.() -> Unit): ContentBlock =
            JSON_MAPPER.convertValue(
                JSON_MAPPER.valueToTree<ObjectNode>(this).apply(edit),
                ContentBlock::class.java,
            )

        @JvmSynthetic
        internal fun citationsDeltaToTextCitation(citationsDelta: CitationsDelta) =
            // A `CitationsDelta` only holds _one_ citation.
            citationsDelta
                .citation()
                .accept(
                    object : CitationsDelta.Citation.Visitor<TextCitation> {
                        override fun visitCharLocation(charLocation: CitationCharLocation) =
                            TextCitation.ofCharLocation(charLocation)

                        override fun visitPageLocation(pageLocation: CitationPageLocation) =
                            TextCitation.ofPageLocation(pageLocation)

                        override fun visitContentBlockLocation(
                            contentBlockLocation: CitationContentBlockLocation
                        ) = TextCitation.ofContentBlockLocation(contentBlockLocation)

                        override fun visitWebSearchResultLocation(
                            webSearchResultLocation: CitationsWebSearchResultLocation
                        ) = TextCitation.ofWebSearchResultLocation(webSearchResultLocation)

                        override fun visitSearchResultLocation(
                            searchResultLocation: CitationsSearchResultLocation
                        ) = TextCitation.ofSearchResultLocation(searchResultLocation)

                        override fun unknown(json: JsonValue?): TextCitation =
                            JSON_MAPPER.convertValue(json, TextCitation::class.java)
                    }
                )
    }

    /**
     * Gets the final accumulated message. Until the `message_stop` event has been received, a
     * message will not be available. Wait until all events have been handled by [accumulate] before
     * calling this method.
     *
     * @throws IllegalStateException If called before the `message_stop` event has been accumulated.
     */
    fun message() = checkNotNull(message) { "'message_stop' event not yet received." }

    /**
     * The message as far as the events have delivered it, for the SDK's own tracing: the final
     * message once the `message_stop` event has been accumulated; before that, the message of the
     * `message_start` event with the usage and the stop reason of the `message_delta` events so
     * far, and the content blocks as far as their events have arrived; and `null` before the
     * `message_start` event. A `tool_use` block has the `input` of its `content_block_start` event
     * until its `content_block_stop` event. Reading it changes nothing of what is accumulated.
     */
    @JvmSynthetic
    internal fun partialMessage(): Message? =
        message ?: messageBuilder?.content(contentSoFar())?.usage(requireMessageUsage())?.build()

    /**
     * Gets the final accumulated message wrapped in a [StructuredMessage] that provides type-safe
     * access to structured output content. Until the `message_stop` event has been received, a
     * message will not be available. Wait until all events have been handled by [accumulate] before
     * calling this method.
     *
     * @param T The type of the class to which the JSON data in the response will be deserialized.
     * @param outputType The class object for the output type.
     * @throws IllegalStateException If called before the `message_stop` event has been accumulated.
     */
    fun <T : Any> message(outputType: Class<T>): StructuredMessage<T> =
        StructuredMessage(outputType, message())

    /**
     * Accumulates a streamed event and uses it to construct a [Message]. When all events, including
     * the `message_stop` event, have been accumulated, the message can be retrieved by calling
     * [message]. An event the accumulator doesn't handle is ignored.
     *
     * @return The given [event] for convenience, such as when chaining method calls.
     * @throws AnthropicInvalidDataException If [accumulate] is called again after the final
     *   `message_stop` event has been accumulated. A [MessageAccumulator] can only be used to
     *   accumulate a single [Message].
     */
    fun accumulate(event: RawMessageStreamEvent): RawMessageStreamEvent {
        when {
            event.isMessageStart() ->
                event.asMessageStart().requireNotStopped { messageStart ->
                    if (messageBuilder != null) {
                        throw AnthropicInvalidDataException(
                            "'message_start' event already received."
                        )
                    }
                    messageBuilder = messageStart.message().toBuilder()
                    messageUsage = messageStart.message().usage()
                }

            event.isMessageDelta() ->
                event.asMessageDelta().requireNotStopped { messageDelta ->
                    val delta = messageDelta.delta()

                    // The Anthropic API allows that there may be "one or more `message_delta`
                    // events". Here, the interpretation is that if multiple `message_delta` events
                    // have a `stop_reason`, only the last encountered non-missing `stop_reason`
                    // value will survive, which may be an _explicit_ `null` value.
                    if (delta._stopReason().isNull()) {
                        requireMessageBuilder().stopReason(null)
                    } else if (!delta._stopReason().isMissing()) {
                        requireMessageBuilder().stopReason(delta.stopReason())
                    }

                    if (delta._stopDetails().isNull()) {
                        requireMessageBuilder().stopDetails(null)
                    } else if (!delta._stopDetails().isMissing()) {
                        requireMessageBuilder().stopDetails(delta.stopDetails().get())
                    }

                    // The same applies to the `stop_sequence` string; only the last value will
                    // survive; multiple `stop_sequence` string values from multiple events are
                    // _not_ concatenated.
                    if (delta._stopSequence().isNull()) {
                        requireMessageBuilder().stopSequence(null)
                    } else if (!delta._stopSequence().isMissing()) {
                        requireMessageBuilder().stopSequence(delta.stopSequence().get())
                    }

                    // The container is reported only when one ran, and only on this event, so an
                    // absent value must leave the accumulated value alone.
                    if (delta.container().isPresent) {
                        requireMessageBuilder().container(delta.container().get())
                    }

                    // Ensure we properly update the usage information from the delta event
                    messageUsage = mergeMessageUsage(requireMessageUsage(), messageDelta.usage())
                }

            event.isMessageStop() ->
                event.asMessageStop().requireNotStopped {
                    // A content block that never received its `content_block_stop` event still
                    // needs its buffered delta text folded in.
                    for (index in messageContentDeltaText.keys.toList()) {
                        messageContent[index]?.let {
                            messageContent[index] = foldDeltaText(index, it)
                        }
                    }

                    message =
                        requireMessageBuilder()
                            // The indexed content block map is converted to a list with the blocks
                            // in the indexed order. If there are gaps in the indexes, then the
                            // indexes of the final list of content blocks will not correspond to
                            // the indexes of the map entries. However, gaps are not expected and
                            // what the event indexes were does not matter for the content blocks in
                            // the final message; it only matters that the relative order of the
                            // content blocks is preserved.
                            .content(messageContent.entries.sortedBy { it.key }.map { it.value })
                            .usage(requireMessageUsage())
                            .build()
                    messageBuilder = null
                }

            event.isContentBlockStart() ->
                event.asContentBlockStart().requireNotStopped { contentBlockStart ->
                    val index = contentBlockStart.index()

                    if (messageContent[index] != null) {
                        throw AnthropicInvalidDataException(
                            "Content block already started for index $index."
                        )
                    }

                    messageContent[index] =
                        contentBlockStart
                            .contentBlock()
                            .accept(
                                object :
                                    RawContentBlockStartEvent.ContentBlock.Visitor<ContentBlock> {
                                    override fun visitText(text: TextBlock) =
                                        ContentBlock.ofText(text)

                                    override fun visitToolUse(toolUse: ToolUseBlock) =
                                        ContentBlock.ofToolUse(toolUse)

                                    override fun visitServerToolUse(
                                        serverToolUse: ServerToolUseBlock
                                    ): ContentBlock = ContentBlock.ofServerToolUse(serverToolUse)

                                    override fun visitWebSearchToolResult(
                                        webSearchToolResult: WebSearchToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofWebSearchToolResult(webSearchToolResult)

                                    override fun visitWebFetchToolResult(
                                        webFetchToolResult: WebFetchToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofWebFetchToolResult(webFetchToolResult)

                                    override fun visitCodeExecutionToolResult(
                                        codeExecutionToolResult: CodeExecutionToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofCodeExecutionToolResult(
                                            codeExecutionToolResult
                                        )

                                    override fun visitTextEditorCodeExecutionToolResult(
                                        textEditorCodeExecutionToolResult:
                                            TextEditorCodeExecutionToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofTextEditorCodeExecutionToolResult(
                                            textEditorCodeExecutionToolResult
                                        )

                                    override fun visitToolSearchToolResult(
                                        toolSearchToolResult: ToolSearchToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofToolSearchToolResult(toolSearchToolResult)

                                    override fun visitContainerUpload(
                                        containerUpload: ContainerUploadBlock
                                    ): ContentBlock =
                                        ContentBlock.ofContainerUpload(containerUpload)

                                    override fun visitThinking(thinking: ThinkingBlock) =
                                        ContentBlock.ofThinking(thinking)

                                    override fun visitBashCodeExecutionToolResult(
                                        bashCodeExecutionToolResult:
                                            BashCodeExecutionToolResultBlock
                                    ): ContentBlock =
                                        ContentBlock.ofBashCodeExecutionToolResult(
                                            bashCodeExecutionToolResult
                                        )

                                    // Anthropic Extended Thinking API specification:
                                    // "`redacted_thinking` blocks will not have any deltas
                                    // associated and will be sent as a single event."
                                    override fun visitRedactedThinking(
                                        redactedThinking: RedactedThinkingBlock
                                    ) = ContentBlock.ofRedactedThinking(redactedThinking)

                                    // A block type newer than this SDK is kept as raw JSON, as it
                                    // would be in the non-streaming message.
                                    override fun unknown(json: JsonValue?): ContentBlock =
                                        JSON_MAPPER.convertValue(json, ContentBlock::class.java)
                                }
                            )
                }

            event.isContentBlockDelta() ->
                event.asContentBlockDelta().requireNotStopped { contentBlockDelta ->
                    val index = contentBlockDelta.index()
                    val oldContentBlock =
                        messageContent[index]
                            ?: throw AnthropicInvalidDataException(
                                "Content block not started for index $index."
                            )

                    if (oldContentBlock.isUnknown() && !contentBlockDelta.delta().isInputJson()) {
                        messageContent[index] =
                            mergeIntoUnknownBlock(oldContentBlock, contentBlockDelta.delta())
                        return event
                    }

                    messageContent[index] =
                        contentBlockDelta
                            .delta()
                            .accept(
                                object : RawContentBlockDelta.Visitor<ContentBlock> {
                                    override fun visitText(text: TextDelta) = run {
                                        require(oldContentBlock.isText()) {
                                            "Content block is not a text block."
                                        }
                                        messageContentDeltaText
                                            .getOrPut(index) { StringBuilder() }
                                            .append(text.text())
                                        oldContentBlock // Text is folded in on the stop event.
                                    }

                                    override fun visitInputJson(inputJson: InputJsonDelta) = run {
                                        messageContentInputJson
                                            .getOrPut(index) { StringBuilder() }
                                            .append(inputJson.partialJson())

                                        oldContentBlock // Unchanged until stop event.
                                    }

                                    override fun visitCitations(citations: CitationsDelta) =
                                        mergeCitationsDelta(oldContentBlock, citations)

                                    override fun visitThinking(thinking: ThinkingDelta) = run {
                                        require(oldContentBlock.isThinking()) {
                                            "Content block is not a thinking block."
                                        }
                                        messageContentDeltaText
                                            .getOrPut(index) { StringBuilder() }
                                            .append(thinking.thinking())
                                        oldContentBlock // Text is folded in on the stop event.
                                    }

                                    override fun visitSignature(signature: SignatureDelta) =
                                        mergeSignatureDelta(oldContentBlock, signature)

                                    override fun unknown(json: JsonValue?) = oldContentBlock
                                }
                            )
                }

            event.isContentBlockStop() ->
                event.asContentBlockStop().requireNotStopped { contentBlockStop ->
                    val index = contentBlockStop.index()

                    // Check only that there was a corresponding `content_block_start` event with
                    // the same index as this `content_block_stop` event. There are no "subtypes" of
                    // a `RawContentBlockStopEvent` as there are for the corresponding start and
                    // delta events. It is not possible to validate that the `type` of this event is
                    // the expected one for the accumulated content with the same `index`, as the
                    // type is always just `content_block_stop`.
                    val startedContentBlock =
                        messageContent[index]
                            ?: throw AnthropicInvalidDataException(
                                "Content block not started for index $index."
                            )
                    val oldContentBlock = foldDeltaText(index, startedContentBlock)
                    messageContent[index] = oldContentBlock

                    // The `content_block_stop` event for most content block types can be ignored,
                    // as it carries no data. Where the `index` corresponds to a `tool_use` content
                    // block, the partial JSON that was concatenated from each delta can now be used
                    // to update the final `tool_use` content block.
                    val inputJson = messageContentInputJson[index]?.toString()

                    // A block with no deltas was streamed whole: its start event has the `input`.
                    if (
                        (oldContentBlock.tracksToolInput() || oldContentBlock.isUnknown()) &&
                            inputJson != null
                    ) {
                        // Anthropic Streaming Messages API: "the final `tool_use.input` is always
                        // an _object_." However, if a tool function has no arguments, the
                        // concatenated `inputJson` can be an empty string. In that case, interpret
                        // it as an empty object.
                        val parsedInput =
                            if (inputJson.trim() == "") JsonObject.of(emptyMap())
                            else
                                try {
                                    JSON_MAPPER.readValue(inputJson, JsonObject::class.java)
                                } catch (e: Exception) {
                                    // A stream cut off mid tool call (e.g. by `max_tokens`)
                                    // legally ends on a fragment that can never parse. Keep the
                                    // start block's empty-object input rather than throw, so the
                                    // caller still gets a message whose `stop_reason` explains
                                    // the truncation.
                                    JsonObject.of(emptyMap())
                                }

                        messageContent[index] =
                            when {
                                oldContentBlock.isToolUse() ->
                                    ContentBlock.ofToolUse(
                                        oldContentBlock
                                            .asToolUse()
                                            .toBuilder()
                                            .input(parsedInput)
                                            .build()
                                    )
                                oldContentBlock.isServerToolUse() ->
                                    ContentBlock.ofServerToolUse(
                                        oldContentBlock
                                            .asServerToolUse()
                                            .toBuilder()
                                            .input(parsedInput)
                                            .build()
                                    )
                                else -> oldContentBlock.withJson { putPOJO("input", parsedInput) }
                            }
                    }
                }
            else -> {}
        }

        return event
    }

    /**
     * Returns [contentBlock] with any buffered `text_delta`/`thinking_delta` text for [index]
     * folded in, clearing the buffer. Deltas are buffered only after the block type is checked, so
     * the block is a text block or a thinking block whenever a buffer exists.
     */
    private fun foldDeltaText(index: Long, contentBlock: ContentBlock): ContentBlock =
        withDeltaText(contentBlock, messageContentDeltaText.remove(index))

    /** Returns [contentBlock] with [deltaText], its buffered delta text if it has any, appended. */
    private fun withDeltaText(contentBlock: ContentBlock, deltaText: StringBuilder?): ContentBlock =
        when {
            deltaText == null -> contentBlock
            contentBlock.isText() -> mergeText(contentBlock, deltaText.toString())
            contentBlock.isThinking() -> mergeThinking(contentBlock, deltaText.toString())
            else -> contentBlock
        }

    /**
     * The content blocks so far in the indexed order, each with the delta text that it has buffered
     * until its `content_block_stop` event. The buffers stay as they are.
     */
    private fun contentSoFar(): List<ContentBlock> =
        messageContent.entries
            .sortedBy { it.key }
            .map { (index, contentBlock) ->
                withDeltaText(contentBlock, messageContentDeltaText[index])
            }

    private inline fun <T> T.requireNotStopped(block: (T) -> Unit) {
        if (message != null) {
            throw AnthropicInvalidDataException("'message_stop' event already received.")
        }
        block(this)
    }

    private fun requireMessageBuilder() =
        messageBuilder ?: throw AnthropicInvalidDataException("'message_start' event not received.")

    private fun requireMessageUsage() =
        messageUsage ?: throw AnthropicInvalidDataException("'message_start' event not received.")
}
