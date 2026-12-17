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
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** URL-based MCP server connection as returned in API responses. */
class BetaManagedAgentsMcpServerUrlDefinition
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val name: JsonField<String>,
    private val skills: JsonField<BetaManagedAgentsMcpSkills>,
    private val type: JsonValue,
    private val url: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("name") @ExcludeMissing name: JsonField<String> = JsonMissing.of(),
        @JsonProperty("skills")
        @ExcludeMissing
        skills: JsonField<BetaManagedAgentsMcpSkills> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("url") @ExcludeMissing url: JsonField<String> = JsonMissing.of(),
    ) : this(name, skills, type, url, mutableMapOf())

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun name(): String = name.getRequired("name")

    /**
     * Whether the agent can read this server's skills.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun skills(): Optional<BetaManagedAgentsMcpSkills> = skills.getOptional("skills")

    /**
     * Expected to always return the following:
     * ```java
     * JsonValue.from("url")
     * ```
     *
     * However, this method can be useful for debugging and logging (e.g. if the server responded
     * with an unexpected value).
     */
    @JsonProperty("type") @ExcludeMissing fun _type(): JsonValue = type

    /**
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun url(): String = url.getRequired("url")

    /**
     * Returns the raw JSON value of [name].
     *
     * Unlike [name], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("name") @ExcludeMissing fun _name(): JsonField<String> = name

    /**
     * Returns the raw JSON value of [skills].
     *
     * Unlike [skills], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("skills")
    @ExcludeMissing
    fun _skills(): JsonField<BetaManagedAgentsMcpSkills> = skills

    /**
     * Returns the raw JSON value of [url].
     *
     * Unlike [url], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("url") @ExcludeMissing fun _url(): JsonField<String> = url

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
         * [BetaManagedAgentsMcpServerUrlDefinition].
         *
         * The following fields are required:
         * ```java
         * .name()
         * .skills()
         * .url()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaManagedAgentsMcpServerUrlDefinition]. */
    class Builder internal constructor() {

        private var name: JsonField<String>? = null
        private var skills: JsonField<BetaManagedAgentsMcpSkills>? = null
        private var type: JsonValue = JsonValue.from("url")
        private var url: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaManagedAgentsMcpServerUrlDefinition: BetaManagedAgentsMcpServerUrlDefinition
        ) = apply {
            name = betaManagedAgentsMcpServerUrlDefinition.name
            skills = betaManagedAgentsMcpServerUrlDefinition.skills
            type = betaManagedAgentsMcpServerUrlDefinition.type
            url = betaManagedAgentsMcpServerUrlDefinition.url
            additionalProperties =
                betaManagedAgentsMcpServerUrlDefinition.additionalProperties.toMutableMap()
        }

        fun name(name: String) = name(JsonField.of(name))

        /**
         * Sets [Builder.name] to an arbitrary JSON value.
         *
         * You should usually call [Builder.name] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun name(name: JsonField<String>) = apply { this.name = name }

        /** Whether the agent can read this server's skills. */
        fun skills(skills: BetaManagedAgentsMcpSkills?) = skills(JsonField.ofNullable(skills))

        /** Alias for calling [Builder.skills] with `skills.orElse(null)`. */
        fun skills(skills: Optional<BetaManagedAgentsMcpSkills>) = skills(skills.getOrNull())

        /**
         * Sets [Builder.skills] to an arbitrary JSON value.
         *
         * You should usually call [Builder.skills] with a well-typed [BetaManagedAgentsMcpSkills]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun skills(skills: JsonField<BetaManagedAgentsMcpSkills>) = apply { this.skills = skills }

        /** Alias for calling [skills] with `BetaManagedAgentsMcpSkills.ofEnabled(enabled)`. */
        fun skills(enabled: BetaManagedAgentsMcpSkillsEnabled) =
            skills(BetaManagedAgentsMcpSkills.ofEnabled(enabled))

        /**
         * Alias for calling [skills] with the following:
         * ```java
         * BetaManagedAgentsMcpSkillsEnabled.builder()
         *     .defaultConfig(defaultConfig)
         *     .build()
         * ```
         */
        fun enabledSkills(defaultConfig: BetaManagedAgentsMcpSkillsDefaultConfig) =
            skills(BetaManagedAgentsMcpSkillsEnabled.builder().defaultConfig(defaultConfig).build())

        /** Alias for calling [skills] with `BetaManagedAgentsMcpSkills.ofDisabled(disabled)`. */
        fun skills(disabled: BetaManagedAgentsMcpSkillsDisabled) =
            skills(BetaManagedAgentsMcpSkills.ofDisabled(disabled))

        /**
         * Sets the field to an arbitrary JSON value.
         *
         * It is usually unnecessary to call this method because the field defaults to the
         * following:
         * ```java
         * JsonValue.from("url")
         * ```
         *
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun type(type: JsonValue) = apply { this.type = type }

        fun url(url: String) = url(JsonField.of(url))

        /**
         * Sets [Builder.url] to an arbitrary JSON value.
         *
         * You should usually call [Builder.url] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun url(url: JsonField<String>) = apply { this.url = url }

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
         * Returns an immutable instance of [BetaManagedAgentsMcpServerUrlDefinition].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .name()
         * .skills()
         * .url()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaManagedAgentsMcpServerUrlDefinition =
            BetaManagedAgentsMcpServerUrlDefinition(
                checkRequired("name", name),
                checkRequired("skills", skills),
                type,
                checkRequired("url", url),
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
    fun validate(): BetaManagedAgentsMcpServerUrlDefinition = apply {
        if (validated) {
            return@apply
        }

        name()
        skills().ifPresent { it.validate() }
        _type().let {
            if (it != JsonValue.from("url")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        url()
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
        (if (name.asKnown().isPresent) 1 else 0) +
            (skills.asKnown().getOrNull()?.validity() ?: 0) +
            type.let { if (it == JsonValue.from("url")) 1 else 0 } +
            (if (url.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsMcpServerUrlDefinition &&
            name == other.name &&
            skills == other.skills &&
            type == other.type &&
            url == other.url &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(name, skills, type, url, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaManagedAgentsMcpServerUrlDefinition{name=$name, skills=$skills, type=$type, url=REDACTED, additionalProperties=$additionalProperties}"
}
