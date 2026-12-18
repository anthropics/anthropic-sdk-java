package com.anthropic.models.beta.organization.analytics

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonCreator
import kotlin.jvm.optionals.getOrNull

/**
 * Publicly documented product surfaces. `claude_tag` is Claude Tag, the Claude product in Slack.
 * `chat_cowork_unified` is Chat and Cowork unified, Cowork's features inside claude.ai chat: chat
 * and Cowork usage by a member who has it turned on is reported under this value instead of `chat`
 * or `cowork`. It is accepted as a filter only where Chat and Cowork unified is available.
 * `claude_meetings` is work that Claude Meetings runs for the organization rather than for a user
 * account. Some of that work is reported under `claude_code` instead, including work from before
 * the organization's reports began to show `claude_meetings`. Other Claude Meetings usage, such as
 * Claude using a member's connectors in a meeting, is reported as a member's own usage and not
 * under `claude_meetings`. `science` is Claude Science. Use of the Claude Science plugin in chat
 * and Cowork can be reported under `chat`, `cowork`, or `chat_cowork_unified` instead.
 */
class BetaAnalyticsUsageCostProductFilter
private constructor(private val value: JsonField<String>) : Enum {

    /**
     * Returns this class instance's raw value.
     *
     * This is usually only useful if this instance was deserialized from data that doesn't match
     * any known member, and you want to know that value. For example, if the SDK is on an older
     * version than the API, then the API may respond with new members that the SDK is unaware of.
     */
    @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

    companion object {

        @JvmField val CHAT = BetaAnalyticsUsageCostProductFilter(JsonField.of("chat"))

        @JvmField
        val CHAT_COWORK_UNIFIED =
            BetaAnalyticsUsageCostProductFilter(JsonField.of("chat_cowork_unified"))

        @JvmField val CLAUDE_CODE = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_code"))

        @JvmField
        val CLAUDE_CONSOLE = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_console"))

        @JvmField
        val CLAUDE_DESIGN = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_design"))

        @JvmField
        val CLAUDE_IN_CHROME = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_in_chrome"))

        @JvmField
        val CLAUDE_MEETINGS = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_meetings"))

        @JvmField val CLAUDE_TAG = BetaAnalyticsUsageCostProductFilter(JsonField.of("claude_tag"))

        @JvmField val COWORK = BetaAnalyticsUsageCostProductFilter(JsonField.of("cowork"))

        @JvmField
        val MANAGED_AGENTS_API =
            BetaAnalyticsUsageCostProductFilter(JsonField.of("managed_agents_api"))

        @JvmField
        val MESSAGE_BATCHES_API =
            BetaAnalyticsUsageCostProductFilter(JsonField.of("message_batches_api"))

        @JvmField
        val MESSAGES_API = BetaAnalyticsUsageCostProductFilter(JsonField.of("messages_api"))

        @JvmField
        val OFFICE_AGENT = BetaAnalyticsUsageCostProductFilter(JsonField.of("office_agent"))

        @JvmField val SCIENCE = BetaAnalyticsUsageCostProductFilter(JsonField.of("science"))

        @JvmStatic
        fun of(value: String): BetaAnalyticsUsageCostProductFilter =
            // Intern known values so `==` works
            when (value) {
                "chat" -> CHAT
                "chat_cowork_unified" -> CHAT_COWORK_UNIFIED
                "claude_code" -> CLAUDE_CODE
                "claude_console" -> CLAUDE_CONSOLE
                "claude_design" -> CLAUDE_DESIGN
                "claude_in_chrome" -> CLAUDE_IN_CHROME
                "claude_meetings" -> CLAUDE_MEETINGS
                "claude_tag" -> CLAUDE_TAG
                "cowork" -> COWORK
                "managed_agents_api" -> MANAGED_AGENTS_API
                "message_batches_api" -> MESSAGE_BATCHES_API
                "messages_api" -> MESSAGES_API
                "office_agent" -> OFFICE_AGENT
                "science" -> SCIENCE
                else -> BetaAnalyticsUsageCostProductFilter(JsonField.of(value))
            }

        @JsonCreator
        @JvmStatic
        fun of(value: JsonField<String>): BetaAnalyticsUsageCostProductFilter =
            value.asString().getOrNull()?.let { of(it) }
                ?: BetaAnalyticsUsageCostProductFilter(value)
    }

    /** An enum containing [BetaAnalyticsUsageCostProductFilter]'s known values. */
    enum class Known {
        CHAT,
        CHAT_COWORK_UNIFIED,
        CLAUDE_CODE,
        CLAUDE_CONSOLE,
        CLAUDE_DESIGN,
        CLAUDE_IN_CHROME,
        CLAUDE_MEETINGS,
        CLAUDE_TAG,
        COWORK,
        MANAGED_AGENTS_API,
        MESSAGE_BATCHES_API,
        MESSAGES_API,
        OFFICE_AGENT,
        SCIENCE,
    }

    /**
     * An enum containing [BetaAnalyticsUsageCostProductFilter]'s known values, as well as an
     * [_UNKNOWN] member.
     *
     * An instance of [BetaAnalyticsUsageCostProductFilter] can contain an unknown value in a couple
     * of cases:
     * - It was deserialized from data that doesn't match any known member. For example, if the SDK
     *   is on an older version than the API, then the API may respond with new members that the SDK
     *   is unaware of.
     * - It was constructed with an arbitrary value using the [of] method.
     */
    enum class Value {
        CHAT,
        CHAT_COWORK_UNIFIED,
        CLAUDE_CODE,
        CLAUDE_CONSOLE,
        CLAUDE_DESIGN,
        CLAUDE_IN_CHROME,
        CLAUDE_MEETINGS,
        CLAUDE_TAG,
        COWORK,
        MANAGED_AGENTS_API,
        MESSAGE_BATCHES_API,
        MESSAGES_API,
        OFFICE_AGENT,
        SCIENCE,
        /**
         * An enum member indicating that [BetaAnalyticsUsageCostProductFilter] was instantiated
         * with an unknown value.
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
            CHAT -> Value.CHAT
            CHAT_COWORK_UNIFIED -> Value.CHAT_COWORK_UNIFIED
            CLAUDE_CODE -> Value.CLAUDE_CODE
            CLAUDE_CONSOLE -> Value.CLAUDE_CONSOLE
            CLAUDE_DESIGN -> Value.CLAUDE_DESIGN
            CLAUDE_IN_CHROME -> Value.CLAUDE_IN_CHROME
            CLAUDE_MEETINGS -> Value.CLAUDE_MEETINGS
            CLAUDE_TAG -> Value.CLAUDE_TAG
            COWORK -> Value.COWORK
            MANAGED_AGENTS_API -> Value.MANAGED_AGENTS_API
            MESSAGE_BATCHES_API -> Value.MESSAGE_BATCHES_API
            MESSAGES_API -> Value.MESSAGES_API
            OFFICE_AGENT -> Value.OFFICE_AGENT
            SCIENCE -> Value.SCIENCE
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
            CHAT -> Known.CHAT
            CHAT_COWORK_UNIFIED -> Known.CHAT_COWORK_UNIFIED
            CLAUDE_CODE -> Known.CLAUDE_CODE
            CLAUDE_CONSOLE -> Known.CLAUDE_CONSOLE
            CLAUDE_DESIGN -> Known.CLAUDE_DESIGN
            CLAUDE_IN_CHROME -> Known.CLAUDE_IN_CHROME
            CLAUDE_MEETINGS -> Known.CLAUDE_MEETINGS
            CLAUDE_TAG -> Known.CLAUDE_TAG
            COWORK -> Known.COWORK
            MANAGED_AGENTS_API -> Known.MANAGED_AGENTS_API
            MESSAGE_BATCHES_API -> Known.MESSAGE_BATCHES_API
            MESSAGES_API -> Known.MESSAGES_API
            OFFICE_AGENT -> Known.OFFICE_AGENT
            SCIENCE -> Known.SCIENCE
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaAnalyticsUsageCostProductFilter: $value"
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
    fun validate(): BetaAnalyticsUsageCostProductFilter = apply {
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

        return other is BetaAnalyticsUsageCostProductFilter && value == other.value
    }

    override fun hashCode() = value.hashCode()

    override fun toString() = value.toString()
}
