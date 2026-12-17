package com.anthropic.models.beta.sessions.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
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
 * An event that approves or denies the agent's pending request to read a skill from an MCP server.
 */
class BetaManagedAgentsUserMcpSkillConfirmationEvent
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val id: JsonField<String>,
    private val decision: JsonField<BetaManagedAgentsMcpSkillDecision>,
    private val mcpSkillReadId: JsonField<String>,
    private val processedAt: JsonField<OffsetDateTime>,
    private val sessionThreadId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
        @JsonProperty("decision")
        @ExcludeMissing
        decision: JsonField<BetaManagedAgentsMcpSkillDecision> = JsonMissing.of(),
        @JsonProperty("mcp_skill_read_id")
        @ExcludeMissing
        mcpSkillReadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("processed_at")
        @ExcludeMissing
        processedAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("session_thread_id")
        @ExcludeMissing
        sessionThreadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(id, decision, mcpSkillReadId, processedAt, sessionThreadId, type, mutableMapOf())

    /**
     * Unique identifier for this event.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun id(): String = id.getRequired("id")

    /**
     * Whether the read was allowed or denied.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun decision(): BetaManagedAgentsMcpSkillDecision = decision.getRequired("decision")

    /**
     * The id of the `agent.mcp_skill_read` event this confirmation answers. That event has
     * `evaluated_permission` `ask`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpSkillReadId(): String = mcpSkillReadId.getRequired("mcp_skill_read_id")

    /**
     * Timestamp when the confirmation was processed. Null while it is queued.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun processedAt(): Optional<OffsetDateTime> = processedAt.getOptional("processed_at")

    /**
     * The subagent thread this confirmation was routed to. Null when it was routed to the primary
     * thread.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun sessionThreadId(): Optional<String> = sessionThreadId.getOptional("session_thread_id")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("user.mcp_skill_confirmation")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [id].
     *
     * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

    /**
     * Returns the raw JSON value of [decision].
     *
     * Unlike [decision], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("decision")
    @ExcludeMissing
    fun _decision(): JsonField<BetaManagedAgentsMcpSkillDecision> = decision

    /**
     * Returns the raw JSON value of [mcpSkillReadId].
     *
     * Unlike [mcpSkillReadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_skill_read_id")
    @ExcludeMissing
    fun _mcpSkillReadId(): JsonField<String> = mcpSkillReadId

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
         * [BetaManagedAgentsUserMcpSkillConfirmationEvent].
         *
         * The following fields are required:
         * ```java
         * .id()
         * .decision()
         * .mcpSkillReadId()
         * .processedAt()
         * .sessionThreadId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsUserMcpSkillConfirmationEvent]. */
    class Builder internal constructor() {

        private var id: JsonField<String>? = null
        private var decision: JsonField<BetaManagedAgentsMcpSkillDecision>? = null
        private var mcpSkillReadId: JsonField<String>? = null
        private var processedAt: JsonField<OffsetDateTime>? = null
        private var sessionThreadId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("user.mcp_skill_confirmation")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsUserMcpSkillConfirmationEvent:
                BetaManagedAgentsUserMcpSkillConfirmationEvent
        ) = apply {
            id = betaManagedAgentsUserMcpSkillConfirmationEvent.id
            decision = betaManagedAgentsUserMcpSkillConfirmationEvent.decision
            mcpSkillReadId = betaManagedAgentsUserMcpSkillConfirmationEvent.mcpSkillReadId
            processedAt = betaManagedAgentsUserMcpSkillConfirmationEvent.processedAt
            sessionThreadId = betaManagedAgentsUserMcpSkillConfirmationEvent.sessionThreadId
            type = betaManagedAgentsUserMcpSkillConfirmationEvent.type
            additionalProperties =
                betaManagedAgentsUserMcpSkillConfirmationEvent.additionalProperties.toMutableMap()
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

        /** Whether the read was allowed or denied. */
        fun decision(decision: BetaManagedAgentsMcpSkillDecision) = decision(JsonField.of(decision))

        /**
         * Sets [Builder.decision] to an arbitrary JSON value.
         *
         * You should usually call [Builder.decision] with a well-typed
         * [BetaManagedAgentsMcpSkillDecision] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun decision(decision: JsonField<BetaManagedAgentsMcpSkillDecision>) = apply {
            this.decision = decision
        }

        /** Alias for calling [decision] with `BetaManagedAgentsMcpSkillDecision.ofAllow(allow)`. */
        fun decision(allow: BetaManagedAgentsMcpSkillDecisionAllow) =
            decision(BetaManagedAgentsMcpSkillDecision.ofAllow(allow))

        /** Alias for calling [decision] with `BetaManagedAgentsMcpSkillDecision.ofDeny(deny)`. */
        fun decision(deny: BetaManagedAgentsMcpSkillDecisionDeny) =
            decision(BetaManagedAgentsMcpSkillDecision.ofDeny(deny))

        /**
         * Alias for calling [decision] with the following:
         * ```java
         * BetaManagedAgentsMcpSkillDecisionDeny.builder()
         *     .message(message)
         *     .build()
         * ```
         */
        fun denyDecision(message: String?) =
            decision(BetaManagedAgentsMcpSkillDecisionDeny.builder().message(message).build())

        /** Alias for calling [denyDecision] with `message.orElse(null)`. */
        fun denyDecision(message: Optional<String>) = denyDecision(message.getOrNull())

        /**
         * The id of the `agent.mcp_skill_read` event this confirmation answers. That event has
         * `evaluated_permission` `ask`.
         */
        fun mcpSkillReadId(mcpSkillReadId: String) = mcpSkillReadId(JsonField.of(mcpSkillReadId))

        /**
         * Sets [Builder.mcpSkillReadId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.mcpSkillReadId] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun mcpSkillReadId(mcpSkillReadId: JsonField<String>) = apply {
            this.mcpSkillReadId = mcpSkillReadId
        }

        /** Timestamp when the confirmation was processed. Null while it is queued. */
        fun processedAt(processedAt: OffsetDateTime?) =
            processedAt(JsonField.ofNullable(processedAt))

        /** Alias for calling [Builder.processedAt] with `processedAt.orElse(null)`. */
        fun processedAt(processedAt: Optional<OffsetDateTime>) =
            processedAt(processedAt.getOrNull())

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
         * The subagent thread this confirmation was routed to. Null when it was routed to the
         * primary thread.
         */
        fun sessionThreadId(sessionThreadId: String?) =
            sessionThreadId(JsonField.ofNullable(sessionThreadId))

        /** Alias for calling [Builder.sessionThreadId] with `sessionThreadId.orElse(null)`. */
        fun sessionThreadId(sessionThreadId: Optional<String>) =
            sessionThreadId(sessionThreadId.getOrNull())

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

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("user.mcp_skill_confirmation")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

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
         * Returns an immutable instance of [BetaManagedAgentsUserMcpSkillConfirmationEvent].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .id()
         * .decision()
         * .mcpSkillReadId()
         * .processedAt()
         * .sessionThreadId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsUserMcpSkillConfirmationEvent =
            BetaManagedAgentsUserMcpSkillConfirmationEvent(
                checkRequired("id", id),
                checkRequired("decision", decision),
                checkRequired("mcpSkillReadId", mcpSkillReadId),
                checkRequired("processedAt", processedAt),
                checkRequired("sessionThreadId", sessionThreadId),
                type,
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
    fun validate(): BetaManagedAgentsUserMcpSkillConfirmationEvent = apply {
        if (validated) {
            return@apply
        }

        id()
        decision().validate()
        mcpSkillReadId()
        processedAt()
        sessionThreadId()
        _type().let {
            if (it != JsonValue.from("user.mcp_skill_confirmation")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (if (id.asKnown().isPresent) 1 else 0) +
            (decision.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mcpSkillReadId.asKnown().isPresent) 1 else 0) +
            (if (processedAt.asKnown().isPresent) 1 else 0) +
            (if (sessionThreadId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("user.mcp_skill_confirmation")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsUserMcpSkillConfirmationEvent &&
            id == other.id &&
            decision == other.decision &&
            mcpSkillReadId == other.mcpSkillReadId &&
            processedAt == other.processedAt &&
            sessionThreadId == other.sessionThreadId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            id,
            decision,
            mcpSkillReadId,
            processedAt,
            sessionThreadId,
            type,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsUserMcpSkillConfirmationEvent{id=$id, decision=$decision, mcpSkillReadId=$mcpSkillReadId, processedAt=$processedAt, sessionThreadId=$sessionThreadId, type=$type, additionalProperties=$additionalProperties}"
}
