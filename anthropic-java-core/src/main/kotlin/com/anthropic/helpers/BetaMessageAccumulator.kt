package com.anthropic.helpers

import com.anthropic.core.JsonObject
import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.messages.*
import com.anthropic.models.beta.messages.BetaContentBlock.Type.Value as BlockType
import com.anthropic.models.beta.messages.BetaRawContentBlockDelta.Type.Value as DeltaType
import com.fasterxml.jackson.databind.node.ObjectNode

/** Checks if a content block is one that tracks tool input via input_json_delta events */
@JvmSynthetic
internal fun BetaContentBlock.tracksToolInput(): Boolean =
    isToolUse() || isServerToolUse() || isMcpToolUse()

/**
 * An accumulator that constructs a [BetaMessage] from a sequence of streamed events. Pass all
 * events from the `message_start` event to the `message_stop` event to [accumulate] and then call
 * [message] to get the final accumulated message. The final [BetaMessage] will be similar to what
 * would have been received had the non-streaming API been used.
 *
 * With `resumption` enabled, a block that was cut off is in [BetaMessage.incompleteContent], not
 * [BetaMessage.content]. If [BetaIncompleteContentBlock] has no form for its type, it is in
 * neither.
 *
 * A [BetaMessageAccumulator] may only be used to accumulate _one_ message. To accumulate another
 * message, create another instance of [BetaMessageAccumulator].
 */
class BetaMessageAccumulator private constructor() {
    /**
     * The final accumulated message. Created from the [messageBuilder] when the `message_stop`
     * event is notified.
     */
    private var message: BetaMessage? = null

    /**
     * The message builder used to accumulate the message details. Created when the `message_start`
     * event is notified.
     */
    private var messageBuilder: BetaMessage.Builder? = null

    /**
     * The message usage that accumulates the details of input and output tokens used when creating
     * the message. Created when the `message_start` event is notified.
     */
    private var messageUsage: BetaUsage? = null

    /**
     * The indexed collection of content blocks accumulated so far. As `content_block_delta` events
     * are received, immutable elements here may be replaced with updated instances that hold the
     * latest accumulation. The keys correspond to the `index` identified in each of the
     * `content_block_delta` events.
     */
    private val messageContent: MutableMap<Long, BetaContentBlock> = mutableMapOf()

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

    /** The indexes of the content blocks whose `content_block_stop` event has been accumulated. */
    private val stoppedContentIndexes: MutableSet<Long> = mutableSetOf()

    private var hasIncompleteContent = false

