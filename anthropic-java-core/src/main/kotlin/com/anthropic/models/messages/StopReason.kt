package com.anthropic.models.messages

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

class StopReason private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val END_TURN = StopReason(JsonField.of("end_turn"))

        @JvmField val MAX_TOKENS = StopReason(JsonField.of("max_tokens"))

        @JvmField val STOP_SEQUENCE = StopReason(JsonField.of("stop_sequence"))

        @JvmField val TOOL_USE = StopReason(JsonField.of("tool_use"))

        @JvmField val PAUSE_TURN = StopReason(JsonField.of("pause_turn"))

        @JvmField val REFUSAL = StopReason(JsonField.of("refusal"))

        @JvmField
        val MODEL_CONTEXT_WINDOW_EXCEEDED =
            StopReason(JsonField.of("model_context_window_exceeded"))

        @JvmField
        val SCHEMA_ENFORCEMENT_FAILED = StopReason(JsonField.of("schema_enforcement_failed"))

        @JvmStatic
        fun of(value: String): StopReason =
            // Intern known values so `==` works
            when (value) {
                "end_turn" -> END_TURN
                "max_tokens" -> MAX_TOKENS
                "stop_sequence" -> STOP_SEQUENCE
                "tool_use" -> TOOL_USE
                "pause_turn" -> PAUSE_TURN
                "refusal" -> REFUSAL
                "model_context_window_exceeded" -> MODEL_CONTEXT_WINDOW_EXCEEDED
                "schema_enforcement_failed" -> SCHEMA_ENFORCEMENT_FAILED
                else -> StopReason(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): StopReason =
            value.asString().getOrNull()?.let { of(it) } ?: StopReason(value)
    }

    /** An enum containing [StopReason]'s known values. */
    enum class Known {
        END_TURN,
        MAX_TOKENS,
        STOP_SEQUENCE,
        TOOL_USE,
        PAUSE_TURN,
        REFUSAL,
        MODEL_CONTEXT_WINDOW_EXCEEDED,
        SCHEMA_ENFORCEMENT_FAILED,
    }

    /**
     * An enum containing [StopReason]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [StopReason] can contain an unknown value in a couple of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        END_TURN,
        MAX_TOKENS,
        STOP_SEQUENCE,
        TOOL_USE,
        PAUSE_TURN,
        REFUSAL,
        MODEL_CONTEXT_WINDOW_EXCEEDED,
        SCHEMA_ENFORCEMENT_FAILED,
        /** An enum member indicating that [StopReason] was instantiated with an unknown value. */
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
            END_TURN -> Value.END_TURN
            MAX_TOKENS -> Value.MAX_TOKENS
            STOP_SEQUENCE -> Value.STOP_SEQUENCE
            TOOL_USE -> Value.TOOL_USE
            PAUSE_TURN -> Value.PAUSE_TURN
            REFUSAL -> Value.REFUSAL
            MODEL_CONTEXT_WINDOW_EXCEEDED -> Value.MODEL_CONTEXT_WINDOW_EXCEEDED
            SCHEMA_ENFORCEMENT_FAILED -> Value.SCHEMA_ENFORCEMENT_FAILED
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
            END_TURN -> Known.END_TURN
            MAX_TOKENS -> Known.MAX_TOKENS
            STOP_SEQUENCE -> Known.STOP_SEQUENCE
            TOOL_USE -> Known.TOOL_USE
            PAUSE_TURN -> Known.PAUSE_TURN
            REFUSAL -> Known.REFUSAL
            MODEL_CONTEXT_WINDOW_EXCEEDED -> Known.MODEL_CONTEXT_WINDOW_EXCEEDED
            SCHEMA_ENFORCEMENT_FAILED -> Known.SCHEMA_ENFORCEMENT_FAILED
            else -> throw AnthropicInvalidDataException("Unknown StopReason: $value")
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
    fun validate(): StopReason = apply {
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

        return other is StopReason && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
