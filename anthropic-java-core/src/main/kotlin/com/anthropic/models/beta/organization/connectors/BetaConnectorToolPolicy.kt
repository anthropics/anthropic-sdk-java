package com.anthropic.models.beta.organization.connectors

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
import kotlin.jvm.optionals.getOrNull

/**
 * The most that members may allow for one tool, set by an owner. The `*` entry applies to tools
 * without their own entry.
 */
class BetaConnectorToolPolicy
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val maxPermission: JsonField<MaxPermission>,
    private val toolName: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("max_permission")
        @ExcludeMissing
        maxPermission: JsonField<MaxPermission> = JsonMissing.of(),
        @JsonProperty("tool_name") @ExcludeMissing toolName: JsonField<String> = JsonMissing.of(),
    ) : this(maxPermission, toolName, mutableMapOf())

    /**
     * The most a member may choose for the tool: `allow` (Claude calls it without asking), `ask`
     * (the member approves each call) or `blocked` (the tool cannot be used).
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun maxPermission(): MaxPermission = maxPermission.getRequired("max_permission")

    /**
     * The tool's name, or `*` for the connector-wide default.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun toolName(): String = toolName.getRequired("tool_name")

    /**
     * Returns the raw JSON value of [maxPermission].
     *
     * Unlike [maxPermission], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("max_permission")
    @ExcludeMissing
    fun _maxPermission(): JsonField<MaxPermission> = maxPermission

    /**
     * Returns the raw JSON value of [toolName].
     *
     * Unlike [toolName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("tool_name") @ExcludeMissing fun _toolName(): JsonField<String> = toolName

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
         * Returns a mutable builder for constructing an instance of [BetaConnectorToolPolicy].
         *
         * The following fields are required:
         * ```java
         * .maxPermission()
         * .toolName()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaConnectorToolPolicy]. */
    class Builder internal constructor() {

        private var maxPermission: JsonField<MaxPermission>? = null
        private var toolName: JsonField<String>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(betaConnectorToolPolicy: BetaConnectorToolPolicy) = apply {
            maxPermission = betaConnectorToolPolicy.maxPermission
            toolName = betaConnectorToolPolicy.toolName
            additionalProperties = betaConnectorToolPolicy.additionalProperties.toMutableMap()
        }

        /**
         * The most a member may choose for the tool: `allow` (Claude calls it without asking),
         * `ask` (the member approves each call) or `blocked` (the tool cannot be used).
         */
        fun maxPermission(maxPermission: MaxPermission) = maxPermission(JsonField.of(maxPermission))

        /**
         * Sets [Builder.maxPermission] to an arbitrary JSON value.
         *
         * You should usually call [Builder.maxPermission] with a well-typed [MaxPermission] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun maxPermission(maxPermission: JsonField<MaxPermission>) = apply {
            this.maxPermission = maxPermission
        }

        /** The tool's name, or `*` for the connector-wide default. */
        fun toolName(toolName: String) = toolName(JsonField.of(toolName))

        /**
         * Sets [Builder.toolName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.toolName] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun toolName(toolName: JsonField<String>) = apply { this.toolName = toolName }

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
         * Returns an immutable instance of [BetaConnectorToolPolicy].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .maxPermission()
         * .toolName()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaConnectorToolPolicy =
            BetaConnectorToolPolicy(
                checkRequired("maxPermission", maxPermission),
                checkRequired("toolName", toolName),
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
    fun validate(): BetaConnectorToolPolicy = apply {
        if (validated) {
            return@apply
        }

        maxPermission().validate()
        toolName()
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
        (maxPermission.asKnown().getOrNull()?.validity() ?: 0) +
            (if (toolName.asKnown().isPresent) 1 else 0)

    /**
     * The most a member may choose for the tool: `allow` (Claude calls it without asking), `ask`
     * (the member approves each call) or `blocked` (the tool cannot be used).
     */
    class MaxPermission private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val ALLOW = MaxPermission(JsonField.of("allow"))

            @JvmField val ASK = MaxPermission(JsonField.of("ask"))

            @JvmField val BLOCKED = MaxPermission(JsonField.of("blocked"))

            @JvmStatic
            fun of(value: String): MaxPermission =
                // Intern known values so `==` works
                when (value) {
                    "allow" -> ALLOW
                    "ask" -> ASK
                    "blocked" -> BLOCKED
                    else -> MaxPermission(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): MaxPermission =
                value.asString().getOrNull()?.let { of(it) } ?: MaxPermission(value)
        }

        /** An enum containing [MaxPermission]'s known values. */
        enum class Known {
            ALLOW,
            ASK,
            BLOCKED,
        }

        /**
         * An enum containing [MaxPermission]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [MaxPermission] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            ALLOW,
            ASK,
            BLOCKED,
            /**
             * An enum member indicating that [MaxPermission] was instantiated with an unknown
             * value.
             */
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
                ASK -> Value.ASK
                BLOCKED -> Value.BLOCKED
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
                ASK -> Known.ASK
                BLOCKED -> Known.BLOCKED
                else -> throw AnthropicInvalidDataException("Unknown MaxPermission: $value")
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
        fun validate(): MaxPermission = apply {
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

            return other is MaxPermission && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaConnectorToolPolicy &&
            maxPermission == other.maxPermission &&
            toolName == other.toolName &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(maxPermission, toolName, additionalProperties)
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaConnectorToolPolicy{maxPermission=$maxPermission, toolName=$toolName, additionalProperties=$additionalProperties}"
}
