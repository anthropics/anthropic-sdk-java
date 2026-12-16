package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.Enum
import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsIamUserActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsPersonActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRootUserActor
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** A tool confirmation event that approves or denies a pending tool execution. */
class BetaManagedAgentsBedrockUserToolConfirmationEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val result: JsonField<Result>,
    private val sentBy: JsonField<BetaManagedAgentsCallerIdentity>,
    private val toolUseId: JsonField<String>,
    private val type: JsonValue,
    private val denyMessage: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val sessionThreadId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("result") @ExcludeMissing result: JsonField<Result> = JsonMissing.of(),
        @JsonProperty("sent_by")
        @ExcludeMissing
        sentBy: JsonField<BetaManagedAgentsCallerIdentity> = JsonMissing.of(),
        @JsonProperty("tool_use_id")
        @ExcludeMissing
        toolUseId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("deny_message")
        @ExcludeMissing
        denyMessage: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
    ) : this(
        id,
        result,
        sentBy,
        toolUseId,
        type,
        denyMessage,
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
     * The confirmation result: 'allow' or 'deny'.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun result(): Result = result.getRequired("result")

    /**
     * The caller that sent this event. Null when no sender was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sentBy(): Optional<BetaManagedAgentsCallerIdentity> = sentBy.getOptional("sent_by")

    /**
     * The id of the `agent.tool_use`, `agent.mcp_tool_use` or `agent.custom_tool_use` event this
     * confirmation answers. That event has `evaluated_permission` `ask`. A `session.status_idle`
     * event's `stop_reason.event_ids` field can also list the id, but that event can come much
     * later, or never.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolUseId(): String = toolUseId.getRequired("tool_use_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("user.tool_confirmation")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Message providing context for a 'deny' decision.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun denyMessage(): Optional<String> = denyMessage.getOptional("deny_message")

    /**
     * Timestamp when the confirmation was processed. Omitted while the event is queued.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun processedAt(): Optional<OffsetDateTime> = processedAt.getOptional("processed_at")

    /**
     * Set by the server to the subagent thread this confirmation was routed to. Omitted when it was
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
     * Returns the raw JSON value of [result].
     *
     * Unlike [result], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("result") @ExcludeMissing fun _result(): JsonField<Result> = result

    /**
     * Returns the raw JSON value of [sentBy].
     *
     * Unlike [sentBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("sent_by")
    @ExcludeMissing
    fun _sentBy(): JsonField<BetaManagedAgentsCallerIdentity> = sentBy

    /**
     * Returns the raw JSON value of [toolUseId].
     *
     * Unlike [toolUseId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_use_id") @ExcludeMissing fun _toolUseId(): JsonField<String> = toolUseId

    /**
     * Returns the raw JSON value of [denyMessage].
     *
     * Unlike [denyMessage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("deny_message")
    @ExcludeMissing
    fun _denyMessage(): JsonField<String> = denyMessage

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
         * [BetaManagedAgentsBedrockUserToolConfirmationEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .result()
         * .sentBy()
         * .toolUseId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsBedrockUserToolConfirmationEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var result: JsonField<Result>? = null
        private var sentBy: JsonField<BetaManagedAgentsCallerIdentity>? = null
        private var toolUseId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("user.tool_confirmation")
        private var denyMessage: JsonField<String> = JsonMissing.of()
        private var processedAt: JsonField<OffsetDateTime> = JsonMissing.of()
        private var sessionThreadId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsBedrockUserToolConfirmationEvent:
                BetaManagedAgentsBedrockUserToolConfirmationEvent
        ) = apply {
            id = betaManagedAgentsBedrockUserToolConfirmationEvent.id
            result = betaManagedAgentsBedrockUserToolConfirmationEvent.result
            sentBy = betaManagedAgentsBedrockUserToolConfirmationEvent.sentBy
            toolUseId = betaManagedAgentsBedrockUserToolConfirmationEvent.toolUseId
            type = betaManagedAgentsBedrockUserToolConfirmationEvent.type
            denyMessage = betaManagedAgentsBedrockUserToolConfirmationEvent.denyMessage
            processedAt = betaManagedAgentsBedrockUserToolConfirmationEvent.processedAt
            sessionThreadId = betaManagedAgentsBedrockUserToolConfirmationEvent.sessionThreadId
            additionalProperties =
                betaManagedAgentsBedrockUserToolConfirmationEvent.additionalProperties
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

        /** The confirmation result: 'allow' or 'deny'. */
        fun result(result: Result) = result(JsonField.of(result))

        /**
         * Sets [Builder.result] to an arbitrary JSON value.
         *
         * You should usually call [Builder.result] with a well-typed [Result] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun result(result: JsonField<Result>) = apply { this.result = result }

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
         * The id of the `agent.tool_use`, `agent.mcp_tool_use` or `agent.custom_tool_use` event
         * this confirmation answers. That event has `evaluated_permission` `ask`. A
         * `session.status_idle` event's `stop_reason.event_ids` field can also list the id, but
         * that event can come much later, or never.
         */
        fun toolUseId(toolUseId: String) = toolUseId(JsonField.of(toolUseId))

        /**
         * Sets [Builder.toolUseId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolUseId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun toolUseId(toolUseId: JsonField<String>) = apply { this.toolUseId = toolUseId }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("user.tool_confirmation")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        /** Message providing context for a 'deny' decision. */
        fun denyMessage(denyMessage: String) = denyMessage(JsonField.of(denyMessage))

        /**
         * Sets [Builder.denyMessage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.denyMessage] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun denyMessage(denyMessage: JsonField<String>) = apply { this.denyMessage = denyMessage }

        /** Timestamp when the confirmation was processed. Omitted while the event is queued. */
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
         * Set by the server to the subagent thread this confirmation was routed to. Omitted when it
         * was routed to the primary thread.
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
         * Returns an immutable instance of [BetaManagedAgentsBedrockUserToolConfirmationEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .result()
         * .sentBy()
         * .toolUseId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsBedrockUserToolConfirmationEvent =
            BetaManagedAgentsBedrockUserToolConfirmationEvent(
                checkRequired("id", id),
                checkRequired("result", result),
                checkRequired("sentBy", sentBy),
                checkRequired("toolUseId", toolUseId),
                type,
                denyMessage,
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
    fun validate(): BetaManagedAgentsBedrockUserToolConfirmationEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        result().validate()
        sentBy().ifPresent { it.validate() }
        toolUseId()
        _type().let {
            if (it != JsonValue.from("user.tool_confirmation")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        denyMessage()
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
            (result.asKnown().getOrNull()?.validity() ?: 0) +
            (sentBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (toolUseId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("user.tool_confirmation")) 1 else 0 } +
            (if (denyMessage.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0)

    /** The confirmation result: 'allow' or 'deny'. */
    class Result private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            @JvmField val ALLOW = Result(JsonField.of("allow"))

            @JvmField val DENY = Result(JsonField.of("deny"))

            @JvmStatic
            fun of(value: String): Result =
                // Intern known values so `==` works
                when (value) {
                    "allow" -> ALLOW
                    "deny" -> DENY
                    else -> Result(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Result =
                value.asString().getOrNull()?.let { of(it) } ?: Result(value)
        }

        /** An enum containing [Result]'s known values. */
        enum class Known {
            ALLOW,
            DENY,
        }

        /**
         * An enum containing [Result]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Result] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            DENY,
            /** An enum member indicating that [Result] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ALLOW -> Value.ALLOW
                DENY -> Value.DENY
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ALLOW -> Known.ALLOW
                DENY -> Known.DENY
                else -> throw AnthropicInvalidDataException("Unknown Result: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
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
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Result = apply {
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

            return other is Result && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsBedrockUserToolConfirmationEvent &&
            id == other.id &&
            result == other.result &&
            sentBy == other.sentBy &&
            toolUseId == other.toolUseId &&
            type == other.type &&
            denyMessage == other.denyMessage &&
            processedAt == other.processedAt &&
            sessionThreadId == other.sessionThreadId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            result,
            sentBy,
            toolUseId,
            type,
            denyMessage,
            processedAt,
            sessionThreadId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsBedrockUserToolConfirmationEvent{id=$id, result=$result, sentBy=$sentBy, toolUseId=$toolUseId, type=$type, denyMessage=$denyMessage, processedAt=$processedAt, sessionThreadId=$sessionThreadId, additionalProperties=$additionalProperties}"
}
