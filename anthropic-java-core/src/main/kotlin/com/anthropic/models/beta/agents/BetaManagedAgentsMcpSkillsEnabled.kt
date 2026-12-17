package com.anthropic.models.beta.agents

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

/** The agent can read this server's skills. */
class BetaManagedAgentsMcpSkillsEnabled
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val defaultConfig: JsonField<BetaManagedAgentsMcpSkillsDefaultConfig>,
    private val type: JsonValue,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("default_config")
        @ExcludeMissing
        defaultConfig: JsonField<BetaManagedAgentsMcpSkillsDefaultConfig> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
    ) : this(defaultConfig, type, mutableMapOf())

    /**
     * Default configuration for all skills from this server.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun defaultConfig(): BetaManagedAgentsMcpSkillsDefaultConfig =
        defaultConfig.getRequired("default_config")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("enabled")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * Returns the raw JSON value of [defaultConfig].
     *
     * Unlike [defaultConfig], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("default_config")
    @ExcludeMissing
    fun _defaultConfig(): JsonField<BetaManagedAgentsMcpSkillsDefaultConfig> = defaultConfig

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
         * [BetaManagedAgentsMcpSkillsEnabled].
         *
         * The following fields are required:
         * ```java
         * .defaultConfig()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaManagedAgentsMcpSkillsEnabled] with the required
         * [defaultConfig] set to the given value.
         */
        @JvmStatic
        fun of(defaultConfig: BetaManagedAgentsMcpSkillsDefaultConfig) =
            builder().defaultConfig(defaultConfig).build()
    }

    /** A builder for [BetaManagedAgentsMcpSkillsEnabled]. */
    class Builder internal constructor() {

        private var defaultConfig: JsonField<BetaManagedAgentsMcpSkillsDefaultConfig>? = null
        private var type: JsonValue = JsonValue.from("enabled")
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaManagedAgentsMcpSkillsEnabled: BetaManagedAgentsMcpSkillsEnabled) =
            apply {
                defaultConfig = betaManagedAgentsMcpSkillsEnabled.defaultConfig
                type = betaManagedAgentsMcpSkillsEnabled.type
                additionalProperties =
                    betaManagedAgentsMcpSkillsEnabled.additionalProperties.toMutableMap()
            }

        /** Default configuration for all skills from this server. */
        fun defaultConfig(defaultConfig: BetaManagedAgentsMcpSkillsDefaultConfig) =
            defaultConfig(JsonField.of(defaultConfig))

        /**
         * Sets [Builder.defaultConfig] to an arbitrary JSON value.
         *
         * You should usually call [Builder.defaultConfig] with a well-typed
         * [BetaManagedAgentsMcpSkillsDefaultConfig] value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun defaultConfig(defaultConfig: JsonField<BetaManagedAgentsMcpSkillsDefaultConfig>) =
            apply {
                this.defaultConfig = defaultConfig
            }

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("enabled")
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
         * Returns an immutable instance of [BetaManagedAgentsMcpSkillsEnabled].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .defaultConfig()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsMcpSkillsEnabled =
            BetaManagedAgentsMcpSkillsEnabled(
                checkRequired("defaultConfig", defaultConfig),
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
    fun validate(): BetaManagedAgentsMcpSkillsEnabled = apply {
        if (validated) {
            return@apply
        }

        defaultConfig().validate()
        _type().let {
            if (it != JsonValue.from("enabled")) {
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
        (defaultConfig.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("enabled")) 1 else 0 }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsMcpSkillsEnabled &&
            defaultConfig == other.defaultConfig &&
            type == other.type &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(defaultConfig, type, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsMcpSkillsEnabled{defaultConfig=$defaultConfig, type=$type, additionalProperties=$additionalProperties}"
}
