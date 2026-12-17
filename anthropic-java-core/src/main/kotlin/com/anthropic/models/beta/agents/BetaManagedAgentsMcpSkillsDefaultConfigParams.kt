package com.anthropic.models.beta.agents

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Default configuration for all skills from an MCP server. */
class BetaManagedAgentsMcpSkillsDefaultConfigParams
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val permissionPolicy: JsonField<BetaManagedAgentsMcpSkillPermissionPolicy>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("permission_policy")
        @ExcludeMissing
        permissionPolicy: JsonField<BetaManagedAgentsMcpSkillPermissionPolicy> = JsonMissing.of()
    ) : this(permissionPolicy, mutableMapOf())

    /**
     * Permission policy for reading a skill. Defaults to `ask_once`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun permissionPolicy(): Optional<BetaManagedAgentsMcpSkillPermissionPolicy> =
        permissionPolicy.getOptional("permission_policy")

    /**
     * Returns the raw JSON value of [permissionPolicy].
     *
     * Unlike [permissionPolicy], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("permission_policy")
    @ExcludeMissing
    fun _permissionPolicy(): JsonField<BetaManagedAgentsMcpSkillPermissionPolicy> = permissionPolicy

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
         * [BetaManagedAgentsMcpSkillsDefaultConfigParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsMcpSkillsDefaultConfigParams]. */
    class Builder internal constructor() {

        private var permissionPolicy: JsonField<BetaManagedAgentsMcpSkillPermissionPolicy> =
            JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsMcpSkillsDefaultConfigParams:
                BetaManagedAgentsMcpSkillsDefaultConfigParams
        ) = apply {
            permissionPolicy = betaManagedAgentsMcpSkillsDefaultConfigParams.permissionPolicy
            additionalProperties =
                betaManagedAgentsMcpSkillsDefaultConfigParams.additionalProperties.toMutableMap()
        }

        /** Permission policy for reading a skill. Defaults to `ask_once`. */
        fun permissionPolicy(permissionPolicy: BetaManagedAgentsMcpSkillPermissionPolicy?) =
            permissionPolicy(JsonField.ofNullable(permissionPolicy))

        /** Alias for calling [Builder.permissionPolicy] with `permissionPolicy.orElse(null)`. */
        fun permissionPolicy(
            permissionPolicy: Optional<BetaManagedAgentsMcpSkillPermissionPolicy>
        ) = permissionPolicy(permissionPolicy.getOrNull())

        /**
         * Sets [Builder.permissionPolicy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.permissionPolicy] with a well-typed
         * [BetaManagedAgentsMcpSkillPermissionPolicy] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun permissionPolicy(
            permissionPolicy: JsonField<BetaManagedAgentsMcpSkillPermissionPolicy>
        ) = apply { this.permissionPolicy = permissionPolicy }

        /**
         * Alias for calling [permissionPolicy] with
         * `BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(alwaysAllow)`.
         */
        fun permissionPolicy(alwaysAllow: BetaManagedAgentsAlwaysAllowPolicy) =
            permissionPolicy(BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(alwaysAllow))

        /**
         * Alias for calling [permissionPolicy] with
         * `BetaManagedAgentsMcpSkillPermissionPolicy.ofAskOnce(askOnce)`.
         */
        fun permissionPolicy(askOnce: BetaManagedAgentsAskOncePolicy) =
            permissionPolicy(BetaManagedAgentsMcpSkillPermissionPolicy.ofAskOnce(askOnce))

        /**
         * Alias for calling [permissionPolicy] with
         * `BetaManagedAgentsMcpSkillPermissionPolicy.ofAuto(auto)`.
         */
        fun permissionPolicy(auto: BetaManagedAgentsAutoPolicy) =
            permissionPolicy(BetaManagedAgentsMcpSkillPermissionPolicy.ofAuto(auto))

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
         * Returns an immutable instance of [BetaManagedAgentsMcpSkillsDefaultConfigParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): BetaManagedAgentsMcpSkillsDefaultConfigParams =
            BetaManagedAgentsMcpSkillsDefaultConfigParams(
                permissionPolicy,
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
    fun validate(): BetaManagedAgentsMcpSkillsDefaultConfigParams = apply {
        if (validated) {
            return@apply
        }

        permissionPolicy().ifPresent { it.validate() }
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
    internal fun validity(): Int = (permissionPolicy.asKnown().getOrNull()?.validity() ?: 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsMcpSkillsDefaultConfigParams &&
            permissionPolicy == other.permissionPolicy &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(permissionPolicy, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsMcpSkillsDefaultConfigParams{permissionPolicy=$permissionPolicy, additionalProperties=$additionalProperties}"
}
