package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsDocumentBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsFileDocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsFileImageSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsImageBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSearchResultBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUrlDocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUrlImageSource
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Event sent by the client providing the result of a custom tool execution. */
class BetaManagedAgentsBedrockUserCustomToolResultEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val customToolUseId: JsonField<String>,
    private val sentBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val type: JsonValue,
    private val content: JsonField<List<Content>>,
    private val isError: JsonField<Boolean>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val sessionThreadId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("custom_tool_use_id")
        @ExcludeMissing
        customToolUseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("sent_by")
        @ExcludeMissing
        sentBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("content")
        @ExcludeMissing
        content: JsonField<List<Content>> = JsonMissing.of(),
        @JsonProperty("is_error") @ExcludeMissing isError: JsonField<Boolean> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        customToolUseId,
        sentBy,
        type,
        content,
        isError,
        processedAt,
        sessionThreadId,
        mutableMapOf(),
    )

    /**
     * Unique identifier for this event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * The id of the `agent.custom_tool_use` event this result corresponds to. A
     * `session.status_idle` event's `stop_reason.event_ids` field can also list the id, but that
     * event can come much later, or never.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun customToolUseId(): String = customToolUseId.getRequired("custom_tool_use_id")

    /**
     * The caller that sent this event. Null when no sender was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sentBy(): Optional<BetaManagedAgentsCallerIdentity> = sentBy.getOptional("sent_by")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("user.custom_tool_result")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * The result content returned by the tool.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun content(): Optional<List<Content>> = content.getOptional("content")

    /**
     * Whether the tool execution resulted in an error.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun isError(): Optional<Boolean> = isError.getOptional("is_error")

    /**
     * Timestamp when this result was processed. Omitted while the event is queued.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun processedAt(): Optional<OffsetDateTime> = processedAt.getOptional("processed_at")

    /**
     * Set by the server to the subagent thread this result was routed to. Omitted when it was
     * routed to the primary thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [customToolUseId].
     *
     * Unlike [customToolUseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("custom_tool_use_id")
    @ExcludeMissing
    fun _customToolUseId(): JsonField<String> = customToolUseId

    /**
     * Returns the raw JSON value of [sentBy].
     *
     * Unlike [sentBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_by")
    @ExcludeMissing
    fun _sentBy(): JsonField<BetaManagedAgentsCallerIdentity> = sentBy

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content") @ExcludeMissing fun _content(): JsonField<List<Content>> = content

    /**
     * Returns the raw JSON value of [isError].
     *
     * Unlike [isError], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("is_error") @ExcludeMissing fun _isError(): JsonField<Boolean> = isError

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

    /**
     * Returns the raw JSON value of [sessionThreadId].
     *
     * Unlike [sessionThreadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("session_thread_id")
    @ExcludeMissing
    fun _sessionThreadId(): JsonField<String> = sessionThreadId

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaManagedAgentsBedrockUserCustomToolResultEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .customToolUseId()
         * .sentBy()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockUserCustomToolResultEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var customToolUseId: JsonField<String>? = null
        private var sentBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var type: JsonValue = JsonValue.from("user.custom_tool_result")
        private var content: JsonField<MutableList<Content>>? = null
        private var isError: JsonField<Boolean> = JsonMissing.of()
        private var processedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var sessionThreadId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockUserCustomToolResultEvent:
                BetaManagedAgentsBedrockUserCustomToolResultEvent
        ) = apply {
            id = betaManagedAgentsBedrockUserCustomToolResultEvent.id
            customToolUseId = betaManagedAgentsBedrockUserCustomToolResultEvent.customToolUseId
            sentBy = betaManagedAgentsBedrockUserCustomToolResultEvent.sentBy
            type = betaManagedAgentsBedrockUserCustomToolResultEvent.type
            content =
                betaManagedAgentsBedrockUserCustomToolResultEvent.content
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            isError = betaManagedAgentsBedrockUserCustomToolResultEvent.isError
            processedAt = betaManagedAgentsBedrockUserCustomToolResultEvent.processedAt
            sessionThreadId = betaManagedAgentsBedrockUserCustomToolResultEvent.sessionThreadId
            additionalProperties =
                betaManagedAgentsBedrockUserCustomToolResultEvent.additionalProperties
                    .toMutableMap()
        }

        /** Unique identifier for this event. */
        fun id(id: String) = id(JsonField.of(id))

        /**
         * Sets [Builder.id] to an arbitrary JSON value.
         *
         * You should usually call [Builder.id] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun id(id: JsonField<String>) = apply { this.id = id }

        /**
         * The id of the `agent.custom_tool_use` event this result corresponds to. A
         * `session.status_idle` event's `stop_reason.event_ids` field can also list the id, but
         * that event can come much later, or never.
         */
        fun customToolUseId(customToolUseId: String) =
            customToolUseId(JsonField.of(customToolUseId))

        /**
         * Sets [Builder.customToolUseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.customToolUseId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun customToolUseId(customToolUseId: JsonField<String>) = apply {
            this.customToolUseId = customToolUseId
        }

        /** The caller that sent this event. Null when no sender was recorded. */
        fun sentBy(sentBy: BetaManagedAgentsCallerIdentity?) = sentBy(JsonField.ofNullable(sentBy))

        /** Alias for calling [Builder.sentBy] with `sentBy.orElse(null)`. */
        fun sentBy(sentBy: Optional<BetaManagedAgentsCallerIdentity>) = sentBy(sentBy.getOrNull())

        /**
         * Sets [Builder.sentBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sentBy] with a well-typed
         * [BetaManagedAgentsCallerIdentity] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun sentBy(sentBy: JsonField<BetaManagedAgentsCallerIdentity>) = apply {
            this.sentBy = sentBy
        }

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofPersonActor(personActor)`.
         */
        fun sentBy(personActor: BetaManagedAgentsPersonActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofPersonActor(personActor))

        /**
         * Alias for calling [sentBy] with `BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor)`.
         */
        fun sentBy(roleActor: BetaManagedAgentsRoleActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofRoleActor(roleActor))

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor)`.
         */
        fun sentBy(iamUserActor: BetaManagedAgentsIamUserActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofIamUserActor(iamUserActor))

        /**
         * Alias for calling [sentBy] with
         * `BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor)`.
         */
        fun sentBy(rootUserActor: BetaManagedAgentsRootUserActor) =
            sentBy(BetaManagedAgentsCallerIdentity.ofRootUserActor(rootUserActor))

        /**
         * Alias for calling [sentBy] with the following:
         * ```java
         * BetaManagedAgentsRootUserActor.builder()
         *     .arn(arn)
         *     .build()
         * ```
         */
        fun rootUserActorSentBy(arn: String) =
            sentBy(BetaManagedAgentsRootUserActor.builder().arn(arn).build())

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("user.custom_tool_result")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** The result content returned by the tool. */
        fun content(content: List<Content>) = content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed `List<Content>` value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun content(content: JsonField<List<Content>>) = apply {
            this.content = content.map { it.toMutableList() }
        }

        /**
         * Adds a single [Content] to [Builder.content].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addContent(content: Content) = apply {
            this.content =
                (this.content ?: JsonField.of(mutableListOf())).also {
                    checkKnown("content", it).add(content)
                }
        }

        /** Alias for calling [addContent] with `Content.ofText(text)`. */
        fun addContent(text: BetaManagedAgentsTextBlock) = addContent(Content.ofText(text))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsTextBlock.builder()
         *     .text(text)
         *     .build()
         * ```
         */
        fun addTextContent(text: String) =
            addContent(BetaManagedAgentsTextBlock.builder().text(text).build())

        /** Alias for calling [addContent] with `Content.ofImage(image)`. */
        fun addContent(image: BetaManagedAgentsImageBlock) = addContent(Content.ofImage(image))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsImageBlock.builder()
         *     .source(source)
         *     .build()
         * ```
         */
        fun addImageContent(source: BetaManagedAgentsImageBlock.Source) =
            addContent(BetaManagedAgentsImageBlock.builder().source(source).build())

        /**
         * Alias for calling [addImageContent] with
         * `BetaManagedAgentsImageBlock.Source.ofBase64(base64)`.
         */
        fun addImageContent(base64: BetaManagedAgentsBase64ImageSource) =
            addImageContent(BetaManagedAgentsImageBlock.Source.ofBase64(base64))

        /**
         * Alias for calling [addImageContent] with `BetaManagedAgentsImageBlock.Source.ofUrl(url)`.
         */
        fun addImageContent(url: BetaManagedAgentsUrlImageSource) =
            addImageContent(BetaManagedAgentsImageBlock.Source.ofUrl(url))

        /**
         * Alias for calling [addImageContent] with the following:
         * ```java
         * BetaManagedAgentsUrlImageSource.builder()
         *     .url(url)
         *     .build()
         * ```
         */
        fun addUrlImageContent(url: String) =
            addImageContent(BetaManagedAgentsUrlImageSource.builder().url(url).build())

        /**
         * Alias for calling [addImageContent] with
         * `BetaManagedAgentsImageBlock.Source.ofFile(file)`.
         */
        fun addImageContent(file: BetaManagedAgentsFileImageSource) =
            addImageContent(BetaManagedAgentsImageBlock.Source.ofFile(file))

        /**
         * Alias for calling [addImageContent] with the following:
         * ```java
         * BetaManagedAgentsFileImageSource.builder()
         *     .fileId(fileId)
         *     .build()
         * ```
         */
        fun addFileImageContent(fileId: String) =
            addImageContent(BetaManagedAgentsFileImageSource.builder().fileId(fileId).build())

        /** Alias for calling [addContent] with `Content.ofDocument(document)`. */
        fun addContent(document: BetaManagedAgentsDocumentBlock) =
            addContent(Content.ofDocument(document))

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsDocumentBlock.builder()
         *     .source(source)
         *     .build()
         * ```
         */
        fun addDocumentContent(source: BetaManagedAgentsDocumentBlock.Source) =
            addContent(BetaManagedAgentsDocumentBlock.builder().source(source).build())

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsDocumentBlock.Source.ofBase64(base64)`.
         */
        fun addDocumentContent(base64: BetaManagedAgentsBase64DocumentSource) =
            addDocumentContent(BetaManagedAgentsDocumentBlock.Source.ofBase64(base64))

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsDocumentBlock.Source.ofText(text)`.
         */
        fun addDocumentContent(text: BetaManagedAgentsPlainTextDocumentSource) =
            addDocumentContent(BetaManagedAgentsDocumentBlock.Source.ofText(text))

        /**
         * Alias for calling [addDocumentContent] with the following:
         * ```java
         * BetaManagedAgentsPlainTextDocumentSource.builder()
         *     .data(data)
         *     .build()
         * ```
         */
        fun addTextDocumentContent(data: String) =
            addDocumentContent(
                BetaManagedAgentsPlainTextDocumentSource.builder().data(data).build()
            )

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsDocumentBlock.Source.ofUrl(url)`.
         */
        fun addDocumentContent(url: BetaManagedAgentsUrlDocumentSource) =
            addDocumentContent(BetaManagedAgentsDocumentBlock.Source.ofUrl(url))

        /**
         * Alias for calling [addDocumentContent] with the following:
         * ```java
         * BetaManagedAgentsUrlDocumentSource.builder()
         *     .url(url)
         *     .build()
         * ```
         */
        fun addUrlDocumentContent(url: String) =
            addDocumentContent(BetaManagedAgentsUrlDocumentSource.builder().url(url).build())

        /**
         * Alias for calling [addDocumentContent] with
         * `BetaManagedAgentsDocumentBlock.Source.ofFile(file)`.
         */
        fun addDocumentContent(file: BetaManagedAgentsFileDocumentSource) =
            addDocumentContent(BetaManagedAgentsDocumentBlock.Source.ofFile(file))

        /**
         * Alias for calling [addDocumentContent] with the following:
         * ```java
         * BetaManagedAgentsFileDocumentSource.builder()
         *     .fileId(fileId)
         *     .build()
         * ```
         */
        fun addFileDocumentContent(fileId: String) =
            addDocumentContent(BetaManagedAgentsFileDocumentSource.builder().fileId(fileId).build())

        /** Alias for calling [addContent] with `Content.ofSearchResult(searchResult)`. */
        fun addContent(searchResult: BetaManagedAgentsSearchResultBlock) =
            addContent(Content.ofSearchResult(searchResult))

        /** Whether the tool execution resulted in an error. */
        fun isError(isError: Boolean) = isError(JsonField.of(isError))

        /**
         * Sets [Builder.isError] to an arbitrary JSON value.
         *
         * You should usually call [Builder.isError] with a well-typed [Boolean] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun isError(isError: JsonField<Boolean>) = apply { this.isError = isError }

        /** Timestamp when this result was processed. Omitted while the event is queued. */
        fun processedAt(processedAt: OffsetDateTime) = processedAt(JsonField.of(processedAt))

        /**
         * Sets [Builder.processedAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.processedAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun processedAt(processedAt: JsonField<OffsetDateTime>) = apply {
            this.processedAt = processedAt
        }

        /**
         * Set by the server to the subagent thread this result was routed to. Omitted when it was
         * routed to the primary thread.
         */
        fun sessionThreadId(sessionThreadId: String) =
            sessionThreadId(JsonField.of(sessionThreadId))

        /**
         * Sets [Builder.sessionThreadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.sessionThreadId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun sessionThreadId(sessionThreadId: JsonField<String>) = apply {
            this.sessionThreadId = sessionThreadId
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserCustomToolResultEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .customToolUseId()
         * .sentBy()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockUserCustomToolResultEvent =
            BetaManagedAgentsBedrockUserCustomToolResultEvent(
                checkRequired("id", id),
                checkRequired("customToolUseId", customToolUseId),
                checkRequired("sentBy", sentBy),
                type,
                (content ?: JsonMissing.of()).map { it.toImmutable() },
                isError,
                processedAt,
                sessionThreadId,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): BetaManagedAgentsBedrockUserCustomToolResultEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        customToolUseId()
        sentBy().ifPresent { it.validate() }
        _type().let {
            if (it != JsonValue.from("user.custom_tool_result")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        content().ifPresent { it.forEach { it.validate() } }
        isError()
        processedAt()
        sessionThreadId()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: AnthropicInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (if (customToolUseId.asKnown().isPresent) 1 else 0) +
            (sentBy.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("user.custom_tool_result")) 1 else 0 } +
            (content.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (isError.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0)

    /** Content block in a tool result. Can be `text`, `image`, `document`, or `search_result`. */
    @JsonDeserialize(using = Content.Deserializer::class)
    @JsonSerialize(using = Content.Serializer::class)
    class Content
    private constructor(
        private val text: BetaManagedAgentsTextBlock? = null,
        private val image: BetaManagedAgentsImageBlock? = null,
        private val document: BetaManagedAgentsDocumentBlock? = null,
        private val searchResult: BetaManagedAgentsSearchResultBlock? = null,
        private val _json: JsonValue? = null,
    ) {

        fun type(): Type =
            when {
                text != null -> Type.TEXT
                image != null -> Type.IMAGE
                document != null -> Type.DOCUMENT
                searchResult != null -> Type.SEARCH_RESULT
                else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
            }

        fun title(): Optional<String> =
            when {
                text != null -> Optional.empty()
                image != null -> Optional.empty()
                document != null -> document.title()
                searchResult != null -> Optional.of(searchResult.title())
                else -> _json.getProperty<String>("title").asKnown()
            }

        /** Regular text content. */
        fun text(): Optional<BetaManagedAgentsTextBlock> = Optional.ofNullable(text)

        /** Image content specified directly as base64 data or as a reference via a URL. */
        fun image(): Optional<BetaManagedAgentsImageBlock> = Optional.ofNullable(image)

        /**
         * Document content, either specified directly as base64 data, as text, or as a reference
         * via a URL.
         */
        fun document(): Optional<BetaManagedAgentsDocumentBlock> = Optional.ofNullable(document)

        /** A block containing a web search result. */
        fun searchResult(): Optional<BetaManagedAgentsSearchResultBlock> =
            Optional.ofNullable(searchResult)

        fun isText(): Boolean = text != null

        fun isImage(): Boolean = image != null

        fun isDocument(): Boolean = document != null

        fun isSearchResult(): Boolean = searchResult != null

        /** Regular text content. */
        fun asText(): BetaManagedAgentsTextBlock = text.getOrThrow("text")

        /** Image content specified directly as base64 data or as a reference via a URL. */
        fun asImage(): BetaManagedAgentsImageBlock = image.getOrThrow("image")

        /**
         * Document content, either specified directly as base64 data, as text, or as a reference
         * via a URL.
         */
        fun asDocument(): BetaManagedAgentsDocumentBlock = document.getOrThrow("document")

        /** A block containing a web search result. */
        fun asSearchResult(): BetaManagedAgentsSearchResultBlock =
            searchResult.getOrThrow("searchResult")

        fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

        /**
         * Maps this instance's current variant to a value of type [T] using the given [visitor].
         *
         * Note that this method is _not_ forwards compatible with new variants from the API, unless
         * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of
         * the SDK gracefully, consider overriding [Visitor.unknown]:
         * ```java
         * import com.anthropic.core.JsonValue;
         * import java.util.Optional;
         *
         * Optional<String> result = content.accept(new Content.Visitor<Optional<String>>() {
         *     @Override
         *     public Optional<String> visitText(BetaManagedAgentsTextBlock text) {
         *         return Optional.of(text.toString());
         *     }
         *
         *     // ...
         *
         *     @Override
         *     public Optional<String> unknown(JsonValue json) {
         *         // Or inspect the `json`.
         *         return Optional.empty();
         *     }
         * });
         * ```
         *
         * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor]
         *   and the current variant is unknown.
         */
        fun <T> accept(visitor: Visitor<T>): T =
            when {
                text != null -> visitor.visitText(text)
                image != null -> visitor.visitImage(image)
                document != null -> visitor.visitDocument(document)
                searchResult != null -> visitor.visitSearchResult(searchResult)
                else -> visitor.unknown(_json)
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Content = apply {
            if (validated) {
                return@apply
            }

            when {
                text != null -> text.validate()
                image != null -> image.validate()
                document != null -> document.validate()
                searchResult != null -> searchResult.validate()
                else -> throw AnthropicInvalidDataException("Unknown Content: $_json")
            }
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            when {
                text != null -> text.validity()
                image != null -> image.validity()
                document != null -> document.validity()
                searchResult != null -> searchResult.validity()
                else -> 0
            }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Content &&
                text == other.text &&
                image == other.image &&
                document == other.document &&
                searchResult == other.searchResult
        }

        override fun hashCode(): Int = Objects.hash(text, image, document, searchResult)

        override fun toString(): String =
            when {
                text != null -> "Content{text=$text}"
                image != null -> "Content{image=$image}"
                document != null -> "Content{document=$document}"
                searchResult != null -> "Content{searchResult=$searchResult}"
                _json != null -> "Content{_unknown=$_json}"
                else -> throw IllegalStateException("Invalid Content")
            }

        companion object {

            /** Regular text content. */
            @JvmStatic fun ofText(text: BetaManagedAgentsTextBlock) = Content(text = text)

            /**
             * Returns an immutable instance of [Content] whose [ofText] variant is built from the
             * given required [text].
             */
            @JvmStatic fun ofText(text: String) = ofText(BetaManagedAgentsTextBlock.of(text))

            /** Image content specified directly as base64 data or as a reference via a URL. */
            @JvmStatic fun ofImage(image: BetaManagedAgentsImageBlock) = Content(image = image)

            /**
             * Returns an immutable instance of [Content] whose [ofImage] variant is built from the
             * given required [source].
             */
            @JvmStatic
            fun ofImage(source: BetaManagedAgentsImageBlock.Source) =
                ofImage(BetaManagedAgentsImageBlock.of(source))

            /**
             * Alias for calling [ofImage] with
             * `BetaManagedAgentsImageBlock.Source.ofBase64(base64)`.
             */
            @JvmStatic
            fun ofImage(base64: BetaManagedAgentsBase64ImageSource) =
                ofImage(BetaManagedAgentsImageBlock.Source.ofBase64(base64))

            /** Alias for calling [ofImage] with `BetaManagedAgentsImageBlock.Source.ofUrl(url)`. */
            @JvmStatic
            fun ofImage(url: BetaManagedAgentsUrlImageSource) =
                ofImage(BetaManagedAgentsImageBlock.Source.ofUrl(url))

            /**
             * Alias for calling [ofImage] with `BetaManagedAgentsImageBlock.Source.ofFile(file)`.
             */
            @JvmStatic
            fun ofImage(file: BetaManagedAgentsFileImageSource) =
                ofImage(BetaManagedAgentsImageBlock.Source.ofFile(file))

            /**
             * Document content, either specified directly as base64 data, as text, or as a
             * reference via a URL.
             */
            @JvmStatic
            fun ofDocument(document: BetaManagedAgentsDocumentBlock) = Content(document = document)

            /**
             * Returns an immutable instance of [Content] whose [ofDocument] variant is built from
             * the given required [source].
             */
            @JvmStatic
            fun ofDocument(source: BetaManagedAgentsDocumentBlock.Source) =
                ofDocument(BetaManagedAgentsDocumentBlock.of(source))

            /**
             * Alias for calling [ofDocument] with
             * `BetaManagedAgentsDocumentBlock.Source.ofBase64(base64)`.
             */
            @JvmStatic
            fun ofDocument(base64: BetaManagedAgentsBase64DocumentSource) =
                ofDocument(BetaManagedAgentsDocumentBlock.Source.ofBase64(base64))

            /**
             * Alias for calling [ofDocument] with
             * `BetaManagedAgentsDocumentBlock.Source.ofText(text)`.
             */
            @JvmStatic
            fun ofDocument(text: BetaManagedAgentsPlainTextDocumentSource) =
                ofDocument(BetaManagedAgentsDocumentBlock.Source.ofText(text))

            /**
             * Alias for calling [ofDocument] with
             * `BetaManagedAgentsDocumentBlock.Source.ofUrl(url)`.
             */
            @JvmStatic
            fun ofDocument(url: BetaManagedAgentsUrlDocumentSource) =
                ofDocument(BetaManagedAgentsDocumentBlock.Source.ofUrl(url))

            /**
             * Alias for calling [ofDocument] with
             * `BetaManagedAgentsDocumentBlock.Source.ofFile(file)`.
             */
            @JvmStatic
            fun ofDocument(file: BetaManagedAgentsFileDocumentSource) =
                ofDocument(BetaManagedAgentsDocumentBlock.Source.ofFile(file))

            /** A block containing a web search result. */
            @JvmStatic
            fun ofSearchResult(searchResult: BetaManagedAgentsSearchResultBlock) =
                Content(searchResult = searchResult)
        }

        /**
         * An interface that defines how to map each variant of [Content] to a value of type [T].
         */
        interface Visitor<out T> {

            /** Regular text content. */
            fun visitText(text: BetaManagedAgentsTextBlock): T

            /** Image content specified directly as base64 data or as a reference via a URL. */
            fun visitImage(image: BetaManagedAgentsImageBlock): T

            /**
             * Document content, either specified directly as base64 data, as text, or as a
             * reference via a URL.
             */
            fun visitDocument(document: BetaManagedAgentsDocumentBlock): T

            /** A block containing a web search result. */
            fun visitSearchResult(searchResult: BetaManagedAgentsSearchResultBlock): T

            /**
             * Maps an unknown variant of [Content] to a value of type [T].
             *
             * An instance of [Content] can contain an unknown variant if it was deserialized from
             * data that doesn't match any known variant. For example, if the SDK is on an older
             * version than the API, then the API may respond with new variants that the SDK is
             * unaware of.
             *
             * @throws AnthropicInvalidDataException in the default implementation.
             */
            fun unknown(json: JsonValue?): T {
                throw AnthropicInvalidDataException("Unknown Content: $json")
            }
        }

        internal class Deserializer : BaseDeserializer<Content>(Content::class) {

            override fun ObjectCodec.deserialize(node: JsonNode): Content {
                val json = JsonValue.fromJsonNode(node)
                val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

                when (type) {
                    "text" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsTextBlock>())
                            ?.let { Content(text = it, _json = json) } ?: Content(_json = json)
                    }
                    "image" -> {
                        return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsImageBlock>())
                            ?.let { Content(image = it, _json = json) } ?: Content(_json = json)
                    }
                    "document" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsDocumentBlock>(),
                            )
                            ?.let { Content(document = it, _json = json) } ?: Content(_json = json)
                    }
                    "search_result" -> {
                        return tryDeserialize(
                                node,
                                jacksonTypeRef<BetaManagedAgentsSearchResultBlock>(),
                            )
                            ?.let { Content(searchResult = it, _json = json) }
                            ?: Content(_json = json)
                    }
                }

                return Content(_json = json)
            }
        }

        internal class Serializer : BaseSerializer<Content>(Content::class) {

            override fun serialize(
                value: Content,
                generator: JsonGenerator,
                provider: SerializerProvider,
            ) {
                when {
                    value.text != null -> generator.writeObject(value.text)
                    value.image != null -> generator.writeObject(value.image)
                    value.document != null -> generator.writeObject(value.document)
                    value.searchResult != null -> generator.writeObject(value.searchResult)
                    value._json != null -> generator.writeObject(value._json)
                    else -> throw IllegalStateException("Invalid Content")
                }
            }
        }

        class Type private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val TEXT = Type(JsonField.of("text"))

                @JvmField val IMAGE = Type(JsonField.of("image"))

                @JvmField val DOCUMENT = Type(JsonField.of("document"))

                @JvmField val SEARCH_RESULT = Type(JsonField.of("search_result"))

                @JvmStatic
                fun of(value: String): Type =
                    // Intern known values so `==` works
                    when (value) {
                        "text" -> TEXT
                        "image" -> IMAGE
                        "document" -> DOCUMENT
                        "search_result" -> SEARCH_RESULT
                        else -> Type(JsonField.of(value))
                    }

                @JsonCreator
                @JvmStatic
                fun of(value: JsonField<String>): Type =
                    value.asString().getOrNull()?.let { of(it) } ?: Type(value)
            }

            /** An enum containing [Type]'s known values. */
            enum class Known {
                TEXT,
                IMAGE,
                DOCUMENT,
                SEARCH_RESULT,
            }

            /**
             * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Type] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                TEXT,
                IMAGE,
                DOCUMENT,
                SEARCH_RESULT,
                /** An enum member indicating that [Type] was instantiated with an unknown value. */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    TEXT -> Value.TEXT
                    IMAGE -> Value.IMAGE
                    DOCUMENT -> Value.DOCUMENT
                    SEARCH_RESULT -> Value.SEARCH_RESULT
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws AnthropicInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    TEXT -> Known.TEXT
                    IMAGE -> Known.IMAGE
                    DOCUMENT -> Known.DOCUMENT
                    SEARCH_RESULT -> Known.SEARCH_RESULT
                    else -> throw AnthropicInvalidDataException("Unknown Type: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws AnthropicInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    AnthropicInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws AnthropicInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Type = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: AnthropicInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Type && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserCustomToolResultEvent &&
            id == other.id &&
            customToolUseId == other.customToolUseId &&
            sentBy == other.sentBy &&
            type == other.type &&
            content == other.content &&
            isError == other.isError &&
            processedAt == other.processedAt &&
            sessionThreadId == other.sessionThreadId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            customToolUseId,
            sentBy,
            type,
            content,
            isError,
            processedAt,
            sessionThreadId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockUserCustomToolResultEvent{id=$id, customToolUseId=$customToolUseId, sentBy=$sentBy, type=$type, content=$content, isError=$isError, processedAt=$processedAt, sessionThreadId=$sessionThreadId, additionalProperties=$additionalProperties}"
}
