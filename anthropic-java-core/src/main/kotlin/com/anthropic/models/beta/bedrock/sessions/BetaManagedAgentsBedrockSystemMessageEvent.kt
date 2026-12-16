package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * A mid-conversation system message event. Carries system-role content that is appended to the
 * session as a `role: "system"` turn.
 */
class BetaManagedAgentsBedrockSystemMessageEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val content: JsonField<List<BetaManagedAgentsSystemContentBlock>>,
    private val sentBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val type: JsonValue,
    private val processedAt: JsonField<OffsetDateTime>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("content")
        @ExcludeMissing
        content: JsonField<List<BetaManagedAgentsSystemContentBlock>> = JsonMissing.of(),
        @JsonProperty("sent_by")
        @ExcludeMissing
        sentBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
    ) : this(id, content, sentBy, type, processedAt, mutableMapOf())

    /**
     * Unique identifier for this event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * System content blocks. Text-only.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun content(): List<BetaManagedAgentsSystemContentBlock> = content.getRequired("content")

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
     * JsonValue.from("system.message")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Timestamp when this system message was processed. Omitted while the event is queued.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun processedAt(): Optional<OffsetDateTime> = processedAt.getOptional("processed_at")

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [content].
     *
     * Unlike [content], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("content")
    @ExcludeMissing
    fun _content(): JsonField<List<BetaManagedAgentsSystemContentBlock>> = content

    /**
     * Returns the raw JSON value of [sentBy].
     *
     * Unlike [sentBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_by")
    @ExcludeMissing
    fun _sentBy(): JsonField<BetaManagedAgentsCallerIdentity> = sentBy

    /**
     * Returns the raw JSON value of [processedAt].
     *
     * Unlike [processedAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("processed_at")
    @ExcludeMissing
    fun _processedAt(): JsonField<OffsetDateTime> = processedAt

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
         * [BetaManagedAgentsBedrockSystemMessageEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .content()
         * .sentBy()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockSystemMessageEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var content: JsonField<MutableList<BetaManagedAgentsSystemContentBlock>>? = null
        private var sentBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var type: JsonValue = JsonValue.from("system.message")
        private var processedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockSystemMessageEvent: BetaManagedAgentsBedrockSystemMessageEvent
        ) = apply {
            id = betaManagedAgentsBedrockSystemMessageEvent.id
            content =
                betaManagedAgentsBedrockSystemMessageEvent.content
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            sentBy = betaManagedAgentsBedrockSystemMessageEvent.sentBy
            type = betaManagedAgentsBedrockSystemMessageEvent.type
            processedAt = betaManagedAgentsBedrockSystemMessageEvent.processedAt
            additionalProperties =
                betaManagedAgentsBedrockSystemMessageEvent.additionalProperties.toMutableMap()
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

        /** System content blocks. Text-only. */
        fun content(content: List<BetaManagedAgentsSystemContentBlock>) =
            content(JsonField.of(content))

        /**
         * Sets [Builder.content] to an arbitrary JSON value.
         *
         * You should usually call [Builder.content] with a well-typed
         * `List<BetaManagedAgentsSystemContentBlock>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun content(content: JsonField<List<BetaManagedAgentsSystemContentBlock>>) = apply {
            this.content = content.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsSystemContentBlock] to [Builder.content].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addContent(content: BetaManagedAgentsSystemContentBlock) = apply {
            this.content =
                (this.content ?: JsonField.of(mutableListOf())).also {
                    checkKnown("content", it).add(content)
                }
        }

        /**
         * Alias for calling [addContent] with the following:
         * ```java
         * BetaManagedAgentsSystemContentBlock.builder()
         *     .text(text)
         *     .build()
         * ```
         */
        fun addTextContent(text: String) =
            addContent(BetaManagedAgentsSystemContentBlock.builder().text(text).build())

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
         * JsonValue.from("system.message")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Timestamp when this system message was processed. Omitted while the event is queued. */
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockSystemMessageEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .content()
         * .sentBy()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockSystemMessageEvent =
            BetaManagedAgentsBedrockSystemMessageEvent(
                checkRequired("id", id),
                checkRequired("content", content).map { it.toImmutable() },
                checkRequired("sentBy", sentBy),
                type,
                processedAt,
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
    fun validate(): BetaManagedAgentsBedrockSystemMessageEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        content().forEach { it.validate() }
        sentBy().ifPresent { it.validate() }
        _type().let {
            if (it != JsonValue.from("system.message")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        processedAt()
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
            (content.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (sentBy.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("system.message")) 1 else 0 } +
            (if (processedAt.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockSystemMessageEvent &&
            id == other.id &&
            content == other.content &&
            sentBy == other.sentBy &&
            type == other.type &&
            processedAt == other.processedAt &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(id, content, sentBy, type, processedAt, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockSystemMessageEvent{id=$id, content=$content, sentBy=$sentBy, type=$type, processedAt=$processedAt, additionalProperties=$additionalProperties}"
}
