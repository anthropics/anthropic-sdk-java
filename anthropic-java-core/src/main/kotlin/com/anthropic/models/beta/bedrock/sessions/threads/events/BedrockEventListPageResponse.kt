package com.anthropic.models.beta.bedrock.sessions.threads.events

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkKnown
import com.anthropic.core.checkRequired
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionUpdatedEvent
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSystemMessageEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentMcpElicitationEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentMcpToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionErrorEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserCustomToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserDefineOutcomeEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserInterruptEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserToolConfirmationEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsUserToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentCustomToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMessageEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThinkingEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadContextCompactedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageReceivedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageSentEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionDeletedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionStatusIdleEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionStatusRescheduledEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionStatusRunningEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionStatusTerminatedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionThreadCreatedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionThreadStatusIdleEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionThreadStatusRescheduledEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionThreadStatusRunningEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionThreadStatusTerminatedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanModelRequestEndEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanModelRequestStartEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationEndEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationStartEvent
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Paginated list of events for a single thread within a `session`. */
class BedrockEventListPageResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<List<BetaManagedAgentsBedrockSessionEvent>>,
    private val nextPage: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data")
        @ExcludeMissing
        data: JsonField<List<BetaManagedAgentsBedrockSessionEvent>> = JsonMissing.of(),
        @JsonProperty("next_page") @ExcludeMissing nextPage: JsonField<String> = JsonMissing.of(),
    ) : this(data, nextPage, mutableMapOf())

    /**
     * Events for the thread, ordered by `processed_at`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): List<BetaManagedAgentsBedrockSessionEvent> = data.getRequired("data")

    /**
     * Opaque cursor for the next page. Omitted when there are no more results.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun nextPage(): Optional<String> = nextPage.getOptional("next_page")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data")
    @ExcludeMissing
    fun _data(): JsonField<List<BetaManagedAgentsBedrockSessionEvent>> = data

    /**
     * Returns the raw JSON value of [nextPage].
     *
     * Unlike [nextPage], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("next_page") @ExcludeMissing fun _nextPage(): JsonField<String> = nextPage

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
         * Returns a mutable builder for constructing an instance of [BedrockEventListPageResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()

        /**
         * Returns an immutable instance of [BedrockEventListPageResponse] with the required [data]
         * set to the given value.
         */
        @JvmStatic
        fun of(data: List<BetaManagedAgentsBedrockSessionEvent>) = builder().data(data).build()
    }

    /** A builder for [BedrockEventListPageResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<MutableList<BetaManagedAgentsBedrockSessionEvent>>? = null
        private var nextPage: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(bedrockEventListPageResponse: BedrockEventListPageResponse) = apply {
            data =
                bedrockEventListPageResponse.data
                    .map { it.toMutableList() }
                    .takeUnless { it.isMissing() }
            nextPage = bedrockEventListPageResponse.nextPage
            additionalProperties = bedrockEventListPageResponse.additionalProperties.toMutableMap()
        }

        /** Events for the thread, ordered by `processed_at`. */
        fun data(data: List<BetaManagedAgentsBedrockSessionEvent>) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed
         * `List<BetaManagedAgentsBedrockSessionEvent>` value instead. This method is primarily for
         * setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<List<BetaManagedAgentsBedrockSessionEvent>>) = apply {
            this.data = data.map { it.toMutableList() }
        }

        /**
         * Adds a single [BetaManagedAgentsBedrockSessionEvent] to [Builder.data].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addData(data: BetaManagedAgentsBedrockSessionEvent) = apply {
            this.data =
                (this.data ?: JsonField.of(mutableListOf())).also {
                    checkKnown("data", it).add(data)
                }
        }

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserMessage(userMessage)`.
         */
        fun addData(userMessage: BetaManagedAgentsBedrockUserMessageEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofUserMessage(userMessage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserInterrupt(userInterrupt)`.
         */
        fun addData(userInterrupt: BetaManagedAgentsBedrockUserInterruptEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofUserInterrupt(userInterrupt))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserToolConfirmation(userToolConfirmation)`.
         */
        fun addData(userToolConfirmation: BetaManagedAgentsBedrockUserToolConfirmationEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofUserToolConfirmation(userToolConfirmation)
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserCustomToolResult(userCustomToolResult)`.
         */
        fun addData(userCustomToolResult: BetaManagedAgentsBedrockUserCustomToolResultEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofUserCustomToolResult(userCustomToolResult)
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserDefineOutcome(userDefineOutcome)`.
         */
        fun addData(userDefineOutcome: BetaManagedAgentsBedrockUserDefineOutcomeEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofUserDefineOutcome(userDefineOutcome))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserToolResult(userToolResult)`.
         */
        fun addData(userToolResult: BetaManagedAgentsUserToolResultEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofUserToolResult(userToolResult))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSystemMessage(systemMessage)`.
         */
        fun addData(systemMessage: BetaManagedAgentsBedrockSystemMessageEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSystemMessage(systemMessage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentCustomToolUse(agentCustomToolUse)`.
         */
        fun addData(agentCustomToolUse: BetaManagedAgentsAgentCustomToolUseEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentCustomToolUse(agentCustomToolUse))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentMessage(agentMessage)`.
         */
        fun addData(agentMessage: BetaManagedAgentsAgentMessageEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentMessage(agentMessage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentThinking(agentThinking)`.
         */
        fun addData(agentThinking: BetaManagedAgentsAgentThinkingEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentThinking(agentThinking))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolUse(agentMcpToolUse)`.
         */
        fun addData(agentMcpToolUse: BetaManagedAgentsAgentMcpToolUseEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolUse(agentMcpToolUse))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolResult(agentMcpToolResult)`.
         */
        fun addData(agentMcpToolResult: BetaManagedAgentsBedrockAgentMcpToolResultEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolResult(agentMcpToolResult))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentToolUse(agentToolUse)`.
         */
        fun addData(agentToolUse: BetaManagedAgentsAgentToolUseEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentToolUse(agentToolUse))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentToolResult(agentToolResult)`.
         */
        fun addData(agentToolResult: BetaManagedAgentsBedrockAgentToolResultEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentToolResult(agentToolResult))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageReceived(agentThreadMessageReceived)`.
         */
        fun addData(agentThreadMessageReceived: BetaManagedAgentsAgentThreadMessageReceivedEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageReceived(
                    agentThreadMessageReceived
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageSent(agentThreadMessageSent)`.
         */
        fun addData(agentThreadMessageSent: BetaManagedAgentsAgentThreadMessageSentEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageSent(
                    agentThreadMessageSent
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentThreadContextCompacted(agentThreadContextCompacted)`.
         */
        fun addData(
            agentThreadContextCompacted: BetaManagedAgentsAgentThreadContextCompactedEvent
        ) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofAgentThreadContextCompacted(
                    agentThreadContextCompacted
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionError(sessionError)`.
         */
        fun addData(sessionError: BetaManagedAgentsBedrockSessionErrorEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSessionError(sessionError))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRescheduled(sessionStatusRescheduled)`.
         */
        fun addData(sessionStatusRescheduled: BetaManagedAgentsSessionStatusRescheduledEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRescheduled(
                    sessionStatusRescheduled
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRunning(sessionStatusRunning)`.
         */
        fun addData(sessionStatusRunning: BetaManagedAgentsSessionStatusRunningEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRunning(sessionStatusRunning)
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionStatusIdle(sessionStatusIdle)`.
         */
        fun addData(sessionStatusIdle: BetaManagedAgentsSessionStatusIdleEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSessionStatusIdle(sessionStatusIdle))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionStatusTerminated(sessionStatusTerminated)`.
         */
        fun addData(sessionStatusTerminated: BetaManagedAgentsSessionStatusTerminatedEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionStatusTerminated(
                    sessionStatusTerminated
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionThreadCreated(sessionThreadCreated)`.
         */
        fun addData(sessionThreadCreated: BetaManagedAgentsSessionThreadCreatedEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionThreadCreated(sessionThreadCreated)
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRunning(sessionThreadStatusRunning)`.
         */
        fun addData(sessionThreadStatusRunning: BetaManagedAgentsSessionThreadStatusRunningEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRunning(
                    sessionThreadStatusRunning
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusIdle(sessionThreadStatusIdle)`.
         */
        fun addData(sessionThreadStatusIdle: BetaManagedAgentsSessionThreadStatusIdleEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusIdle(
                    sessionThreadStatusIdle
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusTerminated(sessionThreadStatusTerminated)`.
         */
        fun addData(
            sessionThreadStatusTerminated: BetaManagedAgentsSessionThreadStatusTerminatedEvent
        ) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusTerminated(
                    sessionThreadStatusTerminated
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRescheduled(sessionThreadStatusRescheduled)`.
         */
        fun addData(
            sessionThreadStatusRescheduled: BetaManagedAgentsSessionThreadStatusRescheduledEvent
        ) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRescheduled(
                    sessionThreadStatusRescheduled
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionUpdated(sessionUpdated)`.
         */
        fun addData(sessionUpdated: BetaManagedAgentsBedrockSessionUpdatedEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSessionUpdated(sessionUpdated))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionDeleted(sessionDeleted)`.
         */
        fun addData(sessionDeleted: BetaManagedAgentsSessionDeletedEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSessionDeleted(sessionDeleted))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSessionUsage(sessionUsage)`.
         */
        fun addData(sessionUsage: BetaManagedAgentsSessionUsageEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSessionUsage(sessionUsage))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofAgentMcpElicitation(agentMcpElicitation)`.
         */
        fun addData(agentMcpElicitation: BetaManagedAgentsBedrockAgentMcpElicitationEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofAgentMcpElicitation(agentMcpElicitation))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofUserMcpElicitationResponse(userMcpElicitationResponse)`.
         */
        fun addData(
            userMcpElicitationResponse: BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
        ) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofUserMcpElicitationResponse(
                    userMcpElicitationResponse
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestStart(spanModelRequestStart)`.
         */
        fun addData(spanModelRequestStart: BetaManagedAgentsSpanModelRequestStartEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestStart(spanModelRequestStart)
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestEnd(spanModelRequestEnd)`.
         */
        fun addData(spanModelRequestEnd: BetaManagedAgentsSpanModelRequestEndEvent) =
            addData(BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestEnd(spanModelRequestEnd))

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationStart(spanOutcomeEvaluationStart)`.
         */
        fun addData(spanOutcomeEvaluationStart: BetaManagedAgentsSpanOutcomeEvaluationStartEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationStart(
                    spanOutcomeEvaluationStart
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationOngoing(spanOutcomeEvaluationOngoing)`.
         */
        fun addData(
            spanOutcomeEvaluationOngoing: BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent
        ) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationOngoing(
                    spanOutcomeEvaluationOngoing
                )
            )

        /**
         * Alias for calling [addData] with
         * `BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationEnd(spanOutcomeEvaluationEnd)`.
         */
        fun addData(spanOutcomeEvaluationEnd: BetaManagedAgentsSpanOutcomeEvaluationEndEvent) =
            addData(
                BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationEnd(
                    spanOutcomeEvaluationEnd
                )
            )

        /** Opaque cursor for the next page. Omitted when there are no more results. */
        fun nextPage(nextPage: String) = nextPage(JsonField.of(nextPage))

        /**
         * Sets [Builder.nextPage] to an arbitrary JSON value.
         *
         * You should usually call [Builder.nextPage] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun nextPage(nextPage: JsonField<String>) = apply { this.nextPage = nextPage }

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
         * Returns an immutable instance of [BedrockEventListPageResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BedrockEventListPageResponse =
            BedrockEventListPageResponse(
                checkRequired("data", data).map { it.toImmutable() },
                nextPage,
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
    fun validate(): BedrockEventListPageResponse = apply {
        if (validated) {
            return@apply
        }

        data().forEach { it.validate() }
        nextPage()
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
        (data.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
            (if (nextPage.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BedrockEventListPageResponse &&
            data == other.data &&
            nextPage == other.nextPage &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, nextPage, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BedrockEventListPageResponse{data=$data, nextPage=$nextPage, additionalProperties=$additionalProperties}"
}
