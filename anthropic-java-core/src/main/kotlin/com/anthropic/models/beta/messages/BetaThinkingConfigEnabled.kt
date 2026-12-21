package com.anthropic.models.beta.messages

import com.anthropic.core.Enum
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

class BetaThinkingConfigEnabled
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val budgetTokens: JsonField<Long>,
    private val type: JsonValue,
    private val blockBinding: JsonField<BetaThinkingBlockBinding>,
    private val display: JsonField<Display>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("budget_tokens")
        @ExcludeMissing
        budgetTokens: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("type") @ExcludeMissing type: JsonValue = JsonMissing.of(),
        @JsonProperty("block_binding")
        @ExcludeMissing
        blockBinding: JsonField<BetaThinkingBlockBinding> = JsonMissing.of(),
        @JsonProperty("display") @ExcludeMissing display: JsonField<Display> = JsonMissing.of(),
    ) : this(budgetTokens, type, blockBinding, display, mutableMapOf())

    /**
     * Determines how many tokens Claude can use for its internal reasoning process. Larger budgets
     * can enable more thorough analysis for complex problems, improving response quality.
     *
     * Must be ≥1024 and less than `max_tokens`.
     *
     * See
     * [extended thinking](https://platform.claude.com/docs/en/build-with-claude/extended-thinking)
     * for details.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun budgetTokens(): Long = budgetTokens.getRequired("budget_tokens")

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
     * Controls for block binding: what happens when a thinking block this request sends back fails
     * the conversation check. `null`, absent or an empty object means every default.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun blockBinding(): Optional<BetaThinkingBlockBinding> =
        blockBinding.getOptional("block_binding")

    /**
     * Controls how thinking content appears in the response. When set to `summarized`, thinking is
     * returned normally. When set to `omitted`, thinking content is redacted but a signature is
     * returned for multi-turn continuity. The default depends on the model; see
     * [Controlling thinking display](https://platform.claude.com/docs/en/build-with-claude/thinking#controlling-thinking-display).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun display(): Optional<Display> = display.getOptional("display")

    /**
     * Returns the raw JSON value of [budgetTokens].
     *
     * Unlike [budgetTokens], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("budget_tokens")
    @ExcludeMissing
    fun _budgetTokens(): JsonField<Long> = budgetTokens

    /**
     * Returns the raw JSON value of [blockBinding].
     *
     * Unlike [blockBinding], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("block_binding")
    @ExcludeMissing
    fun _blockBinding(): JsonField<BetaThinkingBlockBinding> = blockBinding

    /**
     * Returns the raw JSON value of [display].
     *
     * Unlike [display], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("display") @ExcludeMissing fun _display(): JsonField<Display> = display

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
         * Returns a mutable builder for constructing an instance of [BetaThinkingConfigEnabled].
         *
         * The following fields are required:
         * ```java
         * .budgetTokens()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BetaThinkingConfigEnabled] with the required
         * [budgetTokens] set to the given value.
         */
        @JvmStatic fun of(budgetTokens: Long) = builder().budgetTokens(budgetTokens).build()
    }

    /** A builder for [BetaThinkingConfigEnabled]. */
    class Builder internal constructor() {

        private var budgetTokens: JsonField<Long>? = null
        private var type: JsonValue = JsonValue.from("enabled")
        private var blockBinding: JsonField<BetaThinkingBlockBinding> = JsonMissing.of()
        private var display: JsonField<Display> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaThinkingConfigEnabled: BetaThinkingConfigEnabled) = apply {
            budgetTokens = betaThinkingConfigEnabled.budgetTokens
            type = betaThinkingConfigEnabled.type
            blockBinding = betaThinkingConfigEnabled.blockBinding
            display = betaThinkingConfigEnabled.display
            additionalProperties = betaThinkingConfigEnabled.additionalProperties.toMutableMap()
        }

        /**
         * Determines how many tokens Claude can use for its internal reasoning process. Larger
         * budgets can enable more thorough analysis for complex problems, improving response
         * quality.
         *
         * Must be ≥1024 and less than `max_tokens`.
         *
         * See
         * [extended thinking](https://platform.claude.com/docs/en/build-with-claude/extended-thinking)
         * for details.
         */
        fun budgetTokens(budgetTokens: Long) = budgetTokens(JsonField.of(budgetTokens))

        /**
         * Sets [Builder.budgetTokens] to an arbitrary JSON value.
         *
         * You should usually call [Builder.budgetTokens] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun budgetTokens(budgetTokens: JsonField<Long>) = apply { this.budgetTokens = budgetTokens }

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

        /**
         * Controls for block binding: what happens when a thinking block this request sends back
         * fails the conversation check. `null`, absent or an empty object means every default.
         */
        fun blockBinding(blockBinding: BetaThinkingBlockBinding?) =
            blockBinding(JsonField.ofNullable(blockBinding))

        /** Alias for calling [Builder.blockBinding] with `blockBinding.orElse(null)`. */
        fun blockBinding(blockBinding: Optional<BetaThinkingBlockBinding>) =
            blockBinding(blockBinding.getOrNull())

        /**
         * Sets [Builder.blockBinding] to an arbitrary JSON value.
         *
         * You should usually call [Builder.blockBinding] with a well-typed
         * [BetaThinkingBlockBinding] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun blockBinding(blockBinding: JsonField<BetaThinkingBlockBinding>) = apply {
            this.blockBinding = blockBinding
        }

        /**
         * Controls how thinking content appears in the response. When set to `summarized`, thinking
         * is returned normally. When set to `omitted`, thinking content is redacted but a signature
         * is returned for multi-turn continuity. The default depends on the model; see
         * [Controlling thinking display](https://platform.claude.com/docs/en/build-with-claude/thinking#controlling-thinking-display).
         */
        fun display(display: Display?) = display(JsonField.ofNullable(display))

        /** Alias for calling [Builder.display] with `display.orElse(null)`. */
        fun display(display: Optional<Display>) = display(display.getOrNull())

        /**
         * Sets [Builder.display] to an arbitrary JSON value.
         *
         * You should usually call [Builder.display] with a well-typed [Display] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun display(display: JsonField<Display>) = apply { this.display = display }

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
         * Returns an immutable instance of [BetaThinkingConfigEnabled].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .budgetTokens()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaThinkingConfigEnabled =
            BetaThinkingConfigEnabled(
                checkRequired("budgetTokens", budgetTokens),
                type,
                blockBinding,
                display,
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
    fun validate(): BetaThinkingConfigEnabled = apply {
        if (validated) {
            return@apply
        }

        budgetTokens()
        _type().let {
            if (it != JsonValue.from("enabled")) {
                throw AnthropicInvalidDataException("'type' is invalid, received $it")
            }
        }
        blockBinding().ifPresent { it.validate() }
        display().ifPresent { it.validate() }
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
        (if (budgetTokens.asKnown().isPresent) 1 else 0) +
            type.let { if (it == JsonValue.from("enabled")) 1 else 0 } +
            (blockBinding.asKnown().getOrNull()?.validity() ?: 0) +
            (display.asKnown().getOrNull()?.validity() ?: 0)

    /**
     * Controls how thinking content appears in the response. When set to `summarized`, thinking is
     * returned normally. When set to `omitted`, thinking content is redacted but a signature is
     * returned for multi-turn continuity. The default depends on the model; see
     * [Controlling thinking display](https://platform.claude.com/docs/en/build-with-claude/thinking#controlling-thinking-display).
     */
    class Display private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val SUMMARIZED = Display(JsonField.of("summarized"))

            @JvmField val OMITTED = Display(JsonField.of("omitted"))

            @JvmField val UPDATES = Display(JsonField.of("updates"))

            @JvmField val TITLES = Display(JsonField.of("titles"))

            @JvmStatic
            fun of(value: String): Display =
                // Intern known values so `==` works
                when (value) {
                    "summarized" -> SUMMARIZED
                    "omitted" -> OMITTED
                    "updates" -> UPDATES
                    "titles" -> TITLES
                    else -> Display(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Display =
                value.asString().getOrNull()?.let { of(it) } ?: Display(value)
        }

        /** An enum containing [Display]'s known values. */
        enum class Known {
            SUMMARIZED,
            OMITTED,
            UPDATES,
            TITLES,
        }

        /**
         * An enum containing [Display]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Display] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            SUMMARIZED,
            OMITTED,
            UPDATES,
            TITLES,
            /** An enum member indicating that [Display] was instantiated with an unknown value. */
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
                SUMMARIZED -> Value.SUMMARIZED
                OMITTED -> Value.OMITTED
                UPDATES -> Value.UPDATES
                TITLES -> Value.TITLES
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
                SUMMARIZED -> Known.SUMMARIZED
                OMITTED -> Known.OMITTED
                UPDATES -> Known.UPDATES
                TITLES -> Known.TITLES
                else -> throw AnthropicInvalidDataException("Unknown Display: $value")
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
        fun validate(): Display = apply {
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

            return other is Display && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaThinkingConfigEnabled &&
            budgetTokens == other.budgetTokens &&
            type == other.type &&
            blockBinding == other.blockBinding &&
            display == other.display &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(budgetTokens, type, blockBinding, display, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaThinkingConfigEnabled{budgetTokens=$budgetTokens, type=$type, blockBinding=$blockBinding, display=$display, additionalProperties=$additionalProperties}"
}
