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
import java.util.Collections
import java.util.Objects
import kotlin.jvm.optionals.getOrNull

/**
 * Parameters for approving or denying a pending request to read a skill. If that request has a
 * `skill_version`, the approval covers every file in that version for this session. The approval
 * expires if the MCP server is removed or its `url` or `skills` field changes. It can also expire
 * once the session has many newer approvals.
 */
class BetaManagedAgentsUserMcpSkillConfirmationEventParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val decision: JsonField<BetaManagedAgentsMcpSkillDecisionParams>,
    private val mcpSkillReadId: JsonField<String>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("decision")
        @ExcludeMissing
        decision: JsonField<BetaManagedAgentsMcpSkillDecisionParams> = JsonMissing.of(),
        @JsonProperty("mcp_skill_read_id")
        @ExcludeMissing
        mcpSkillReadId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(decision, mcpSkillReadId, type, mutableMapOf())

    /**
     * Whether to allow or deny the read.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun decision(): BetaManagedAgentsMcpSkillDecisionParams = decision.getRequired("decision")

    /**
     * The id of the `agent.mcp_skill_read` event this confirmation answers. That event has
     * `evaluated_permission` `ask`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun mcpSkillReadId(): String = mcpSkillReadId.getRequired("mcp_skill_read_id")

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
     * Returns the raw JSON value of [decision].
     *
     * Unlike [decision], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("decision")
    @ExcludeMissing
    fun _decision(): JsonField<BetaManagedAgentsMcpSkillDecisionParams> = decision

    /**
     * Returns the raw JSON value of [mcpSkillReadId].
     *
     * Unlike [mcpSkillReadId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("mcp_skill_read_id")
    @ExcludeMissing
    fun _mcpSkillReadId(): JsonField<String> = mcpSkillReadId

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
         * [BetaManagedAgentsUserMcpSkillConfirmationEventParams].
         *
         * The following fields are required:
         * ```java
         * .decision()
         * .mcpSkillReadId()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsUserMcpSkillConfirmationEventParams]. */
    class Builder internal constructor() {

        private var decision: JsonField<BetaManagedAgentsMcpSkillDecisionParams>? = null
        private var mcpSkillReadId: JsonField<String>? = null
        private var type: JsonValue = JsonValue.from("user.mcp_skill_confirmation")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsUserMcpSkillConfirmationEventParams:
                BetaManagedAgentsUserMcpSkillConfirmationEventParams
        ) = apply {
            decision = betaManagedAgentsUserMcpSkillConfirmationEventParams.decision
            mcpSkillReadId = betaManagedAgentsUserMcpSkillConfirmationEventParams.mcpSkillReadId
            type = betaManagedAgentsUserMcpSkillConfirmationEventParams.type
            additionalProperties =
                betaManagedAgentsUserMcpSkillConfirmationEventParams.additionalProperties
                    .toMutableMap()
        }

        /** Whether to allow or deny the read. */
        fun decision(decision: BetaManagedAgentsMcpSkillDecisionParams) =
            decision(JsonField.of(decision))

        /**
         * Sets [Builder.decision] to an arbitrary JSON value.
         *
         * You should usually call [Builder.decision] with a well-typed
         * [BetaManagedAgentsMcpSkillDecisionParams] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun decision(decision: JsonField<BetaManagedAgentsMcpSkillDecisionParams>) = apply {
            this.decision = decision
        }

        /**
         * Alias for calling [decision] with
         * `BetaManagedAgentsMcpSkillDecisionParams.ofAllow(allow)`.
         */
        fun decision(allow: BetaManagedAgentsMcpSkillDecisionAllowParams) =
            decision(BetaManagedAgentsMcpSkillDecisionParams.ofAllow(allow))

        /**
         * Alias for calling [decision] with `BetaManagedAgentsMcpSkillDecisionParams.ofDeny(deny)`.
         */
        fun decision(deny: BetaManagedAgentsMcpSkillDecisionDenyParams) =
            decision(BetaManagedAgentsMcpSkillDecisionParams.ofDeny(deny))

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
         * Returns an immutable instance of [BetaManagedAgentsUserMcpSkillConfirmationEventParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .decision()
         * .mcpSkillReadId()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsUserMcpSkillConfirmationEventParams =
            BetaManagedAgentsUserMcpSkillConfirmationEventParams(
                checkRequired("decision", decision),
                checkRequired("mcpSkillReadId", mcpSkillReadId),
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
    fun validate(): BetaManagedAgentsUserMcpSkillConfirmationEventParams = apply {
        if (validated) {
            return@apply
        }

        decision().validate()
        mcpSkillReadId()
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
        (decision.asKnown().getOrNull()?.validity() ?: 0) +
            (if (mcpSkillReadId.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("user.mcp_skill_confirmation")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsUserMcpSkillConfirmationEventParams &&
            decision == other.decision &&
            mcpSkillReadId == other.mcpSkillReadId &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(decision, mcpSkillReadId, type, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsUserMcpSkillConfirmationEventParams{decision=$decision, mcpSkillReadId=$mcpSkillReadId, type=$type, additionalProperties=$additionalProperties}"
}
