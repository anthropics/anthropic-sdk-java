package com.anthropic.models.beta.userprofiles

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

/**
 * Anthropic's enforcement status of this profile: `unrestricted`, `pending`, `restricted` or
 * `banned`. More values may be added; read a value you do not recognize as `restricted`.
 */
class BetaUserProfileEnforcementStatus private constructor(private val value: JsonField<String>) :
    Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val UNRESTRICTED = BetaUserProfileEnforcementStatus(JsonField.of("unrestricted"))

        @JvmField val PENDING = BetaUserProfileEnforcementStatus(JsonField.of("pending"))

        @JvmField val RESTRICTED = BetaUserProfileEnforcementStatus(JsonField.of("restricted"))

        @JvmField val BANNED = BetaUserProfileEnforcementStatus(JsonField.of("banned"))

        @JvmStatic
        fun of(value: String): BetaUserProfileEnforcementStatus =
            // Intern known values so `==` works
            when (value) {
                "unrestricted" -> UNRESTRICTED
                "pending" -> PENDING
                "restricted" -> RESTRICTED
                "banned" -> BANNED
                else -> BetaUserProfileEnforcementStatus(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): BetaUserProfileEnforcementStatus =
            value.asString().getOrNull()?.let { of(it) } ?: BetaUserProfileEnforcementStatus(value)
    }

    /** An enum containing [BetaUserProfileEnforcementStatus]'s known values. */
    enum class Known {
        UNRESTRICTED,
        PENDING,
        RESTRICTED,
        BANNED,
    }

    /**
     * An enum containing [BetaUserProfileEnforcementStatus]'s known values, as well as an
     * [_UNKNOWN] member.
     *
     * An instance of [BetaUserProfileEnforcementStatus] can contain an unknown value in a couple of
     * cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        UNRESTRICTED,
        PENDING,
        RESTRICTED,
        BANNED,
        /**
         * An enum member indicating that [BetaUserProfileEnforcementStatus] was instantiated with
         * an unknown value.
         */
        _UNKNOWN,
    }

    /**
     * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN] if
     * the class was instantiated with an unknown value.
     *
     * Use the [known] method instead if you're certain the value is always known or if you want to
     * throw for the unknown case.
     */
    fun value(): Value =
        when (this) {
            UNRESTRICTED -> Value.UNRESTRICTED
            PENDING -> Value.PENDING
            RESTRICTED -> Value.RESTRICTED
            BANNED -> Value.BANNED
            else -> Value._UNKNOWN
        }

    /**
     * Returns an enum member corresponding to this class instance's value.
     *
     * Use the [value] method instead if you're uncertain the value is always known and don't want
     * to throw for the unknown case.
     *
     * @throws AnthropicInvalidDataException if this class instance's value is a not a known member.
     */
    fun known(): Known =
        when (this) {
            UNRESTRICTED -> Known.UNRESTRICTED
            PENDING -> Known.PENDING
            RESTRICTED -> Known.RESTRICTED
            BANNED -> Known.BANNED
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaUserProfileEnforcementStatus: $value"
                )
        }

    /**
     * Returns this class instance's primitive wire representation.
     *
     * This differs from the [toString] method because that method is primarily for debugging and
     * generally doesn't throw.
     *
     * @throws AnthropicInvalidDataException if this class instance's value does not have the
     *   expected primitive type.
     */
    fun asString(): String =
        _value().asString().orElseThrow { AnthropicInvalidDataException("Value is not a String") }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): BetaUserProfileEnforcementStatus = apply {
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaUserProfileEnforcementStatus && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
