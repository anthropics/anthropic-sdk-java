package com.anthropic.models.beta.messages

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

class BetaStopReason private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val END_TURN = BetaStopReason(JsonField.of("end_turn"))

        @JvmField val MAX_TOKENS = BetaStopReason(JsonField.of("max_tokens"))

        @JvmField val STOP_SEQUENCE = BetaStopReason(JsonField.of("stop_sequence"))

        @JvmField val TOOL_USE = BetaStopReason(JsonField.of("tool_use"))

        @JvmField val PAUSE_TURN = BetaStopReason(JsonField.of("pause_turn"))

        @JvmField val SERVER_TIMEOUT = BetaStopReason(JsonField.of("server_timeout"))

        @JvmField val COMPACTION = BetaStopReason(JsonField.of("compaction"))

        @JvmField val REFUSAL = BetaStopReason(JsonField.of("refusal"))

        @JvmField
        val MODEL_CONTEXT_WINDOW_EXCEEDED =
            BetaStopReason(JsonField.of("model_context_window_exceeded"))

        @JvmField
        val SCHEMA_ENFORCEMENT_FAILED = BetaStopReason(JsonField.of("schema_enforcement_failed"))

        @JvmStatic
        fun of(value: String): BetaStopReason =
            // Intern known values so `==` works
            when (value) {
                "end_turn" -> END_TURN
                "max_tokens" -> MAX_TOKENS
                "stop_sequence" -> STOP_SEQUENCE
                "tool_use" -> TOOL_USE
                "pause_turn" -> PAUSE_TURN
                "server_timeout" -> SERVER_TIMEOUT
                "compaction" -> COMPACTION
                "refusal" -> REFUSAL
                "model_context_window_exceeded" -> MODEL_CONTEXT_WINDOW_EXCEEDED
                "schema_enforcement_failed" -> SCHEMA_ENFORCEMENT_FAILED
                else -> BetaStopReason(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): BetaStopReason =
            value.asString().getOrNull()?.let { of(it) } ?: BetaStopReason(value)
    }

    /** An enum containing [BetaStopReason]'s known values. */
    enum class Known {
        END_TURN,
        MAX_TOKENS,
        STOP_SEQUENCE,
        TOOL_USE,
        PAUSE_TURN,
        SERVER_TIMEOUT,
        COMPACTION,
        REFUSAL,
        MODEL_CONTEXT_WINDOW_EXCEEDED,
        SCHEMA_ENFORCEMENT_FAILED,
    }

    /**
     * An enum containing [BetaStopReason]'s known values, as well as an [_UNKNOWN] member.
     *
     * An instance of [BetaStopReason] can contain an unknown value in a couple of cases:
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
        SERVER_TIMEOUT,
        COMPACTION,
        REFUSAL,
        MODEL_CONTEXT_WINDOW_EXCEEDED,
        SCHEMA_ENFORCEMENT_FAILED,
        /**
         * An enum member indicating that [BetaStopReason] was instantiated with an unknown value.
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
            END_TURN -> Value.END_TURN
            MAX_TOKENS -> Value.MAX_TOKENS
            STOP_SEQUENCE -> Value.STOP_SEQUENCE
            TOOL_USE -> Value.TOOL_USE
            PAUSE_TURN -> Value.PAUSE_TURN
            SERVER_TIMEOUT -> Value.SERVER_TIMEOUT
            COMPACTION -> Value.COMPACTION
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
            SERVER_TIMEOUT -> Known.SERVER_TIMEOUT
            COMPACTION -> Known.COMPACTION
            REFUSAL -> Known.REFUSAL
            MODEL_CONTEXT_WINDOW_EXCEEDED -> Known.MODEL_CONTEXT_WINDOW_EXCEEDED
            SCHEMA_ENFORCEMENT_FAILED -> Known.SCHEMA_ENFORCEMENT_FAILED
            else -> throw AnthropicInvalidDataException("Unknown BetaStopReason: $value")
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
    fun validate(): BetaStopReason = apply {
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

        return other is BetaStopReason && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