    companion object {
        private val JSON_MAPPER = jsonMapper()

        @JvmStatic fun create() = BetaMessageAccumulator()

        @JvmSynthetic
        internal fun mergeMessageUsage(
            usage: BetaUsage,
            deltaUsage: BetaMessageDeltaUsage,
        ): BetaUsage {
            val builder = usage.toBuilder()

            // A `message_start` usage omits `iterations` (the server sends it only under its
            // gating betas), but `toBuilder()` drops a missing `iterations` while `build()`
            // requires it to be set — carry the raw field through so the rebuild does not throw.
            builder.iterations(usage._iterations())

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
            deltaUsage.fallbackCredit().ifPresent { builder.fallbackCredit(it) }
            deltaUsage.iterations().ifPresent { deltaIterations ->
                builder.iterations(
                    deltaIterations.map { deltaIteration ->
                        // Convert between the structurally identical per-type unions via JSON so
                        // every variant survives — including variants unknown to the union (e.g.
                        // fallback iteration types), which both unions carry as raw values.
                        JSON_MAPPER.convertValue(deltaIteration, BetaUsage.Iteration::class.java)
                    }
                )
            }

            return builder.build()
        }

        @JvmSynthetic
        internal fun mergeTextDelta(
            contentBlock: BetaContentBlock,
            textDelta: BetaTextDelta,
        ): BetaContentBlock = mergeText(contentBlock, textDelta.text())

        @JvmSynthetic
        internal fun mergeText(contentBlock: BetaContentBlock, text: String): BetaContentBlock {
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

            return BetaContentBlock.ofText(newTextBlock)
        }

        @JvmSynthetic
        internal fun mergeCitationsDelta(
            contentBlock: BetaContentBlock,
            citationsDelta: BetaCitationsDelta,
        ): BetaContentBlock {
            require(contentBlock.isText()) { "Content block is not a text block." }
            val oldTextBlock = contentBlock.asText()
            val newTextBlock =
                oldTextBlock
                    .toBuilder()
                    .addCitation(citationsDeltaToTextCitation(citationsDelta))
                    .build()

            return BetaContentBlock.ofText(newTextBlock)
        }

        @JvmSynthetic
        internal fun mergeThinkingDelta(
            contentBlock: BetaContentBlock,
            thinkingDelta: BetaThinkingDelta,
        ): BetaContentBlock = mergeThinking(contentBlock, thinkingDelta.thinking())

        @JvmSynthetic
        internal fun mergeThinking(
            contentBlock: BetaContentBlock,
            thinking: String,
        ): BetaContentBlock {
            require(contentBlock.isThinking()) { "Content block is not a thinking block." }
            val oldThinkingBlock = contentBlock.asThinking()
            val newThinkingBlock =
                oldThinkingBlock
                    .toBuilder()
                    .thinking(oldThinkingBlock.thinking() + thinking)
                    .build()

            return BetaContentBlock.ofThinking(newThinkingBlock)
        }

        @JvmSynthetic
        internal fun mergeSignatureDelta(
            contentBlock: BetaContentBlock,
            signatureDelta: BetaSignatureDelta,
        ): BetaContentBlock {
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

            return BetaContentBlock.ofThinking(newThinkingBlock)
        }

        @JvmSynthetic
        internal fun mergeCompactionDelta(
            contentBlock: BetaContentBlock,
            compactionDelta: BetaCompactionContentBlockDelta,
        ): BetaContentBlock {
            require(contentBlock.isCompaction()) { "Content block is not a compaction block." }
            val oldCompactionBlock = contentBlock.asCompaction()
            val newCompactionBlock =
                oldCompactionBlock
                    .toBuilder()
                    .content(compactionDelta.content())
                    .encryptedContent(compactionDelta.encryptedContent())
                    .build()

            return BetaContentBlock.ofCompaction(newCompactionBlock)
        }

        private fun toIncompleteContentBlock(
            contentBlock: BetaContentBlock,
            partialJson: String,
        ): BetaIncompleteContentBlock? {
            val json = JSON_MAPPER.valueToTree<ObjectNode>(contentBlock)
            when (contentBlock.type().value()) {
                BlockType.TEXT -> if (json.path("citations").isEmpty) json.putNull("citations")
                BlockType.THINKING -> json.remove("signature")
                BlockType.TOOL_USE,
                BlockType.SERVER_TOOL_USE,
                BlockType.MCP_TOOL_USE -> {
                    json.remove("input")
                    json.put("partial_json", partialJson)
                    json.replace("tool_use_id", json.remove("id"))
                }
                else -> return null
            }
            json.put("type", "incomplete_" + contentBlock.type().asString())
            return JSON_MAPPER.treeToValue(json, BetaIncompleteContentBlock::class.java)
        }

        private fun mergeIntoUnknownBlock(
            contentBlock: BetaContentBlock,
            delta: BetaRawContentBlockDelta,
        ): BetaContentBlock =
            contentBlock.withJson {
                when (delta.type().value()) {
                    DeltaType.TEXT_DELTA ->
                        put("text", path("text").asText("") + delta.asText().text())
                    DeltaType.THINKING_DELTA ->
                        put("thinking", path("thinking").asText("") + delta.asThinking().thinking())
                    DeltaType.SIGNATURE_DELTA -> put("signature", delta.asSignature().signature())
                    DeltaType.CITATIONS_DELTA ->
                        putPOJO("citations", path("citations") + delta.asCitations().citation())
                    DeltaType.COMPACTION_DELTA -> {
                        val compaction = delta.asCompaction()
                        compaction.content().ifPresent { put("content", it) }
                        compaction.encryptedContent().ifPresent { put("encrypted_content", it) }
                    }
                    DeltaType.INPUT_JSON_DELTA,
                    DeltaType._UNKNOWN -> {}
                }
            }

        private fun BetaContentBlock.isUnknown(): Boolean = _json().isPresent

        private fun BetaContentBlock.withJson(edit: ObjectNode.() -> Unit): BetaContentBlock =
            JSON_MAPPER.convertValue(
                JSON_MAPPER.valueToTree<ObjectNode>(this).apply(edit),
                BetaContentBlock::class.java,
            )

        @JvmSynthetic
        internal fun citationsDeltaToTextCitation(citationsDelta: BetaCitationsDelta) =
            // A `CitationsDelta` only holds _one_ citation.
            citationsDelta
                .citation()
                .accept(
                    object : BetaCitationsDelta.Citation.Visitor<BetaTextCitation> {
                        override fun visitCharLocation(charLocation: BetaCitationCharLocation) =
                            BetaTextCitation.ofCharLocation(charLocation)

                        override fun visitPageLocation(pageLocation: BetaCitationPageLocation) =
                            BetaTextCitation.ofPageLocation(pageLocation)

                        override fun visitContentBlockLocation(
                            contentBlockLocation: BetaCitationContentBlockLocation
                        ) = BetaTextCitation.ofContentBlockLocation(contentBlockLocation)

                        override fun visitWebSearchResultLocation(
                            webSearchResultLocation: BetaCitationsWebSearchResultLocation
                        ) = BetaTextCitation.ofWebSearchResultLocation(webSearchResultLocation)

                        override fun visitSearchResultLocation(
                            searchResultLocation: BetaCitationSearchResultLocation
                        ): BetaTextCitation =
                            BetaTextCitation.ofSearchResultLocation(searchResultLocation)

                        override fun unknown(json: JsonValue?): BetaTextCitation =
                            JSON_MAPPER.convertValue(json, BetaTextCitation::class.java)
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
    internal fun partialMessage(): BetaMessage? =
        message ?: messageBuilder?.content(contentSoFar())?.usage(requireMessageUsage())?.build()

    /**
     * Gets the final accumulated message with support for structured outputs. Until the last event
     * has been accumulated, a [StructuredMessage] will not be available. Wait until all events have
     * been handled by [accumulate] before calling this method. See that method for more details on
     * how the last event is detected. See the
     * [SDK documentation](https://platform.claude.com/docs/en/cli-sdks-libraries/sdks/java#structured-outputs)
     * for more details and example code.
     *
     * @param outputType The Java class from which the JSON schema in the request was derived. The
     *   output JSON conforming to that schema can be converted automatically back to an instance of
     *   that Java class by the [StructuredTextBlock].
     * @throws IllegalStateException If called before the last event has been accumulated.
     * @throws AnthropicInvalidDataException If the JSON data cannot be parsed to an instance of the
     *   [outputType] class.
     */
    fun <T : Any> message(outputType: Class<T>) = StructuredMessage(outputType, message())

    /**
     * Returns the message so far, or `null` before `message_start` and after `message_stop`. It
     * holds the content blocks that finished and the text of an unfinished text block after them.
     * Any other unfinished block is left out, so it never holds an unfinished tool call.
     */
    @JvmSynthetic
    internal fun sendablePartialMessage(): BetaMessage? {
        val builder = messageBuilder ?: return null
        val usage = messageUsage ?: return null

        val blocks = messageContent.entries.sortedBy { it.key }
        val finished = blocks.filter { it.key in stoppedContentIndexes }
        val lastFinished = finished.lastOrNull()?.key ?: -1L
        val openText =
            blocks
                .firstOrNull { it.key !in stoppedContentIndexes }
                ?.takeIf { it.key > lastFinished && it.value.isText() }
                ?.let { (index, block) ->
                    val text = messageContentDeltaText[index]?.toString().orEmpty()
                    if (text.isEmpty()) block else mergeText(block, text)
                }
                ?.takeIf { it.asText().text().isNotEmpty() }

        return builder
            .build()
            .toBuilder()
            .content(finished.map { it.value } + listOfNotNull(openText))
            .usage(usage)
            .build()
    }

    /**
     * Accumulates a streamed event and uses it to construct a [BetaMessage]. When all events,
     * including the `message_stop` event, have been accumulated, the message can be retrieved by
     * calling [message]. An event the accumulator doesn't handle is ignored.
     *
     * @return The given [event] for convenience, such as when chaining method calls.
     * @throws AnthropicInvalidDataException If [accumulate] is called again after the final
     *   `message_stop` event has been accumulated. A [BetaMessageAccumulator] can only be used to
     *   accumulate a single [BetaMessage].
     */
    fun accumulate(event: BetaRawMessageStreamEvent): BetaRawMessageStreamEvent {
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

                    if (delta.container().isPresent) {
                        requireMessageBuilder().container(delta.container().get())
                    }

                    if (messageDelta.contextManagement().isPresent()) {
                        requireMessageBuilder()
                            .contextManagement(messageDelta.contextManagement().get())
                    }

                    // Only sent on `message_delta` after a mid-stream model fallback, in which case
                    // it replaces the value from `message_start`.
                    if (messageDelta.inputTransformations().isPresent) {
                        requireMessageBuilder()
                            .inputTransformations(messageDelta.inputTransformations().get())
                    }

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

                    val contentBlock =
                        contentBlockStart
                            .contentBlock()
                            .accept(
                                object :
                                    BetaRawContentBlockStartEvent.ContentBlock.Visitor<
                                        BetaContentBlock
                                    > {
                                    override fun visitText(text: BetaTextBlock) =
                                        BetaContentBlock.ofText(text)

                                    override fun visitToolUse(toolUse: BetaToolUseBlock) =
                                        BetaContentBlock.ofToolUse(toolUse)

                                    override fun visitServerToolUse(
                                        serverToolUse: BetaServerToolUseBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofServerToolUse(serverToolUse)

                                    override fun visitWebSearchToolResult(
                                        webSearchToolResult: BetaWebSearchToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofWebSearchToolResult(webSearchToolResult)

                                    override fun visitWebFetchToolResult(
                                        webFetchToolResult: BetaWebFetchToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofWebFetchToolResult(webFetchToolResult)

                                    override fun visitAdvisorToolResult(
                                        advisorToolResult: BetaAdvisorToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofAdvisorToolResult(advisorToolResult)

                                    override fun visitFallback(
                                        fallback: BetaFallbackBlock
                                    ): BetaContentBlock = BetaContentBlock.ofFallback(fallback)

                                    override fun visitToolSearchToolResult(
                                        toolSearchToolResult: BetaToolSearchToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofToolSearchToolResult(
                                            toolSearchToolResult
                                        )

                                    override fun visitCodeExecutionToolResult(
                                        codeExecutionToolResult: BetaCodeExecutionToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofCodeExecutionToolResult(
                                            codeExecutionToolResult
                                        )

                                    override fun visitBashCodeExecutionToolResult(
                                        bashCodeExecutionToolResult:
                                            BetaBashCodeExecutionToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofBashCodeExecutionToolResult(
                                            bashCodeExecutionToolResult
                                        )

                                    override fun visitTextEditorCodeExecutionToolResult(
                                        textEditorCodeExecutionToolResult:
                                            BetaTextEditorCodeExecutionToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofTextEditorCodeExecutionToolResult(
                                            textEditorCodeExecutionToolResult
                                        )

                                    override fun visitMcpToolUse(
                                        mcpToolUse: BetaMcpToolUseBlock
                                    ): BetaContentBlock = BetaContentBlock.ofMcpToolUse(mcpToolUse)

                                    override fun visitMcpToolResult(
                                        mcpToolResult: BetaMcpToolResultBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofMcpToolResult(mcpToolResult)

                                    override fun visitContainerUpload(
                                        containerUpload: BetaContainerUploadBlock
                                    ): BetaContentBlock =
                                        BetaContentBlock.ofContainerUpload(containerUpload)

                                    override fun visitThinking(thinking: BetaThinkingBlock) =
                                        BetaContentBlock.ofThinking(thinking)

                                    // Anthropic Extended Thinking API specification:
                                    // "`redacted_thinking` blocks will not have any deltas
                                    // associated and will be sent as a single event."
                                    override fun visitRedactedThinking(
                                        redactedThinking: BetaRedactedThinkingBlock
                                    ) = BetaContentBlock.ofRedactedThinking(redactedThinking)

                                    override fun visitCompaction(compaction: BetaCompactionBlock) =
                                        BetaContentBlock.ofCompaction(compaction)

                                    override fun visitMcpToolListing(
                                        mcpToolListing: BetaMcpToolListingBlock
                                    ) = BetaContentBlock.ofMcpToolListing(mcpToolListing)

                                    // A block type newer than this SDK is kept as raw JSON, as it
                                    // would be in the non-streaming message.
                                    override fun unknown(json: JsonValue?): BetaContentBlock =
                                        JSON_MAPPER.convertValue(json, BetaContentBlock::class.java)
                                }
                            )

                    messageContent[index] = contentBlock

                    if (hasIncompleteContent) {
                        requireMessageBuilder().incompleteContent(emptyList())
                        hasIncompleteContent = false
                    }

                    // The final hop's fallback block names the model that served the response —
                    // keeps the accumulated message consistent with the relabeled non-streaming
                    // message.
                    if (contentBlock.isFallback()) {
                        requireMessageBuilder().model(contentBlock.asFallback().to().model())
                    }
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
                                object : BetaRawContentBlockDelta.Visitor<BetaContentBlock> {
                                    override fun visitText(text: BetaTextDelta) = run {
                                        require(oldContentBlock.isText()) {
                                            "Content block is not a text block."
                                        }
                                        messageContentDeltaText
                                            .getOrPut(index) { StringBuilder() }
                                            .append(text.text())
                                        oldContentBlock // Text is folded in on the stop event.
                                    }

                                    override fun visitInputJson(inputJson: BetaInputJsonDelta) =
                                        run {
                                            messageContentInputJson
                                                .getOrPut(index) { StringBuilder() }
                                                .append(inputJson.partialJson())

                                            oldContentBlock // Unchanged until stop event.
                                        }

                                    override fun visitCitations(citations: BetaCitationsDelta) =
                                        mergeCitationsDelta(oldContentBlock, citations)

                                    override fun visitThinking(thinking: BetaThinkingDelta) = run {
                                        require(oldContentBlock.isThinking()) {
                                            "Content block is not a thinking block."
                                        }
                                        messageContentDeltaText
                                            .getOrPut(index) { StringBuilder() }
                                            .append(thinking.thinking())
                                        oldContentBlock // Text is folded in on the stop event.
                                    }

                                    override fun visitSignature(signature: BetaSignatureDelta) =
                                        mergeSignatureDelta(oldContentBlock, signature)

                                    override fun visitCompaction(
                                        compaction: BetaCompactionContentBlockDelta
                                    ) = mergeCompactionDelta(oldContentBlock, compaction)

                                    override fun unknown(json: JsonValue?) = oldContentBlock
                                }
                            )
                }

            event.isContentBlockStop() ->
                event.asContentBlockStop().requireNotStopped { contentBlockStop ->
                    val index = contentBlockStop.index()

                    // Check only that there was a corresponding `content_block_start` event with
                    // the same index as this `content_block_stop` event. There are no "subtypes" of
                    // a `BetaRawContentBlockStopEvent` as there are for the corresponding start and
                    // delta events. It is not possible to validate that the `type` of this event is
                    // the expected one for the accumulated content with the same `index`, as the
                    // type is always just `content_block_stop`.
                    val startedContentBlock =
                        messageContent[index]
                            ?: throw AnthropicInvalidDataException(
                                "Content block not started for index $index."
                            )
                    val oldContentBlock = foldDeltaText(index, startedContentBlock)
                    if (contentBlockStop.incomplete().orElse(false)) {
                        moveToIncompleteContent(index, oldContentBlock)
                        return event
                    }
                    messageContent[index] = oldContentBlock
                    stoppedContentIndexes.add(index)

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
                        // Anthropic Streaming Messages API: "the final `tool_use.input`
                        // is always an _object_." However, if a tool function has no
                        // arguments, the concatenated `inputJson` can be an empty
                        // string. In that case, interpret it as an empty object.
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
                                    BetaContentBlock.ofToolUse(
                                        oldContentBlock
                                            .asToolUse()
                                            .toBuilder()
                                            .input(parsedInput)
                                            .build()
                                    )
                                oldContentBlock.isServerToolUse() ->
                                    BetaContentBlock.ofServerToolUse(
                                        oldContentBlock
                                            .asServerToolUse()
                                            .toBuilder()
                                            .input(parsedInput)
                                            .build()
                                    )
                                oldContentBlock.isMcpToolUse() ->
                                    BetaContentBlock.ofMcpToolUse(
                                        oldContentBlock
                                            .asMcpToolUse()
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

    private fun moveToIncompleteContent(index: Long, contentBlock: BetaContentBlock) {
        messageContent.remove(index)
        val partialJson = messageContentInputJson.remove(index)?.toString().orEmpty()
        requireMessageBuilder()
            .incompleteContent(listOfNotNull(toIncompleteContentBlock(contentBlock, partialJson)))
        hasIncompleteContent = true
    }

    /**
     * Returns [contentBlock] with any buffered `text_delta`/`thinking_delta` text for [index]
     * folded in, clearing the buffer. Deltas are buffered only after the block type is checked, so
     * the block is a text block or a thinking block whenever a buffer exists.
     */
    private fun foldDeltaText(index: Long, contentBlock: BetaContentBlock): BetaContentBlock =
        withDeltaText(contentBlock, messageContentDeltaText.remove(index))

    /** Returns [contentBlock] with [deltaText], its buffered delta text if it has any, appended. */
    private fun withDeltaText(
        contentBlock: BetaContentBlock,
        deltaText: StringBuilder?,
    ): BetaContentBlock =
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
    private fun contentSoFar(): List<BetaContentBlock> =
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
