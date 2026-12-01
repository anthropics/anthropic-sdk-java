package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

/**
 * Memory tool identifier. `memory_list`, `memory_read` and `memory_search` read. `memory_write`,
 * `memory_str_replace`, `memory_append` and `memory_delete` write.
 */
class BetaManagedAgentsMemoryToolName private constructor(private val value: JsonField<String>) :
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

        @JvmField val MEMORY_LIST = BetaManagedAgentsMemoryToolName(JsonField.of("memory_list"))

        @JvmField val MEMORY_READ = BetaManagedAgentsMemoryToolName(JsonField.of("memory_read"))

        @JvmField val MEMORY_SEARCH = BetaManagedAgentsMemoryToolName(JsonField.of("memory_search"))

        @JvmField val MEMORY_WRITE = BetaManagedAgentsMemoryToolName(JsonField.of("memory_write"))

        @JvmField
        val MEMORY_STR_REPLACE = BetaManagedAgentsMemoryToolName(JsonField.of("memory_str_replace"))

        @JvmField val MEMORY_APPEND = BetaManagedAgentsMemoryToolName(JsonField.of("memory_append"))

        @JvmField val MEMORY_DELETE = BetaManagedAgentsMemoryToolName(JsonField.of("memory_delete"))

        @JvmStatic
        fun of(value: String): BetaManagedAgentsMemoryToolName =
            // Intern known values so `==` works
            when (value) {
                "memory_list" -> MEMORY_LIST
                "memory_read" -> MEMORY_READ
                "memory_search" -> MEMORY_SEARCH
                "memory_write" -> MEMORY_WRITE
                "memory_str_replace" -> MEMORY_STR_REPLACE
                "memory_append" -> MEMORY_APPEND
                "memory_delete" -> MEMORY_DELETE
                else -> BetaManagedAgentsMemoryToolName(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): BetaManagedAgentsMemoryToolName =
            value.asString().getOrNull()?.let { of(it) } ?: BetaManagedAgentsMemoryToolName(value)
    }

    /** An enum containing [BetaManagedAgentsMemoryToolName]'s known values. */
    enum class Known {
        MEMORY_LIST,
        MEMORY_READ,
        MEMORY_SEARCH,
        MEMORY_WRITE,
        MEMORY_STR_REPLACE,
        MEMORY_APPEND,
        MEMORY_DELETE,
    }

    /**
     * An enum containing [BetaManagedAgentsMemoryToolName]'s known values, as well as an [_UNKNOWN]
     * member.
     *
     * An instance of [BetaManagedAgentsMemoryToolName] can contain an unknown value in a couple of
     * cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        MEMORY_LIST,
        MEMORY_READ,
        MEMORY_SEARCH,
        MEMORY_WRITE,
        MEMORY_STR_REPLACE,
        MEMORY_APPEND,
        MEMORY_DELETE,
        /**
         * An enum member indicating that [BetaManagedAgentsMemoryToolName] was instantiated with an
         * unknown value.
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
            MEMORY_LIST -> Value.MEMORY_LIST
            MEMORY_READ -> Value.MEMORY_READ
            MEMORY_SEARCH -> Value.MEMORY_SEARCH
            MEMORY_WRITE -> Value.MEMORY_WRITE
            MEMORY_STR_REPLACE -> Value.MEMORY_STR_REPLACE
            MEMORY_APPEND -> Value.MEMORY_APPEND
            MEMORY_DELETE -> Value.MEMORY_DELETE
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
            MEMORY_LIST -> Known.MEMORY_LIST
            MEMORY_READ -> Known.MEMORY_READ
            MEMORY_SEARCH -> Known.MEMORY_SEARCH
            MEMORY_WRITE -> Known.MEMORY_WRITE
            MEMORY_STR_REPLACE -> Known.MEMORY_STR_REPLACE
            MEMORY_APPEND -> Known.MEMORY_APPEND
            MEMORY_DELETE -> Known.MEMORY_DELETE
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsMemoryToolName: $value"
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
    fun validate(): BetaManagedAgentsMemoryToolName = apply {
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

        return other is BetaManagedAgentsMemoryToolName && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
