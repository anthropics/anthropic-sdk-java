package com.anthropic.models.beta.bedrock.sessions.threads

import com.anthropic.core.BaseDeserializer
import com.anthropic.core.BaseSerializer
import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.getOrThrow
import com.anthropic.core.getProperty
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionUpdatedEvent
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSystemMessageEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentMcpElicitationEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentMcpToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockAgentToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionErrorEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserCustomToolResultEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserDefineOutcomeEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserInterruptEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserToolConfirmationEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentMessagePreview
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentThinkingPreview
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsStartEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsStartEventPreview
import com.anthropic.models.beta.sessions.BetaManagedAgentsUserToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentCustomToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentEvaluatedPermission
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMessageEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThinkingEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadContextCompactedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageReceivedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageSentEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolEvaluation
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionDeletedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionRefusalStopDetails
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
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.core.JsonGenerator
import com.fasterxml.jackson.core.ObjectCodec
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.SerializerProvider
import com.fasterxml.jackson.databind.annotation.JsonDeserialize
import com.fasterxml.jackson.databind.annotation.JsonSerialize
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Server-sent event in a single thread's stream. */
@JsonDeserialize(using = BetaManagedAgentsStreamBedrockSessionThreadEvents.Deserializer::class)
@JsonSerialize(using = BetaManagedAgentsStreamBedrockSessionThreadEvents.Serializer::class)
class BetaManagedAgentsStreamBedrockSessionThreadEvents
private constructor(
    private val userMessage: BetaManagedAgentsBedrockUserMessageEvent? = null,
    private val userInterrupt: BetaManagedAgentsBedrockUserInterruptEvent? = null,
    private val userToolConfirmation: BetaManagedAgentsBedrockUserToolConfirmationEvent? = null,
    private val userCustomToolResult: BetaManagedAgentsBedrockUserCustomToolResultEvent? = null,
    private val userDefineOutcome: BetaManagedAgentsBedrockUserDefineOutcomeEvent? = null,
    private val userToolResult: BetaManagedAgentsUserToolResultEvent? = null,
    private val systemMessage: BetaManagedAgentsBedrockSystemMessageEvent? = null,
    private val agentCustomToolUse: BetaManagedAgentsAgentCustomToolUseEvent? = null,
    private val agentMessage: BetaManagedAgentsAgentMessageEvent? = null,
    private val agentThinking: BetaManagedAgentsAgentThinkingEvent? = null,
    private val agentMcpToolUse: BetaManagedAgentsAgentMcpToolUseEvent? = null,
    private val agentMcpToolResult: BetaManagedAgentsBedrockAgentMcpToolResultEvent? = null,
    private val agentToolUse: BetaManagedAgentsAgentToolUseEvent? = null,
    private val agentToolResult: BetaManagedAgentsBedrockAgentToolResultEvent? = null,
    private val agentThreadMessageReceived: BetaManagedAgentsAgentThreadMessageReceivedEvent? =
        null,
    private val agentThreadMessageSent: BetaManagedAgentsAgentThreadMessageSentEvent? = null,
    private val agentThreadContextCompacted: BetaManagedAgentsAgentThreadContextCompactedEvent? =
        null,
    private val sessionError: BetaManagedAgentsBedrockSessionErrorEvent? = null,
    private val sessionStatusRescheduled: BetaManagedAgentsSessionStatusRescheduledEvent? = null,
    private val sessionStatusRunning: BetaManagedAgentsSessionStatusRunningEvent? = null,
    private val sessionStatusIdle: BetaManagedAgentsSessionStatusIdleEvent? = null,
    private val sessionStatusTerminated: BetaManagedAgentsSessionStatusTerminatedEvent? = null,
    private val sessionThreadCreated: BetaManagedAgentsSessionThreadCreatedEvent? = null,
    private val sessionThreadStatusRunning: BetaManagedAgentsSessionThreadStatusRunningEvent? =
        null,
    private val sessionThreadStatusIdle: BetaManagedAgentsSessionThreadStatusIdleEvent? = null,
    private val sessionThreadStatusTerminated:
        BetaManagedAgentsSessionThreadStatusTerminatedEvent? =
        null,
    private val sessionThreadStatusRescheduled:
        BetaManagedAgentsSessionThreadStatusRescheduledEvent? =
        null,
    private val sessionUpdated: BetaManagedAgentsBedrockSessionUpdatedEvent? = null,
    private val sessionDeleted: BetaManagedAgentsSessionDeletedEvent? = null,
    private val sessionUsage: BetaManagedAgentsSessionUsageEvent? = null,
    private val agentMcpElicitation: BetaManagedAgentsBedrockAgentMcpElicitationEvent? = null,
    private val userMcpElicitationResponse:
        BetaManagedAgentsBedrockUserMcpElicitationResponseEvent? =
        null,
    private val spanModelRequestStart: BetaManagedAgentsSpanModelRequestStartEvent? = null,
    private val spanModelRequestEnd: BetaManagedAgentsSpanModelRequestEndEvent? = null,
    private val spanOutcomeEvaluationStart: BetaManagedAgentsSpanOutcomeEvaluationStartEvent? =
        null,
    private val spanOutcomeEvaluationOngoing: BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent? =
        null,
    private val spanOutcomeEvaluationEnd: BetaManagedAgentsSpanOutcomeEvaluationEndEvent? = null,
    private val eventStart: BetaManagedAgentsStartEvent? = null,
    private val eventDelta: BetaManagedAgentsDeltaEvent? = null,
    private val _json: JsonValue? = null,
) {

    fun type(): Type =
        when {
            userMessage != null -> Type.USER_MESSAGE
            userInterrupt != null -> Type.USER_INTERRUPT
            userToolConfirmation != null -> Type.USER_TOOL_CONFIRMATION
            userCustomToolResult != null -> Type.USER_CUSTOM_TOOL_RESULT
            userDefineOutcome != null -> Type.USER_DEFINE_OUTCOME
            userToolResult != null -> Type.USER_TOOL_RESULT
            systemMessage != null -> Type.SYSTEM_MESSAGE
            agentCustomToolUse != null -> Type.AGENT_CUSTOM_TOOL_USE
            agentMessage != null -> Type.AGENT_MESSAGE
            agentThinking != null -> Type.AGENT_THINKING
            agentMcpToolUse != null -> Type.AGENT_MCP_TOOL_USE
            agentMcpToolResult != null -> Type.AGENT_MCP_TOOL_RESULT
            agentToolUse != null -> Type.AGENT_TOOL_USE
            agentToolResult != null -> Type.AGENT_TOOL_RESULT
            agentThreadMessageReceived != null -> Type.AGENT_THREAD_MESSAGE_RECEIVED
            agentThreadMessageSent != null -> Type.AGENT_THREAD_MESSAGE_SENT
            agentThreadContextCompacted != null -> Type.AGENT_THREAD_CONTEXT_COMPACTED
            sessionError != null -> Type.SESSION_ERROR
            sessionStatusRescheduled != null -> Type.SESSION_STATUS_RESCHEDULED
            sessionStatusRunning != null -> Type.SESSION_STATUS_RUNNING
            sessionStatusIdle != null -> Type.SESSION_STATUS_IDLE
            sessionStatusTerminated != null -> Type.SESSION_STATUS_TERMINATED
            sessionThreadCreated != null -> Type.SESSION_THREAD_CREATED
            sessionThreadStatusRunning != null -> Type.SESSION_THREAD_STATUS_RUNNING
            sessionThreadStatusIdle != null -> Type.SESSION_THREAD_STATUS_IDLE
            sessionThreadStatusTerminated != null -> Type.SESSION_THREAD_STATUS_TERMINATED
            sessionThreadStatusRescheduled != null -> Type.SESSION_THREAD_STATUS_RESCHEDULED
            sessionUpdated != null -> Type.SESSION_UPDATED
            sessionDeleted != null -> Type.SESSION_DELETED
            sessionUsage != null -> Type.SESSION_USAGE
            agentMcpElicitation != null -> Type.AGENT_MCP_ELICITATION
            userMcpElicitationResponse != null -> Type.USER_MCP_ELICITATION_RESPONSE
            spanModelRequestStart != null -> Type.SPAN_MODEL_REQUEST_START
            spanModelRequestEnd != null -> Type.SPAN_MODEL_REQUEST_END
            spanOutcomeEvaluationStart != null -> Type.SPAN_OUTCOME_EVALUATION_START
            spanOutcomeEvaluationOngoing != null -> Type.SPAN_OUTCOME_EVALUATION_ONGOING
            spanOutcomeEvaluationEnd != null -> Type.SPAN_OUTCOME_EVALUATION_END
            eventStart != null -> Type.EVENT_START
            eventDelta != null -> Type.EVENT_DELTA
            else -> Type.of(_json?.asObject()?.getOrNull()?.get("type") ?: JsonMissing.of())
        }

    fun id(): Optional<String> =
        when {
            userMessage != null -> Optional.of(userMessage.id())
            userInterrupt != null -> Optional.of(userInterrupt.id())
            userToolConfirmation != null -> Optional.of(userToolConfirmation.id())
            userCustomToolResult != null -> Optional.of(userCustomToolResult.id())
            userDefineOutcome != null -> Optional.of(userDefineOutcome.id())
            userToolResult != null -> Optional.of(userToolResult.id())
            systemMessage != null -> Optional.of(systemMessage.id())
            agentCustomToolUse != null -> Optional.of(agentCustomToolUse.id())
            agentMessage != null -> Optional.of(agentMessage.id())
            agentThinking != null -> Optional.of(agentThinking.id())
            agentMcpToolUse != null -> Optional.of(agentMcpToolUse.id())
            agentMcpToolResult != null -> Optional.of(agentMcpToolResult.id())
            agentToolUse != null -> Optional.of(agentToolUse.id())
            agentToolResult != null -> Optional.of(agentToolResult.id())
            agentThreadMessageReceived != null -> Optional.of(agentThreadMessageReceived.id())
            agentThreadMessageSent != null -> Optional.of(agentThreadMessageSent.id())
            agentThreadContextCompacted != null -> Optional.of(agentThreadContextCompacted.id())
            sessionError != null -> Optional.of(sessionError.id())
            sessionStatusRescheduled != null -> Optional.of(sessionStatusRescheduled.id())
            sessionStatusRunning != null -> Optional.of(sessionStatusRunning.id())
            sessionStatusIdle != null -> Optional.of(sessionStatusIdle.id())
            sessionStatusTerminated != null -> Optional.of(sessionStatusTerminated.id())
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.id())
            sessionThreadStatusRunning != null -> Optional.of(sessionThreadStatusRunning.id())
            sessionThreadStatusIdle != null -> Optional.of(sessionThreadStatusIdle.id())
            sessionThreadStatusTerminated != null -> Optional.of(sessionThreadStatusTerminated.id())
            sessionThreadStatusRescheduled != null ->
                Optional.of(sessionThreadStatusRescheduled.id())
            sessionUpdated != null -> Optional.of(sessionUpdated.id())
            sessionDeleted != null -> Optional.of(sessionDeleted.id())
            sessionUsage != null -> Optional.of(sessionUsage.id())
            agentMcpElicitation != null -> Optional.of(agentMcpElicitation.id())
            userMcpElicitationResponse != null -> Optional.of(userMcpElicitationResponse.id())
            spanModelRequestStart != null -> Optional.of(spanModelRequestStart.id())
            spanModelRequestEnd != null -> Optional.of(spanModelRequestEnd.id())
            spanOutcomeEvaluationStart != null -> Optional.of(spanOutcomeEvaluationStart.id())
            spanOutcomeEvaluationOngoing != null -> Optional.of(spanOutcomeEvaluationOngoing.id())
            spanOutcomeEvaluationEnd != null -> Optional.of(spanOutcomeEvaluationEnd.id())
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("id").asKnown()
        }

    fun sentBy(): Optional<BetaManagedAgentsCallerIdentity> =
        when {
            userMessage != null -> userMessage.sentBy()
            userInterrupt != null -> userInterrupt.sentBy()
            userToolConfirmation != null -> userToolConfirmation.sentBy()
            userCustomToolResult != null -> userCustomToolResult.sentBy()
            userDefineOutcome != null -> userDefineOutcome.sentBy()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> systemMessage.sentBy()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> sessionUpdated.sentBy()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.sentBy()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<BetaManagedAgentsCallerIdentity>("sent_by").asKnown()
        }

    fun processedAt(): Optional<OffsetDateTime> =
        when {
            userMessage != null -> userMessage.processedAt()
            userInterrupt != null -> userInterrupt.processedAt()
            userToolConfirmation != null -> userToolConfirmation.processedAt()
            userCustomToolResult != null -> userCustomToolResult.processedAt()
            userDefineOutcome != null -> Optional.of(userDefineOutcome.processedAt())
            userToolResult != null -> userToolResult.processedAt()
            systemMessage != null -> systemMessage.processedAt()
            agentCustomToolUse != null -> Optional.of(agentCustomToolUse.processedAt())
            agentMessage != null -> Optional.of(agentMessage.processedAt())
            agentThinking != null -> Optional.of(agentThinking.processedAt())
            agentMcpToolUse != null -> Optional.of(agentMcpToolUse.processedAt())
            agentMcpToolResult != null -> agentMcpToolResult.processedAt()
            agentToolUse != null -> Optional.of(agentToolUse.processedAt())
            agentToolResult != null -> agentToolResult.processedAt()
            agentThreadMessageReceived != null ->
                Optional.of(agentThreadMessageReceived.processedAt())
            agentThreadMessageSent != null -> Optional.of(agentThreadMessageSent.processedAt())
            agentThreadContextCompacted != null ->
                Optional.of(agentThreadContextCompacted.processedAt())
            sessionError != null -> Optional.of(sessionError.processedAt())
            sessionStatusRescheduled != null -> Optional.of(sessionStatusRescheduled.processedAt())
            sessionStatusRunning != null -> Optional.of(sessionStatusRunning.processedAt())
            sessionStatusIdle != null -> Optional.of(sessionStatusIdle.processedAt())
            sessionStatusTerminated != null -> Optional.of(sessionStatusTerminated.processedAt())
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.processedAt())
            sessionThreadStatusRunning != null ->
                Optional.of(sessionThreadStatusRunning.processedAt())
            sessionThreadStatusIdle != null -> Optional.of(sessionThreadStatusIdle.processedAt())
            sessionThreadStatusTerminated != null ->
                Optional.of(sessionThreadStatusTerminated.processedAt())
            sessionThreadStatusRescheduled != null ->
                Optional.of(sessionThreadStatusRescheduled.processedAt())
            sessionUpdated != null -> Optional.of(sessionUpdated.processedAt())
            sessionDeleted != null -> Optional.of(sessionDeleted.processedAt())
            sessionUsage != null -> Optional.of(sessionUsage.processedAt())
            agentMcpElicitation != null -> Optional.of(agentMcpElicitation.processedAt())
            userMcpElicitationResponse != null -> userMcpElicitationResponse.processedAt()
            spanModelRequestStart != null -> Optional.of(spanModelRequestStart.processedAt())
            spanModelRequestEnd != null -> Optional.of(spanModelRequestEnd.processedAt())
            spanOutcomeEvaluationStart != null ->
                Optional.of(spanOutcomeEvaluationStart.processedAt())
            spanOutcomeEvaluationOngoing != null ->
                Optional.of(spanOutcomeEvaluationOngoing.processedAt())
            spanOutcomeEvaluationEnd != null -> Optional.of(spanOutcomeEvaluationEnd.processedAt())
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<OffsetDateTime>("processed_at").asKnown()
        }

    fun sessionThreadId(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> userInterrupt.sessionThreadId()
            userToolConfirmation != null -> userToolConfirmation.sessionThreadId()
            userCustomToolResult != null -> userCustomToolResult.sessionThreadId()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> userToolResult.sessionThreadId()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> agentCustomToolUse.sessionThreadId()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> agentMcpToolUse.sessionThreadId()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> agentToolUse.sessionThreadId()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.sessionThreadId())
            sessionThreadStatusRunning != null ->
                Optional.of(sessionThreadStatusRunning.sessionThreadId())
            sessionThreadStatusIdle != null ->
                Optional.of(sessionThreadStatusIdle.sessionThreadId())
            sessionThreadStatusTerminated != null ->
                Optional.of(sessionThreadStatusTerminated.sessionThreadId())
            sessionThreadStatusRescheduled != null ->
                Optional.of(sessionThreadStatusRescheduled.sessionThreadId())
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> agentMcpElicitation.sessionThreadId()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.sessionThreadId()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("session_thread_id").asKnown()
        }

    fun toolUseId(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.of(userToolConfirmation.toolUseId())
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.of(userToolResult.toolUseId())
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.of(agentToolResult.toolUseId())
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("tool_use_id").asKnown()
        }

    fun isError(): Optional<Boolean> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> userCustomToolResult.isError()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> userToolResult.isError()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.of(agentMcpToolResult.isError())
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.of(agentToolResult.isError())
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> spanModelRequestEnd.isError()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<Boolean>("is_error").asKnown()
        }

    fun outcomeId(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.of(userDefineOutcome.outcomeId())
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null ->
                Optional.of(spanOutcomeEvaluationStart.outcomeId())
            spanOutcomeEvaluationOngoing != null ->
                Optional.of(spanOutcomeEvaluationOngoing.outcomeId())
            spanOutcomeEvaluationEnd != null -> Optional.of(spanOutcomeEvaluationEnd.outcomeId())
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("outcome_id").asKnown()
        }

    fun name(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.of(agentCustomToolUse.name())
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.of(agentMcpToolUse.name())
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.of(agentToolUse.name())
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("name").asKnown()
        }

    fun evaluatedPermission(): Optional<BetaManagedAgentsAgentEvaluatedPermission> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> agentCustomToolUse.evaluatedPermission()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> agentMcpToolUse.evaluatedPermission()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> agentToolUse.evaluatedPermission()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else ->
                _json
                    .getProperty<BetaManagedAgentsAgentEvaluatedPermission>("evaluated_permission")
                    .asKnown()
        }

    fun evaluation(): Optional<BetaManagedAgentsAgentToolEvaluation> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> agentCustomToolUse.evaluation()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> agentMcpToolUse.evaluation()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> agentToolUse.evaluation()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<BetaManagedAgentsAgentToolEvaluation>("evaluation").asKnown()
        }

    fun mcpServerName(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.of(agentMcpToolUse.mcpServerName())
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.of(agentMcpElicitation.mcpServerName())
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("mcp_server_name").asKnown()
        }

    fun mcpToolUseId(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.of(agentMcpToolResult.mcpToolUseId())
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.of(agentMcpElicitation.mcpToolUseId())
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("mcp_tool_use_id").asKnown()
        }

    fun stopDetails(): Optional<BetaManagedAgentsSessionRefusalStopDetails> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> sessionStatusIdle.stopDetails()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> sessionThreadStatusIdle.stopDetails()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else ->
                _json
                    .getProperty<BetaManagedAgentsSessionRefusalStopDetails>("stop_details")
                    .asKnown()
        }

    fun agentName(): Optional<String> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.of(sessionThreadCreated.agentName())
            sessionThreadStatusRunning != null ->
                Optional.of(sessionThreadStatusRunning.agentName())
            sessionThreadStatusIdle != null -> Optional.of(sessionThreadStatusIdle.agentName())
            sessionThreadStatusTerminated != null ->
                Optional.of(sessionThreadStatusTerminated.agentName())
            sessionThreadStatusRescheduled != null ->
                Optional.of(sessionThreadStatusRescheduled.agentName())
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<String>("agent_name").asKnown()
        }

    fun budget(): Optional<BetaManagedAgentsBudgetLimit> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> sessionUpdated.budget()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> sessionUsage.budget()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null -> Optional.empty()
            spanOutcomeEvaluationOngoing != null -> Optional.empty()
            spanOutcomeEvaluationEnd != null -> Optional.empty()
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<BetaManagedAgentsBudgetLimit>("budget").asKnown()
        }

    fun iteration(): Optional<Int> =
        when {
            userMessage != null -> Optional.empty()
            userInterrupt != null -> Optional.empty()
            userToolConfirmation != null -> Optional.empty()
            userCustomToolResult != null -> Optional.empty()
            userDefineOutcome != null -> Optional.empty()
            userToolResult != null -> Optional.empty()
            systemMessage != null -> Optional.empty()
            agentCustomToolUse != null -> Optional.empty()
            agentMessage != null -> Optional.empty()
            agentThinking != null -> Optional.empty()
            agentMcpToolUse != null -> Optional.empty()
            agentMcpToolResult != null -> Optional.empty()
            agentToolUse != null -> Optional.empty()
            agentToolResult != null -> Optional.empty()
            agentThreadMessageReceived != null -> Optional.empty()
            agentThreadMessageSent != null -> Optional.empty()
            agentThreadContextCompacted != null -> Optional.empty()
            sessionError != null -> Optional.empty()
            sessionStatusRescheduled != null -> Optional.empty()
            sessionStatusRunning != null -> Optional.empty()
            sessionStatusIdle != null -> Optional.empty()
            sessionStatusTerminated != null -> Optional.empty()
            sessionThreadCreated != null -> Optional.empty()
            sessionThreadStatusRunning != null -> Optional.empty()
            sessionThreadStatusIdle != null -> Optional.empty()
            sessionThreadStatusTerminated != null -> Optional.empty()
            sessionThreadStatusRescheduled != null -> Optional.empty()
            sessionUpdated != null -> Optional.empty()
            sessionDeleted != null -> Optional.empty()
            sessionUsage != null -> Optional.empty()
            agentMcpElicitation != null -> Optional.empty()
            userMcpElicitationResponse != null -> Optional.empty()
            spanModelRequestStart != null -> Optional.empty()
            spanModelRequestEnd != null -> Optional.empty()
            spanOutcomeEvaluationStart != null ->
                Optional.of(spanOutcomeEvaluationStart.iteration())
            spanOutcomeEvaluationOngoing != null ->
                Optional.of(spanOutcomeEvaluationOngoing.iteration())
            spanOutcomeEvaluationEnd != null -> Optional.of(spanOutcomeEvaluationEnd.iteration())
            eventStart != null -> Optional.empty()
            eventDelta != null -> Optional.empty()
            else -> _json.getProperty<Int>("iteration").asKnown()
        }

    /** A user message event in the session conversation. */
    fun userMessage(): Optional<BetaManagedAgentsBedrockUserMessageEvent> =
        Optional.ofNullable(userMessage)

    /** An interrupt event that pauses agent execution and returns control to the user. */
    fun userInterrupt(): Optional<BetaManagedAgentsBedrockUserInterruptEvent> =
        Optional.ofNullable(userInterrupt)

    /** A tool confirmation event that approves or denies a pending tool execution. */
    fun userToolConfirmation(): Optional<BetaManagedAgentsBedrockUserToolConfirmationEvent> =
        Optional.ofNullable(userToolConfirmation)

    /** Event sent by the client providing the result of a custom tool execution. */
    fun userCustomToolResult(): Optional<BetaManagedAgentsBedrockUserCustomToolResultEvent> =
        Optional.ofNullable(userCustomToolResult)

    /**
     * A stored `user.define_outcome` event. It holds the server-generated `outcome_id` that the
     * `span.outcome_evaluation_*` events reference. Amazon Bedrock does not support outcomes: a
     * request that sends this event fails with a 400 error. When the error has details,
     * `error.details.error_code` is `feature_unsupported_on_platform`.
     */
    fun userDefineOutcome(): Optional<BetaManagedAgentsBedrockUserDefineOutcomeEvent> =
        Optional.ofNullable(userDefineOutcome)

    /**
     * Event sent by the client providing the result of an agent-toolset tool execution. Only valid
     * on `self_hosted` environments, where sandbox-routed tools are executed by the client rather
     * than the server.
     */
    fun userToolResult(): Optional<BetaManagedAgentsUserToolResultEvent> =
        Optional.ofNullable(userToolResult)

    /**
     * A mid-conversation system message event. Carries system-role content that is appended to the
     * session as a `role: "system"` turn.
     */
    fun systemMessage(): Optional<BetaManagedAgentsBedrockSystemMessageEvent> =
        Optional.ofNullable(systemMessage)

    /**
     * Event emitted when the agent calls a custom tool. When `evaluated_permission` is present, act
     * on it as soon as this event arrives, without waiting for `session.status_idle`: on `allow`,
     * run the tool and send `user.custom_tool_result`; on `ask`, send `user.tool_confirmation`; on
     * `deny`, do not run the tool. The session stays `running` while it has other work to do, so an
     * idle event for this call can come much later, or never. When `evaluated_permission` is
     * absent, no decision is shown and the server may have refused the call: run it only once a
     * `session.status_idle` lists its id in `stop_reason.event_ids`, even if that takes a long time
     * or never happens. In either case, the server can close a call before the client answers it,
     * for example at an interrupt: a result for this event's id that the client did not send then
     * appears on the thread that made the call. The call is then over: do not start the tool, stop
     * it if it is running, and send nothing more for this id.
     */
    fun agentCustomToolUse(): Optional<BetaManagedAgentsAgentCustomToolUseEvent> =
        Optional.ofNullable(agentCustomToolUse)

    /** An agent response event in the session conversation. */
    fun agentMessage(): Optional<BetaManagedAgentsAgentMessageEvent> =
        Optional.ofNullable(agentMessage)

    /**
     * Indicates the agent is making forward progress via extended thinking. A progress signal, not
     * a content carrier.
     */
    fun agentThinking(): Optional<BetaManagedAgentsAgentThinkingEvent> =
        Optional.ofNullable(agentThinking)

    /** Event emitted when the agent invokes a tool provided by an MCP server. */
    fun agentMcpToolUse(): Optional<BetaManagedAgentsAgentMcpToolUseEvent> =
        Optional.ofNullable(agentMcpToolUse)

    /** Event representing the result of an MCP tool execution. */
    fun agentMcpToolResult(): Optional<BetaManagedAgentsBedrockAgentMcpToolResultEvent> =
        Optional.ofNullable(agentMcpToolResult)

    /** Event emitted when the agent invokes a built-in agent tool. */
    fun agentToolUse(): Optional<BetaManagedAgentsAgentToolUseEvent> =
        Optional.ofNullable(agentToolUse)

    /**
     * The result of a tool call that the service ran or ended itself, such as a memory tool call,
     * or a built-in tool call that was interrupted or denied. A call that goes to the sandbox
     * normally gets a `user.tool_result` event instead, even when the sandbox does not start or
     * stops answering. Clients cannot send either event.
     */
    fun agentToolResult(): Optional<BetaManagedAgentsBedrockAgentToolResultEvent> =
        Optional.ofNullable(agentToolResult)

    /**
     * Delivery event written to the target thread's input stream when an agent-to-agent message
     * arrives.
     */
    fun agentThreadMessageReceived(): Optional<BetaManagedAgentsAgentThreadMessageReceivedEvent> =
        Optional.ofNullable(agentThreadMessageReceived)

    /**
     * Observability event emitted to the sender's output stream when an agent-to-agent message is
     * sent.
     */
    fun agentThreadMessageSent(): Optional<BetaManagedAgentsAgentThreadMessageSentEvent> =
        Optional.ofNullable(agentThreadMessageSent)

    /** Indicates that context compaction (summarization) occurred during the session. */
    fun agentThreadContextCompacted(): Optional<BetaManagedAgentsAgentThreadContextCompactedEvent> =
        Optional.ofNullable(agentThreadContextCompacted)

    /** An error event indicating a problem occurred during session execution. */
    fun sessionError(): Optional<BetaManagedAgentsBedrockSessionErrorEvent> =
        Optional.ofNullable(sessionError)

    /** Indicates the session is recovering from an error state and is rescheduled for execution. */
    fun sessionStatusRescheduled(): Optional<BetaManagedAgentsSessionStatusRescheduledEvent> =
        Optional.ofNullable(sessionStatusRescheduled)

    /** Indicates the session is actively running and the agent is working. */
    fun sessionStatusRunning(): Optional<BetaManagedAgentsSessionStatusRunningEvent> =
        Optional.ofNullable(sessionStatusRunning)

    /** Indicates the agent has paused and is awaiting user input. */
    fun sessionStatusIdle(): Optional<BetaManagedAgentsSessionStatusIdleEvent> =
        Optional.ofNullable(sessionStatusIdle)

    /** Indicates the session has terminated, either due to an error or completion. */
    fun sessionStatusTerminated(): Optional<BetaManagedAgentsSessionStatusTerminatedEvent> =
        Optional.ofNullable(sessionStatusTerminated)

    /**
     * Emitted when a child thread is created. Written to the parent thread's output stream so
     * clients observing the session see child creation.
     */
    fun sessionThreadCreated(): Optional<BetaManagedAgentsSessionThreadCreatedEvent> =
        Optional.ofNullable(sessionThreadCreated)

    /**
     * A session thread has begun executing. Emitted on the thread's own stream and cross-posted to
     * the primary stream for child threads.
     */
    fun sessionThreadStatusRunning(): Optional<BetaManagedAgentsSessionThreadStatusRunningEvent> =
        Optional.ofNullable(sessionThreadStatusRunning)

    /**
     * A session thread has yielded and is awaiting input. Emitted on the thread's own stream and
     * cross-posted to the primary stream for child threads.
     */
    fun sessionThreadStatusIdle(): Optional<BetaManagedAgentsSessionThreadStatusIdleEvent> =
        Optional.ofNullable(sessionThreadStatusIdle)

    /**
     * A session thread has terminated and will accept no further input. Emitted on the thread's own
     * stream and cross-posted to the primary stream for child threads.
     */
    fun sessionThreadStatusTerminated():
        Optional<BetaManagedAgentsSessionThreadStatusTerminatedEvent> =
        Optional.ofNullable(sessionThreadStatusTerminated)

    /**
     * A session thread hit a transient error and is retrying automatically. Emitted on the thread's
     * own stream and cross-posted to the primary stream for child threads.
     */
    fun sessionThreadStatusRescheduled():
        Optional<BetaManagedAgentsSessionThreadStatusRescheduledEvent> =
        Optional.ofNullable(sessionThreadStatusRescheduled)

    /**
     * Emitted when a session update changed at least one field. The new configuration applies from
     * the next turn.
     */
    fun sessionUpdated(): Optional<BetaManagedAgentsBedrockSessionUpdatedEvent> =
        Optional.ofNullable(sessionUpdated)

    /**
     * Emitted when a session has been deleted. Terminates any active event stream — no further
     * events will be emitted for this session.
     */
    fun sessionDeleted(): Optional<BetaManagedAgentsSessionDeletedEvent> =
        Optional.ofNullable(sessionDeleted)

    /** Periodic snapshot of the session's cumulative usage and tracked list cost. */
    fun sessionUsage(): Optional<BetaManagedAgentsSessionUsageEvent> =
        Optional.ofNullable(sessionUsage)

    /**
     * An MCP server needs a person to act before it can finish a tool call, for example to sign in
     * or give consent at a link. MCP calls this an elicitation. The person is the one who signed in
     * through an identity provider and created the session: the `person_actor` in the session's
     * `created_by`. The service sends this event only on a session that a person created and whose
     * agent names a gateway that takes the person's token. On any other session, for example one
     * whose `created_by` is a `role_actor`, a tool call whose MCP server asks ends with an error
     * result.
     *
     * Show the request to the person, then send a `user.mcp_elicitation_response` event. Until
     * then, or until a `user.interrupt` reaches the thread, the call waits. Such an interrupt ends
     * the tool call with an error result, and the service applies no answer after it. The wait has
     * no default answer and no time limit, but you can answer only while the session accepts
     * events: a terminated or archived session accepts none. If the person needs a new link, send
     * `accept`. A new link comes only if the MCP server asks again.
     *
     * Act on this event when it arrives. Do not wait for `session.status_idle`, which comes only
     * when every thread is idle. The `session.thread_status_idle` event of the waiting thread has
     * `stop_reason.type` `requires_action`, and its `stop_reason.event_ids` holds this event's id.
     */
    fun agentMcpElicitation(): Optional<BetaManagedAgentsBedrockAgentMcpElicitationEvent> =
        Optional.ofNullable(agentMcpElicitation)

    /**
     * An answer to an `agent.mcp_elicitation`, as the service returns it. The event list holds only
     * the answer that the service applied. The response to your send-events request holds this
     * event for every answer, even for an answer that the service did not apply.
     */
    fun userMcpElicitationResponse():
        Optional<BetaManagedAgentsBedrockUserMcpElicitationResponseEvent> =
        Optional.ofNullable(userMcpElicitationResponse)

    /** Emitted when a model request is initiated by the agent. */
    fun spanModelRequestStart(): Optional<BetaManagedAgentsSpanModelRequestStartEvent> =
        Optional.ofNullable(spanModelRequestStart)

    /** Emitted when a model request completes. */
    fun spanModelRequestEnd(): Optional<BetaManagedAgentsSpanModelRequestEndEvent> =
        Optional.ofNullable(spanModelRequestEnd)

    /** Emitted when an outcome evaluation cycle begins. */
    fun spanOutcomeEvaluationStart(): Optional<BetaManagedAgentsSpanOutcomeEvaluationStartEvent> =
        Optional.ofNullable(spanOutcomeEvaluationStart)

    /**
     * Periodic heartbeat emitted while an outcome evaluation cycle is in progress. Distinguishes
     * 'evaluation is actively running' from 'evaluation is stuck' between the corresponding
     * `span.outcome_evaluation_start` and `span.outcome_evaluation_end` events.
     */
    fun spanOutcomeEvaluationOngoing():
        Optional<BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent> =
        Optional.ofNullable(spanOutcomeEvaluationOngoing)

    /**
     * Emitted when an outcome evaluation cycle completes. Carries the verdict and aggregate token
     * usage. A verdict of `needs_revision` means another evaluation cycle follows; `satisfied`,
     * `max_iterations_reached`, `failed`, or `interrupted` are terminal — no further evaluation
     * cycles follow.
     */
    fun spanOutcomeEvaluationEnd(): Optional<BetaManagedAgentsSpanOutcomeEvaluationEndEvent> =
        Optional.ofNullable(spanOutcomeEvaluationEnd)

    /**
     * Opens a preview of a buffered event. Carries the previewed event's type and id only. Followed
     * by zero or more event_delta events with the same event id, normally concluded by the buffered
     * event carrying that id. If the producing model request ends without that event (an error or
     * interrupt mid-stream), its terminal span.model_request_end closes the preview. Only sent on
     * stream connections that opt in via event_deltas; never appears in event history.
     */
    fun eventStart(): Optional<BetaManagedAgentsStartEvent> = Optional.ofNullable(eventStart)

    /**
     * An incremental update to an event that is still being streamed. Deltas are best-effort and
     * may stop early; when the buffered event with id == event_id is produced it carries the
     * complete content. A model request that ends early (an error or interrupt) produces no
     * buffered event — its terminal span.model_request_end closes the preview. Only sent on stream
     * connections that opt in via event_deltas; never appears in event history.
     */
    fun eventDelta(): Optional<BetaManagedAgentsDeltaEvent> = Optional.ofNullable(eventDelta)

    fun isUserMessage(): Boolean = userMessage != null

    fun isUserInterrupt(): Boolean = userInterrupt != null

    fun isUserToolConfirmation(): Boolean = userToolConfirmation != null

    fun isUserCustomToolResult(): Boolean = userCustomToolResult != null

    fun isUserDefineOutcome(): Boolean = userDefineOutcome != null

    fun isUserToolResult(): Boolean = userToolResult != null

    fun isSystemMessage(): Boolean = systemMessage != null

    fun isAgentCustomToolUse(): Boolean = agentCustomToolUse != null

    fun isAgentMessage(): Boolean = agentMessage != null

    fun isAgentThinking(): Boolean = agentThinking != null

    fun isAgentMcpToolUse(): Boolean = agentMcpToolUse != null

    fun isAgentMcpToolResult(): Boolean = agentMcpToolResult != null

    fun isAgentToolUse(): Boolean = agentToolUse != null

    fun isAgentToolResult(): Boolean = agentToolResult != null

    fun isAgentThreadMessageReceived(): Boolean = agentThreadMessageReceived != null

    fun isAgentThreadMessageSent(): Boolean = agentThreadMessageSent != null

    fun isAgentThreadContextCompacted(): Boolean = agentThreadContextCompacted != null

    fun isSessionError(): Boolean = sessionError != null

    fun isSessionStatusRescheduled(): Boolean = sessionStatusRescheduled != null

    fun isSessionStatusRunning(): Boolean = sessionStatusRunning != null

    fun isSessionStatusIdle(): Boolean = sessionStatusIdle != null

    fun isSessionStatusTerminated(): Boolean = sessionStatusTerminated != null

    fun isSessionThreadCreated(): Boolean = sessionThreadCreated != null

    fun isSessionThreadStatusRunning(): Boolean = sessionThreadStatusRunning != null

    fun isSessionThreadStatusIdle(): Boolean = sessionThreadStatusIdle != null

    fun isSessionThreadStatusTerminated(): Boolean = sessionThreadStatusTerminated != null

    fun isSessionThreadStatusRescheduled(): Boolean = sessionThreadStatusRescheduled != null

    fun isSessionUpdated(): Boolean = sessionUpdated != null

    fun isSessionDeleted(): Boolean = sessionDeleted != null

    fun isSessionUsage(): Boolean = sessionUsage != null

    fun isAgentMcpElicitation(): Boolean = agentMcpElicitation != null

    fun isUserMcpElicitationResponse(): Boolean = userMcpElicitationResponse != null

    fun isSpanModelRequestStart(): Boolean = spanModelRequestStart != null

    fun isSpanModelRequestEnd(): Boolean = spanModelRequestEnd != null

    fun isSpanOutcomeEvaluationStart(): Boolean = spanOutcomeEvaluationStart != null

    fun isSpanOutcomeEvaluationOngoing(): Boolean = spanOutcomeEvaluationOngoing != null

    fun isSpanOutcomeEvaluationEnd(): Boolean = spanOutcomeEvaluationEnd != null

    fun isEventStart(): Boolean = eventStart != null

    fun isEventDelta(): Boolean = eventDelta != null

    /** A user message event in the session conversation. */
    fun asUserMessage(): BetaManagedAgentsBedrockUserMessageEvent =
        userMessage.getOrThrow("userMessage")

    /** An interrupt event that pauses agent execution and returns control to the user. */
    fun asUserInterrupt(): BetaManagedAgentsBedrockUserInterruptEvent =
        userInterrupt.getOrThrow("userInterrupt")

    /** A tool confirmation event that approves or denies a pending tool execution. */
    fun asUserToolConfirmation(): BetaManagedAgentsBedrockUserToolConfirmationEvent =
        userToolConfirmation.getOrThrow("userToolConfirmation")

    /** Event sent by the client providing the result of a custom tool execution. */
    fun asUserCustomToolResult(): BetaManagedAgentsBedrockUserCustomToolResultEvent =
        userCustomToolResult.getOrThrow("userCustomToolResult")

    /**
     * A stored `user.define_outcome` event. It holds the server-generated `outcome_id` that the
     * `span.outcome_evaluation_*` events reference. Amazon Bedrock does not support outcomes: a
     * request that sends this event fails with a 400 error. When the error has details,
     * `error.details.error_code` is `feature_unsupported_on_platform`.
     */
    fun asUserDefineOutcome(): BetaManagedAgentsBedrockUserDefineOutcomeEvent =
        userDefineOutcome.getOrThrow("userDefineOutcome")

    /**
     * Event sent by the client providing the result of an agent-toolset tool execution. Only valid
     * on `self_hosted` environments, where sandbox-routed tools are executed by the client rather
     * than the server.
     */
    fun asUserToolResult(): BetaManagedAgentsUserToolResultEvent =
        userToolResult.getOrThrow("userToolResult")

    /**
     * A mid-conversation system message event. Carries system-role content that is appended to the
     * session as a `role: "system"` turn.
     */
    fun asSystemMessage(): BetaManagedAgentsBedrockSystemMessageEvent =
        systemMessage.getOrThrow("systemMessage")

    /**
     * Event emitted when the agent calls a custom tool. When `evaluated_permission` is present, act
     * on it as soon as this event arrives, without waiting for `session.status_idle`: on `allow`,
     * run the tool and send `user.custom_tool_result`; on `ask`, send `user.tool_confirmation`; on
     * `deny`, do not run the tool. The session stays `running` while it has other work to do, so an
     * idle event for this call can come much later, or never. When `evaluated_permission` is
     * absent, no decision is shown and the server may have refused the call: run it only once a
     * `session.status_idle` lists its id in `stop_reason.event_ids`, even if that takes a long time
     * or never happens. In either case, the server can close a call before the client answers it,
     * for example at an interrupt: a result for this event's id that the client did not send then
     * appears on the thread that made the call. The call is then over: do not start the tool, stop
     * it if it is running, and send nothing more for this id.
     */
    fun asAgentCustomToolUse(): BetaManagedAgentsAgentCustomToolUseEvent =
        agentCustomToolUse.getOrThrow("agentCustomToolUse")

    /** An agent response event in the session conversation. */
    fun asAgentMessage(): BetaManagedAgentsAgentMessageEvent =
        agentMessage.getOrThrow("agentMessage")

    /**
     * Indicates the agent is making forward progress via extended thinking. A progress signal, not
     * a content carrier.
     */
    fun asAgentThinking(): BetaManagedAgentsAgentThinkingEvent =
        agentThinking.getOrThrow("agentThinking")

    /** Event emitted when the agent invokes a tool provided by an MCP server. */
    fun asAgentMcpToolUse(): BetaManagedAgentsAgentMcpToolUseEvent =
        agentMcpToolUse.getOrThrow("agentMcpToolUse")

    /** Event representing the result of an MCP tool execution. */
    fun asAgentMcpToolResult(): BetaManagedAgentsBedrockAgentMcpToolResultEvent =
        agentMcpToolResult.getOrThrow("agentMcpToolResult")

    /** Event emitted when the agent invokes a built-in agent tool. */
    fun asAgentToolUse(): BetaManagedAgentsAgentToolUseEvent =
        agentToolUse.getOrThrow("agentToolUse")

    /**
     * The result of a tool call that the service ran or ended itself, such as a memory tool call,
     * or a built-in tool call that was interrupted or denied. A call that goes to the sandbox
     * normally gets a `user.tool_result` event instead, even when the sandbox does not start or
     * stops answering. Clients cannot send either event.
     */
    fun asAgentToolResult(): BetaManagedAgentsBedrockAgentToolResultEvent =
        agentToolResult.getOrThrow("agentToolResult")

    /**
     * Delivery event written to the target thread's input stream when an agent-to-agent message
     * arrives.
     */
    fun asAgentThreadMessageReceived(): BetaManagedAgentsAgentThreadMessageReceivedEvent =
        agentThreadMessageReceived.getOrThrow("agentThreadMessageReceived")

    /**
     * Observability event emitted to the sender's output stream when an agent-to-agent message is
     * sent.
     */
    fun asAgentThreadMessageSent(): BetaManagedAgentsAgentThreadMessageSentEvent =
        agentThreadMessageSent.getOrThrow("agentThreadMessageSent")

    /** Indicates that context compaction (summarization) occurred during the session. */
    fun asAgentThreadContextCompacted(): BetaManagedAgentsAgentThreadContextCompactedEvent =
        agentThreadContextCompacted.getOrThrow("agentThreadContextCompacted")

    /** An error event indicating a problem occurred during session execution. */
    fun asSessionError(): BetaManagedAgentsBedrockSessionErrorEvent =
        sessionError.getOrThrow("sessionError")

    /** Indicates the session is recovering from an error state and is rescheduled for execution. */
    fun asSessionStatusRescheduled(): BetaManagedAgentsSessionStatusRescheduledEvent =
        sessionStatusRescheduled.getOrThrow("sessionStatusRescheduled")

    /** Indicates the session is actively running and the agent is working. */
    fun asSessionStatusRunning(): BetaManagedAgentsSessionStatusRunningEvent =
        sessionStatusRunning.getOrThrow("sessionStatusRunning")

    /** Indicates the agent has paused and is awaiting user input. */
    fun asSessionStatusIdle(): BetaManagedAgentsSessionStatusIdleEvent =
        sessionStatusIdle.getOrThrow("sessionStatusIdle")

    /** Indicates the session has terminated, either due to an error or completion. */
    fun asSessionStatusTerminated(): BetaManagedAgentsSessionStatusTerminatedEvent =
        sessionStatusTerminated.getOrThrow("sessionStatusTerminated")

    /**
     * Emitted when a child thread is created. Written to the parent thread's output stream so
     * clients observing the session see child creation.
     */
    fun asSessionThreadCreated(): BetaManagedAgentsSessionThreadCreatedEvent =
        sessionThreadCreated.getOrThrow("sessionThreadCreated")

    /**
     * A session thread has begun executing. Emitted on the thread's own stream and cross-posted to
     * the primary stream for child threads.
     */
    fun asSessionThreadStatusRunning(): BetaManagedAgentsSessionThreadStatusRunningEvent =
        sessionThreadStatusRunning.getOrThrow("sessionThreadStatusRunning")

    /**
     * A session thread has yielded and is awaiting input. Emitted on the thread's own stream and
     * cross-posted to the primary stream for child threads.
     */
    fun asSessionThreadStatusIdle(): BetaManagedAgentsSessionThreadStatusIdleEvent =
        sessionThreadStatusIdle.getOrThrow("sessionThreadStatusIdle")

    /**
     * A session thread has terminated and will accept no further input. Emitted on the thread's own
     * stream and cross-posted to the primary stream for child threads.
     */
    fun asSessionThreadStatusTerminated(): BetaManagedAgentsSessionThreadStatusTerminatedEvent =
        sessionThreadStatusTerminated.getOrThrow("sessionThreadStatusTerminated")

    /**
     * A session thread hit a transient error and is retrying automatically. Emitted on the thread's
     * own stream and cross-posted to the primary stream for child threads.
     */
    fun asSessionThreadStatusRescheduled(): BetaManagedAgentsSessionThreadStatusRescheduledEvent =
        sessionThreadStatusRescheduled.getOrThrow("sessionThreadStatusRescheduled")

    /**
     * Emitted when a session update changed at least one field. The new configuration applies from
     * the next turn.
     */
    fun asSessionUpdated(): BetaManagedAgentsBedrockSessionUpdatedEvent =
        sessionUpdated.getOrThrow("sessionUpdated")

    /**
     * Emitted when a session has been deleted. Terminates any active event stream — no further
     * events will be emitted for this session.
     */
    fun asSessionDeleted(): BetaManagedAgentsSessionDeletedEvent =
        sessionDeleted.getOrThrow("sessionDeleted")

    /** Periodic snapshot of the session's cumulative usage and tracked list cost. */
    fun asSessionUsage(): BetaManagedAgentsSessionUsageEvent =
        sessionUsage.getOrThrow("sessionUsage")

    /**
     * An MCP server needs a person to act before it can finish a tool call, for example to sign in
     * or give consent at a link. MCP calls this an elicitation. The person is the one who signed in
     * through an identity provider and created the session: the `person_actor` in the session's
     * `created_by`. The service sends this event only on a session that a person created and whose
     * agent names a gateway that takes the person's token. On any other session, for example one
     * whose `created_by` is a `role_actor`, a tool call whose MCP server asks ends with an error
     * result.
     *
     * Show the request to the person, then send a `user.mcp_elicitation_response` event. Until
     * then, or until a `user.interrupt` reaches the thread, the call waits. Such an interrupt ends
     * the tool call with an error result, and the service applies no answer after it. The wait has
     * no default answer and no time limit, but you can answer only while the session accepts
     * events: a terminated or archived session accepts none. If the person needs a new link, send
     * `accept`. A new link comes only if the MCP server asks again.
     *
     * Act on this event when it arrives. Do not wait for `session.status_idle`, which comes only
     * when every thread is idle. The `session.thread_status_idle` event of the waiting thread has
     * `stop_reason.type` `requires_action`, and its `stop_reason.event_ids` holds this event's id.
     */
    fun asAgentMcpElicitation(): BetaManagedAgentsBedrockAgentMcpElicitationEvent =
        agentMcpElicitation.getOrThrow("agentMcpElicitation")

    /**
     * An answer to an `agent.mcp_elicitation`, as the service returns it. The event list holds only
     * the answer that the service applied. The response to your send-events request holds this
     * event for every answer, even for an answer that the service did not apply.
     */
    fun asUserMcpElicitationResponse(): BetaManagedAgentsBedrockUserMcpElicitationResponseEvent =
        userMcpElicitationResponse.getOrThrow("userMcpElicitationResponse")

    /** Emitted when a model request is initiated by the agent. */
    fun asSpanModelRequestStart(): BetaManagedAgentsSpanModelRequestStartEvent =
        spanModelRequestStart.getOrThrow("spanModelRequestStart")

    /** Emitted when a model request completes. */
    fun asSpanModelRequestEnd(): BetaManagedAgentsSpanModelRequestEndEvent =
        spanModelRequestEnd.getOrThrow("spanModelRequestEnd")

    /** Emitted when an outcome evaluation cycle begins. */
    fun asSpanOutcomeEvaluationStart(): BetaManagedAgentsSpanOutcomeEvaluationStartEvent =
        spanOutcomeEvaluationStart.getOrThrow("spanOutcomeEvaluationStart")

    /**
     * Periodic heartbeat emitted while an outcome evaluation cycle is in progress. Distinguishes
     * 'evaluation is actively running' from 'evaluation is stuck' between the corresponding
     * `span.outcome_evaluation_start` and `span.outcome_evaluation_end` events.
     */
    fun asSpanOutcomeEvaluationOngoing(): BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent =
        spanOutcomeEvaluationOngoing.getOrThrow("spanOutcomeEvaluationOngoing")

    /**
     * Emitted when an outcome evaluation cycle completes. Carries the verdict and aggregate token
     * usage. A verdict of `needs_revision` means another evaluation cycle follows; `satisfied`,
     * `max_iterations_reached`, `failed`, or `interrupted` are terminal — no further evaluation
     * cycles follow.
     */
    fun asSpanOutcomeEvaluationEnd(): BetaManagedAgentsSpanOutcomeEvaluationEndEvent =
        spanOutcomeEvaluationEnd.getOrThrow("spanOutcomeEvaluationEnd")

    /**
     * Opens a preview of a buffered event. Carries the previewed event's type and id only. Followed
     * by zero or more event_delta events with the same event id, normally concluded by the buffered
     * event carrying that id. If the producing model request ends without that event (an error or
     * interrupt mid-stream), its terminal span.model_request_end closes the preview. Only sent on
     * stream connections that opt in via event_deltas; never appears in event history.
     */
    fun asEventStart(): BetaManagedAgentsStartEvent = eventStart.getOrThrow("eventStart")

    /**
     * An incremental update to an event that is still being streamed. Deltas are best-effort and
     * may stop early; when the buffered event with id == event_id is produced it carries the
     * complete content. A model request that ends early (an error or interrupt) produces no
     * buffered event — its terminal span.model_request_end closes the preview. Only sent on stream
     * connections that opt in via event_deltas; never appears in event history.
     */
    fun asEventDelta(): BetaManagedAgentsDeltaEvent = eventDelta.getOrThrow("eventDelta")

    fun _json(): Optional<JsonValue> = Optional.ofNullable(_json)

    /**
     * Maps this instance's current variant to a value of type [T] using the given [visitor].
     *
     * Note that this method is _not_ forwards compatible with new variants from the API, unless
     * [visitor] overrides [Visitor.unknown]. To handle variants not known to this version of the
     * SDK gracefully, consider overriding [Visitor.unknown]:
     * ```java
     * import com.anthropic.core.JsonValue;
     * import java.util.Optional;
     *
     * Optional<String> result = betaManagedAgentsStreamBedrockSessionThreadEvents.accept(new BetaManagedAgentsStreamBedrockSessionThreadEvents.Visitor<Optional<String>>() {
     *     @Override
     *     public Optional<String> visitUserMessage(BetaManagedAgentsBedrockUserMessageEvent userMessage) {
     *         return Optional.of(userMessage.toString());
     *     }
     *
     *     // ...
     *
     *     @Override
     *     public Optional<String> unknown(JsonValue json) {
     *         // Or inspect the `json`.
     *         return Optional.empty();
     *     }
     * });
     * ```
     *
     * @throws AnthropicInvalidDataException if [Visitor.unknown] is not overridden in [visitor] and
     *   the current variant is unknown.
     */
    fun <T> accept(visitor: Visitor<T>): T =
        when {
            userMessage != null -> visitor.visitUserMessage(userMessage)
            userInterrupt != null -> visitor.visitUserInterrupt(userInterrupt)
            userToolConfirmation != null -> visitor.visitUserToolConfirmation(userToolConfirmation)
            userCustomToolResult != null -> visitor.visitUserCustomToolResult(userCustomToolResult)
            userDefineOutcome != null -> visitor.visitUserDefineOutcome(userDefineOutcome)
            userToolResult != null -> visitor.visitUserToolResult(userToolResult)
            systemMessage != null -> visitor.visitSystemMessage(systemMessage)
            agentCustomToolUse != null -> visitor.visitAgentCustomToolUse(agentCustomToolUse)
            agentMessage != null -> visitor.visitAgentMessage(agentMessage)
            agentThinking != null -> visitor.visitAgentThinking(agentThinking)
            agentMcpToolUse != null -> visitor.visitAgentMcpToolUse(agentMcpToolUse)
            agentMcpToolResult != null -> visitor.visitAgentMcpToolResult(agentMcpToolResult)
            agentToolUse != null -> visitor.visitAgentToolUse(agentToolUse)
            agentToolResult != null -> visitor.visitAgentToolResult(agentToolResult)
            agentThreadMessageReceived != null ->
                visitor.visitAgentThreadMessageReceived(agentThreadMessageReceived)
            agentThreadMessageSent != null ->
                visitor.visitAgentThreadMessageSent(agentThreadMessageSent)
            agentThreadContextCompacted != null ->
                visitor.visitAgentThreadContextCompacted(agentThreadContextCompacted)
            sessionError != null -> visitor.visitSessionError(sessionError)
            sessionStatusRescheduled != null ->
                visitor.visitSessionStatusRescheduled(sessionStatusRescheduled)
            sessionStatusRunning != null -> visitor.visitSessionStatusRunning(sessionStatusRunning)
            sessionStatusIdle != null -> visitor.visitSessionStatusIdle(sessionStatusIdle)
            sessionStatusTerminated != null ->
                visitor.visitSessionStatusTerminated(sessionStatusTerminated)
            sessionThreadCreated != null -> visitor.visitSessionThreadCreated(sessionThreadCreated)
            sessionThreadStatusRunning != null ->
                visitor.visitSessionThreadStatusRunning(sessionThreadStatusRunning)
            sessionThreadStatusIdle != null ->
                visitor.visitSessionThreadStatusIdle(sessionThreadStatusIdle)
            sessionThreadStatusTerminated != null ->
                visitor.visitSessionThreadStatusTerminated(sessionThreadStatusTerminated)
            sessionThreadStatusRescheduled != null ->
                visitor.visitSessionThreadStatusRescheduled(sessionThreadStatusRescheduled)
            sessionUpdated != null -> visitor.visitSessionUpdated(sessionUpdated)
            sessionDeleted != null -> visitor.visitSessionDeleted(sessionDeleted)
            sessionUsage != null -> visitor.visitSessionUsage(sessionUsage)
            agentMcpElicitation != null -> visitor.visitAgentMcpElicitation(agentMcpElicitation)
            userMcpElicitationResponse != null ->
                visitor.visitUserMcpElicitationResponse(userMcpElicitationResponse)
            spanModelRequestStart != null ->
                visitor.visitSpanModelRequestStart(spanModelRequestStart)
            spanModelRequestEnd != null -> visitor.visitSpanModelRequestEnd(spanModelRequestEnd)
            spanOutcomeEvaluationStart != null ->
                visitor.visitSpanOutcomeEvaluationStart(spanOutcomeEvaluationStart)
            spanOutcomeEvaluationOngoing != null ->
                visitor.visitSpanOutcomeEvaluationOngoing(spanOutcomeEvaluationOngoing)
            spanOutcomeEvaluationEnd != null ->
                visitor.visitSpanOutcomeEvaluationEnd(spanOutcomeEvaluationEnd)
            eventStart != null -> visitor.visitEventStart(eventStart)
            eventDelta != null -> visitor.visitEventDelta(eventDelta)
            else -> visitor.unknown(_json)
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
    fun validate(): BetaManagedAgentsStreamBedrockSessionThreadEvents = apply {
        if (validated) {
            return@apply
        }

        when {
            userMessage != null -> userMessage.validate()
            userInterrupt != null -> userInterrupt.validate()
            userToolConfirmation != null -> userToolConfirmation.validate()
            userCustomToolResult != null -> userCustomToolResult.validate()
            userDefineOutcome != null -> userDefineOutcome.validate()
            userToolResult != null -> userToolResult.validate()
            systemMessage != null -> systemMessage.validate()
            agentCustomToolUse != null -> agentCustomToolUse.validate()
            agentMessage != null -> agentMessage.validate()
            agentThinking != null -> agentThinking.validate()
            agentMcpToolUse != null -> agentMcpToolUse.validate()
            agentMcpToolResult != null -> agentMcpToolResult.validate()
            agentToolUse != null -> agentToolUse.validate()
            agentToolResult != null -> agentToolResult.validate()
            agentThreadMessageReceived != null -> agentThreadMessageReceived.validate()
            agentThreadMessageSent != null -> agentThreadMessageSent.validate()
            agentThreadContextCompacted != null -> agentThreadContextCompacted.validate()
            sessionError != null -> sessionError.validate()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.validate()
            sessionStatusRunning != null -> sessionStatusRunning.validate()
            sessionStatusIdle != null -> sessionStatusIdle.validate()
            sessionStatusTerminated != null -> sessionStatusTerminated.validate()
            sessionThreadCreated != null -> sessionThreadCreated.validate()
            sessionThreadStatusRunning != null -> sessionThreadStatusRunning.validate()
            sessionThreadStatusIdle != null -> sessionThreadStatusIdle.validate()
            sessionThreadStatusTerminated != null -> sessionThreadStatusTerminated.validate()
            sessionThreadStatusRescheduled != null -> sessionThreadStatusRescheduled.validate()
            sessionUpdated != null -> sessionUpdated.validate()
            sessionDeleted != null -> sessionDeleted.validate()
            sessionUsage != null -> sessionUsage.validate()
            agentMcpElicitation != null -> agentMcpElicitation.validate()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.validate()
            spanModelRequestStart != null -> spanModelRequestStart.validate()
            spanModelRequestEnd != null -> spanModelRequestEnd.validate()
            spanOutcomeEvaluationStart != null -> spanOutcomeEvaluationStart.validate()
            spanOutcomeEvaluationOngoing != null -> spanOutcomeEvaluationOngoing.validate()
            spanOutcomeEvaluationEnd != null -> spanOutcomeEvaluationEnd.validate()
            eventStart != null -> eventStart.validate()
            eventDelta != null -> eventDelta.validate()
            else ->
                throw AnthropicInvalidDataException(
                    "Unknown BetaManagedAgentsStreamBedrockSessionThreadEvents: $_json"
                )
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
        when {
            userMessage != null -> userMessage.validity()
            userInterrupt != null -> userInterrupt.validity()
            userToolConfirmation != null -> userToolConfirmation.validity()
            userCustomToolResult != null -> userCustomToolResult.validity()
            userDefineOutcome != null -> userDefineOutcome.validity()
            userToolResult != null -> userToolResult.validity()
            systemMessage != null -> systemMessage.validity()
            agentCustomToolUse != null -> agentCustomToolUse.validity()
            agentMessage != null -> agentMessage.validity()
            agentThinking != null -> agentThinking.validity()
            agentMcpToolUse != null -> agentMcpToolUse.validity()
            agentMcpToolResult != null -> agentMcpToolResult.validity()
            agentToolUse != null -> agentToolUse.validity()
            agentToolResult != null -> agentToolResult.validity()
            agentThreadMessageReceived != null -> agentThreadMessageReceived.validity()
            agentThreadMessageSent != null -> agentThreadMessageSent.validity()
            agentThreadContextCompacted != null -> agentThreadContextCompacted.validity()
            sessionError != null -> sessionError.validity()
            sessionStatusRescheduled != null -> sessionStatusRescheduled.validity()
            sessionStatusRunning != null -> sessionStatusRunning.validity()
            sessionStatusIdle != null -> sessionStatusIdle.validity()
            sessionStatusTerminated != null -> sessionStatusTerminated.validity()
            sessionThreadCreated != null -> sessionThreadCreated.validity()
            sessionThreadStatusRunning != null -> sessionThreadStatusRunning.validity()
            sessionThreadStatusIdle != null -> sessionThreadStatusIdle.validity()
            sessionThreadStatusTerminated != null -> sessionThreadStatusTerminated.validity()
            sessionThreadStatusRescheduled != null -> sessionThreadStatusRescheduled.validity()
            sessionUpdated != null -> sessionUpdated.validity()
            sessionDeleted != null -> sessionDeleted.validity()
            sessionUsage != null -> sessionUsage.validity()
            agentMcpElicitation != null -> agentMcpElicitation.validity()
            userMcpElicitationResponse != null -> userMcpElicitationResponse.validity()
            spanModelRequestStart != null -> spanModelRequestStart.validity()
            spanModelRequestEnd != null -> spanModelRequestEnd.validity()
            spanOutcomeEvaluationStart != null -> spanOutcomeEvaluationStart.validity()
            spanOutcomeEvaluationOngoing != null -> spanOutcomeEvaluationOngoing.validity()
            spanOutcomeEvaluationEnd != null -> spanOutcomeEvaluationEnd.validity()
            eventStart != null -> eventStart.validity()
            eventDelta != null -> eventDelta.validity()
            else -> 0
        }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaManagedAgentsStreamBedrockSessionThreadEvents &&
            userMessage == other.userMessage &&
            userInterrupt == other.userInterrupt &&
            userToolConfirmation == other.userToolConfirmation &&
            userCustomToolResult == other.userCustomToolResult &&
            userDefineOutcome == other.userDefineOutcome &&
            userToolResult == other.userToolResult &&
            systemMessage == other.systemMessage &&
            agentCustomToolUse == other.agentCustomToolUse &&
            agentMessage == other.agentMessage &&
            agentThinking == other.agentThinking &&
            agentMcpToolUse == other.agentMcpToolUse &&
            agentMcpToolResult == other.agentMcpToolResult &&
            agentToolUse == other.agentToolUse &&
            agentToolResult == other.agentToolResult &&
            agentThreadMessageReceived == other.agentThreadMessageReceived &&
            agentThreadMessageSent == other.agentThreadMessageSent &&
            agentThreadContextCompacted == other.agentThreadContextCompacted &&
            sessionError == other.sessionError &&
            sessionStatusRescheduled == other.sessionStatusRescheduled &&
            sessionStatusRunning == other.sessionStatusRunning &&
            sessionStatusIdle == other.sessionStatusIdle &&
            sessionStatusTerminated == other.sessionStatusTerminated &&
            sessionThreadCreated == other.sessionThreadCreated &&
            sessionThreadStatusRunning == other.sessionThreadStatusRunning &&
            sessionThreadStatusIdle == other.sessionThreadStatusIdle &&
            sessionThreadStatusTerminated == other.sessionThreadStatusTerminated &&
            sessionThreadStatusRescheduled == other.sessionThreadStatusRescheduled &&
            sessionUpdated == other.sessionUpdated &&
            sessionDeleted == other.sessionDeleted &&
            sessionUsage == other.sessionUsage &&
            agentMcpElicitation == other.agentMcpElicitation &&
            userMcpElicitationResponse == other.userMcpElicitationResponse &&
            spanModelRequestStart == other.spanModelRequestStart &&
            spanModelRequestEnd == other.spanModelRequestEnd &&
            spanOutcomeEvaluationStart == other.spanOutcomeEvaluationStart &&
            spanOutcomeEvaluationOngoing == other.spanOutcomeEvaluationOngoing &&
            spanOutcomeEvaluationEnd == other.spanOutcomeEvaluationEnd &&
            eventStart == other.eventStart &&
            eventDelta == other.eventDelta
    }

    override fun hashCode(): Int =
        Objects.hash(
            userMessage,
            userInterrupt,
            userToolConfirmation,
            userCustomToolResult,
            userDefineOutcome,
            userToolResult,
            systemMessage,
            agentCustomToolUse,
            agentMessage,
            agentThinking,
            agentMcpToolUse,
            agentMcpToolResult,
            agentToolUse,
            agentToolResult,
            agentThreadMessageReceived,
            agentThreadMessageSent,
            agentThreadContextCompacted,
            sessionError,
            sessionStatusRescheduled,
            sessionStatusRunning,
            sessionStatusIdle,
            sessionStatusTerminated,
            sessionThreadCreated,
            sessionThreadStatusRunning,
            sessionThreadStatusIdle,
            sessionThreadStatusTerminated,
            sessionThreadStatusRescheduled,
            sessionUpdated,
            sessionDeleted,
            sessionUsage,
            agentMcpElicitation,
            userMcpElicitationResponse,
            spanModelRequestStart,
            spanModelRequestEnd,
            spanOutcomeEvaluationStart,
            spanOutcomeEvaluationOngoing,
            spanOutcomeEvaluationEnd,
            eventStart,
            eventDelta,
        )

    override fun toString(): String =
        when {
            userMessage != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userMessage=$userMessage}"
            userInterrupt != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userInterrupt=$userInterrupt}"
            userToolConfirmation != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userToolConfirmation=$userToolConfirmation}"
            userCustomToolResult != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userCustomToolResult=$userCustomToolResult}"
            userDefineOutcome != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userDefineOutcome=$userDefineOutcome}"
            userToolResult != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userToolResult=$userToolResult}"
            systemMessage != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{systemMessage=$systemMessage}"
            agentCustomToolUse != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentCustomToolUse=$agentCustomToolUse}"
            agentMessage != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentMessage=$agentMessage}"
            agentThinking != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentThinking=$agentThinking}"
            agentMcpToolUse != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentMcpToolUse=$agentMcpToolUse}"
            agentMcpToolResult != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentMcpToolResult=$agentMcpToolResult}"
            agentToolUse != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentToolUse=$agentToolUse}"
            agentToolResult != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentToolResult=$agentToolResult}"
            agentThreadMessageReceived != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentThreadMessageReceived=$agentThreadMessageReceived}"
            agentThreadMessageSent != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentThreadMessageSent=$agentThreadMessageSent}"
            agentThreadContextCompacted != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentThreadContextCompacted=$agentThreadContextCompacted}"
            sessionError != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionError=$sessionError}"
            sessionStatusRescheduled != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionStatusRescheduled=$sessionStatusRescheduled}"
            sessionStatusRunning != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionStatusRunning=$sessionStatusRunning}"
            sessionStatusIdle != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionStatusIdle=$sessionStatusIdle}"
            sessionStatusTerminated != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionStatusTerminated=$sessionStatusTerminated}"
            sessionThreadCreated != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionThreadCreated=$sessionThreadCreated}"
            sessionThreadStatusRunning != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionThreadStatusRunning=$sessionThreadStatusRunning}"
            sessionThreadStatusIdle != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionThreadStatusIdle=$sessionThreadStatusIdle}"
            sessionThreadStatusTerminated != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionThreadStatusTerminated=$sessionThreadStatusTerminated}"
            sessionThreadStatusRescheduled != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionThreadStatusRescheduled=$sessionThreadStatusRescheduled}"
            sessionUpdated != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionUpdated=$sessionUpdated}"
            sessionDeleted != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionDeleted=$sessionDeleted}"
            sessionUsage != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{sessionUsage=$sessionUsage}"
            agentMcpElicitation != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{agentMcpElicitation=$agentMcpElicitation}"
            userMcpElicitationResponse != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{userMcpElicitationResponse=$userMcpElicitationResponse}"
            spanModelRequestStart != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{spanModelRequestStart=$spanModelRequestStart}"
            spanModelRequestEnd != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{spanModelRequestEnd=$spanModelRequestEnd}"
            spanOutcomeEvaluationStart != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{spanOutcomeEvaluationStart=$spanOutcomeEvaluationStart}"
            spanOutcomeEvaluationOngoing != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{spanOutcomeEvaluationOngoing=$spanOutcomeEvaluationOngoing}"
            spanOutcomeEvaluationEnd != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{spanOutcomeEvaluationEnd=$spanOutcomeEvaluationEnd}"
            eventStart != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{eventStart=$eventStart}"
            eventDelta != null ->
                "BetaManagedAgentsStreamBedrockSessionThreadEvents{eventDelta=$eventDelta}"
            _json != null -> "BetaManagedAgentsStreamBedrockSessionThreadEvents{_unknown=$_json}"
            else ->
                throw IllegalStateException(
                    "Invalid BetaManagedAgentsStreamBedrockSessionThreadEvents"
                )
        }

    companion object {

        /** A user message event in the session conversation. */
        @JvmStatic
        fun ofUserMessage(userMessage: BetaManagedAgentsBedrockUserMessageEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(userMessage = userMessage)

        /** An interrupt event that pauses agent execution and returns control to the user. */
        @JvmStatic
        fun ofUserInterrupt(userInterrupt: BetaManagedAgentsBedrockUserInterruptEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(userInterrupt = userInterrupt)

        /** A tool confirmation event that approves or denies a pending tool execution. */
        @JvmStatic
        fun ofUserToolConfirmation(
            userToolConfirmation: BetaManagedAgentsBedrockUserToolConfirmationEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                userToolConfirmation = userToolConfirmation
            )

        /** Event sent by the client providing the result of a custom tool execution. */
        @JvmStatic
        fun ofUserCustomToolResult(
            userCustomToolResult: BetaManagedAgentsBedrockUserCustomToolResultEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                userCustomToolResult = userCustomToolResult
            )

        /**
         * A stored `user.define_outcome` event. It holds the server-generated `outcome_id` that the
         * `span.outcome_evaluation_*` events reference. Amazon Bedrock does not support outcomes: a
         * request that sends this event fails with a 400 error. When the error has details,
         * `error.details.error_code` is `feature_unsupported_on_platform`.
         */
        @JvmStatic
        fun ofUserDefineOutcome(userDefineOutcome: BetaManagedAgentsBedrockUserDefineOutcomeEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(userDefineOutcome = userDefineOutcome)

        /**
         * Event sent by the client providing the result of an agent-toolset tool execution. Only
         * valid on `self_hosted` environments, where sandbox-routed tools are executed by the
         * client rather than the server.
         */
        @JvmStatic
        fun ofUserToolResult(userToolResult: BetaManagedAgentsUserToolResultEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(userToolResult = userToolResult)

        /**
         * A mid-conversation system message event. Carries system-role content that is appended to
         * the session as a `role: "system"` turn.
         */
        @JvmStatic
        fun ofSystemMessage(systemMessage: BetaManagedAgentsBedrockSystemMessageEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(systemMessage = systemMessage)

        /**
         * Event emitted when the agent calls a custom tool. When `evaluated_permission` is present,
         * act on it as soon as this event arrives, without waiting for `session.status_idle`: on
         * `allow`, run the tool and send `user.custom_tool_result`; on `ask`, send
         * `user.tool_confirmation`; on `deny`, do not run the tool. The session stays `running`
         * while it has other work to do, so an idle event for this call can come much later, or
         * never. When `evaluated_permission` is absent, no decision is shown and the server may
         * have refused the call: run it only once a `session.status_idle` lists its id in
         * `stop_reason.event_ids`, even if that takes a long time or never happens. In either case,
         * the server can close a call before the client answers it, for example at an interrupt: a
         * result for this event's id that the client did not send then appears on the thread that
         * made the call. The call is then over: do not start the tool, stop it if it is running,
         * and send nothing more for this id.
         */
        @JvmStatic
        fun ofAgentCustomToolUse(agentCustomToolUse: BetaManagedAgentsAgentCustomToolUseEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentCustomToolUse = agentCustomToolUse
            )

        /** An agent response event in the session conversation. */
        @JvmStatic
        fun ofAgentMessage(agentMessage: BetaManagedAgentsAgentMessageEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(agentMessage = agentMessage)

        /**
         * Indicates the agent is making forward progress via extended thinking. A progress signal,
         * not a content carrier.
         */
        @JvmStatic
        fun ofAgentThinking(agentThinking: BetaManagedAgentsAgentThinkingEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(agentThinking = agentThinking)

        /** Event emitted when the agent invokes a tool provided by an MCP server. */
        @JvmStatic
        fun ofAgentMcpToolUse(agentMcpToolUse: BetaManagedAgentsAgentMcpToolUseEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(agentMcpToolUse = agentMcpToolUse)

        /** Event representing the result of an MCP tool execution. */
        @JvmStatic
        fun ofAgentMcpToolResult(
            agentMcpToolResult: BetaManagedAgentsBedrockAgentMcpToolResultEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentMcpToolResult = agentMcpToolResult
            )

        /** Event emitted when the agent invokes a built-in agent tool. */
        @JvmStatic
        fun ofAgentToolUse(agentToolUse: BetaManagedAgentsAgentToolUseEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(agentToolUse = agentToolUse)

        /**
         * The result of a tool call that the service ran or ended itself, such as a memory tool
         * call, or a built-in tool call that was interrupted or denied. A call that goes to the
         * sandbox normally gets a `user.tool_result` event instead, even when the sandbox does not
         * start or stops answering. Clients cannot send either event.
         */
        @JvmStatic
        fun ofAgentToolResult(agentToolResult: BetaManagedAgentsBedrockAgentToolResultEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(agentToolResult = agentToolResult)

        /**
         * Delivery event written to the target thread's input stream when an agent-to-agent message
         * arrives.
         */
        @JvmStatic
        fun ofAgentThreadMessageReceived(
            agentThreadMessageReceived: BetaManagedAgentsAgentThreadMessageReceivedEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentThreadMessageReceived = agentThreadMessageReceived
            )

        /**
         * Observability event emitted to the sender's output stream when an agent-to-agent message
         * is sent.
         */
        @JvmStatic
        fun ofAgentThreadMessageSent(
            agentThreadMessageSent: BetaManagedAgentsAgentThreadMessageSentEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentThreadMessageSent = agentThreadMessageSent
            )

        /** Indicates that context compaction (summarization) occurred during the session. */
        @JvmStatic
        fun ofAgentThreadContextCompacted(
            agentThreadContextCompacted: BetaManagedAgentsAgentThreadContextCompactedEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentThreadContextCompacted = agentThreadContextCompacted
            )

        /** An error event indicating a problem occurred during session execution. */
        @JvmStatic
        fun ofSessionError(sessionError: BetaManagedAgentsBedrockSessionErrorEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(sessionError = sessionError)

        /**
         * Indicates the session is recovering from an error state and is rescheduled for execution.
         */
        @JvmStatic
        fun ofSessionStatusRescheduled(
            sessionStatusRescheduled: BetaManagedAgentsSessionStatusRescheduledEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionStatusRescheduled = sessionStatusRescheduled
            )

        /** Indicates the session is actively running and the agent is working. */
        @JvmStatic
        fun ofSessionStatusRunning(
            sessionStatusRunning: BetaManagedAgentsSessionStatusRunningEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionStatusRunning = sessionStatusRunning
            )

        /** Indicates the agent has paused and is awaiting user input. */
        @JvmStatic
        fun ofSessionStatusIdle(sessionStatusIdle: BetaManagedAgentsSessionStatusIdleEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(sessionStatusIdle = sessionStatusIdle)

        /** Indicates the session has terminated, either due to an error or completion. */
        @JvmStatic
        fun ofSessionStatusTerminated(
            sessionStatusTerminated: BetaManagedAgentsSessionStatusTerminatedEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionStatusTerminated = sessionStatusTerminated
            )

        /**
         * Emitted when a child thread is created. Written to the parent thread's output stream so
         * clients observing the session see child creation.
         */
        @JvmStatic
        fun ofSessionThreadCreated(
            sessionThreadCreated: BetaManagedAgentsSessionThreadCreatedEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionThreadCreated = sessionThreadCreated
            )

        /**
         * A session thread has begun executing. Emitted on the thread's own stream and cross-posted
         * to the primary stream for child threads.
         */
        @JvmStatic
        fun ofSessionThreadStatusRunning(
            sessionThreadStatusRunning: BetaManagedAgentsSessionThreadStatusRunningEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionThreadStatusRunning = sessionThreadStatusRunning
            )

        /**
         * A session thread has yielded and is awaiting input. Emitted on the thread's own stream
         * and cross-posted to the primary stream for child threads.
         */
        @JvmStatic
        fun ofSessionThreadStatusIdle(
            sessionThreadStatusIdle: BetaManagedAgentsSessionThreadStatusIdleEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionThreadStatusIdle = sessionThreadStatusIdle
            )

        /**
         * A session thread has terminated and will accept no further input. Emitted on the thread's
         * own stream and cross-posted to the primary stream for child threads.
         */
        @JvmStatic
        fun ofSessionThreadStatusTerminated(
            sessionThreadStatusTerminated: BetaManagedAgentsSessionThreadStatusTerminatedEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionThreadStatusTerminated = sessionThreadStatusTerminated
            )

        /**
         * A session thread hit a transient error and is retrying automatically. Emitted on the
         * thread's own stream and cross-posted to the primary stream for child threads.
         */
        @JvmStatic
        fun ofSessionThreadStatusRescheduled(
            sessionThreadStatusRescheduled: BetaManagedAgentsSessionThreadStatusRescheduledEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                sessionThreadStatusRescheduled = sessionThreadStatusRescheduled
            )

        /**
         * Emitted when a session update changed at least one field. The new configuration applies
         * from the next turn.
         */
        @JvmStatic
        fun ofSessionUpdated(sessionUpdated: BetaManagedAgentsBedrockSessionUpdatedEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(sessionUpdated = sessionUpdated)

        /**
         * Emitted when a session has been deleted. Terminates any active event stream — no further
         * events will be emitted for this session.
         */
        @JvmStatic
        fun ofSessionDeleted(sessionDeleted: BetaManagedAgentsSessionDeletedEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(sessionDeleted = sessionDeleted)

        /** Periodic snapshot of the session's cumulative usage and tracked list cost. */
        @JvmStatic
        fun ofSessionUsage(sessionUsage: BetaManagedAgentsSessionUsageEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(sessionUsage = sessionUsage)

        /**
         * An MCP server needs a person to act before it can finish a tool call, for example to sign
         * in or give consent at a link. MCP calls this an elicitation. The person is the one who
         * signed in through an identity provider and created the session: the `person_actor` in the
         * session's `created_by`. The service sends this event only on a session that a person
         * created and whose agent names a gateway that takes the person's token. On any other
         * session, for example one whose `created_by` is a `role_actor`, a tool call whose MCP
         * server asks ends with an error result.
         *
         * Show the request to the person, then send a `user.mcp_elicitation_response` event. Until
         * then, or until a `user.interrupt` reaches the thread, the call waits. Such an interrupt
         * ends the tool call with an error result, and the service applies no answer after it. The
         * wait has no default answer and no time limit, but you can answer only while the session
         * accepts events: a terminated or archived session accepts none. If the person needs a new
         * link, send `accept`. A new link comes only if the MCP server asks again.
         *
         * Act on this event when it arrives. Do not wait for `session.status_idle`, which comes
         * only when every thread is idle. The `session.thread_status_idle` event of the waiting
         * thread has `stop_reason.type` `requires_action`, and its `stop_reason.event_ids` holds
         * this event's id.
         */
        @JvmStatic
        fun ofAgentMcpElicitation(
            agentMcpElicitation: BetaManagedAgentsBedrockAgentMcpElicitationEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                agentMcpElicitation = agentMcpElicitation
            )

        /**
         * An answer to an `agent.mcp_elicitation`, as the service returns it. The event list holds
         * only the answer that the service applied. The response to your send-events request holds
         * this event for every answer, even for an answer that the service did not apply.
         */
        @JvmStatic
        fun ofUserMcpElicitationResponse(
            userMcpElicitationResponse: BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                userMcpElicitationResponse = userMcpElicitationResponse
            )

        /** Emitted when a model request is initiated by the agent. */
        @JvmStatic
        fun ofSpanModelRequestStart(
            spanModelRequestStart: BetaManagedAgentsSpanModelRequestStartEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                spanModelRequestStart = spanModelRequestStart
            )

        /** Emitted when a model request completes. */
        @JvmStatic
        fun ofSpanModelRequestEnd(spanModelRequestEnd: BetaManagedAgentsSpanModelRequestEndEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                spanModelRequestEnd = spanModelRequestEnd
            )

        /** Emitted when an outcome evaluation cycle begins. */
        @JvmStatic
        fun ofSpanOutcomeEvaluationStart(
            spanOutcomeEvaluationStart: BetaManagedAgentsSpanOutcomeEvaluationStartEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                spanOutcomeEvaluationStart = spanOutcomeEvaluationStart
            )

        /**
         * Periodic heartbeat emitted while an outcome evaluation cycle is in progress.
         * Distinguishes 'evaluation is actively running' from 'evaluation is stuck' between the
         * corresponding `span.outcome_evaluation_start` and `span.outcome_evaluation_end` events.
         */
        @JvmStatic
        fun ofSpanOutcomeEvaluationOngoing(
            spanOutcomeEvaluationOngoing: BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                spanOutcomeEvaluationOngoing = spanOutcomeEvaluationOngoing
            )

        /**
         * Emitted when an outcome evaluation cycle completes. Carries the verdict and aggregate
         * token usage. A verdict of `needs_revision` means another evaluation cycle follows;
         * `satisfied`, `max_iterations_reached`, `failed`, or `interrupted` are terminal — no
         * further evaluation cycles follow.
         */
        @JvmStatic
        fun ofSpanOutcomeEvaluationEnd(
            spanOutcomeEvaluationEnd: BetaManagedAgentsSpanOutcomeEvaluationEndEvent
        ) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                spanOutcomeEvaluationEnd = spanOutcomeEvaluationEnd
            )

        /**
         * Opens a preview of a buffered event. Carries the previewed event's type and id only.
         * Followed by zero or more event_delta events with the same event id, normally concluded by
         * the buffered event carrying that id. If the producing model request ends without that
         * event (an error or interrupt mid-stream), its terminal span.model_request_end closes the
         * preview. Only sent on stream connections that opt in via event_deltas; never appears in
         * event history.
         */
        @JvmStatic
        fun ofEventStart(eventStart: BetaManagedAgentsStartEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(eventStart = eventStart)

        /**
         * Returns an immutable instance of [BetaManagedAgentsStreamBedrockSessionThreadEvents]
         * whose [ofEventStart] variant is built from the given required [event].
         */
        @JvmStatic
        fun ofEventStart(event: BetaManagedAgentsStartEventPreview) =
            ofEventStart(BetaManagedAgentsStartEvent.of(event))

        /**
         * Alias for calling [ofEventStart] with
         * `BetaManagedAgentsStartEventPreview.ofAgentMessage(agentMessage)`.
         */
        @JvmStatic
        fun ofEventStart(agentMessage: BetaManagedAgentsAgentMessagePreview) =
            ofEventStart(BetaManagedAgentsStartEventPreview.ofAgentMessage(agentMessage))

        /**
         * Alias for calling [ofEventStart] with
         * `BetaManagedAgentsStartEventPreview.ofAgentThinking(agentThinking)`.
         */
        @JvmStatic
        fun ofEventStart(agentThinking: BetaManagedAgentsAgentThinkingPreview) =
            ofEventStart(BetaManagedAgentsStartEventPreview.ofAgentThinking(agentThinking))

        /**
         * An incremental update to an event that is still being streamed. Deltas are best-effort
         * and may stop early; when the buffered event with id == event_id is produced it carries
         * the complete content. A model request that ends early (an error or interrupt) produces no
         * buffered event — its terminal span.model_request_end closes the preview. Only sent on
         * stream connections that opt in via event_deltas; never appears in event history.
         */
        @JvmStatic
        fun ofEventDelta(eventDelta: BetaManagedAgentsDeltaEvent) =
            BetaManagedAgentsStreamBedrockSessionThreadEvents(eventDelta = eventDelta)
    }

    /**
     * An interface that defines how to map each variant of
     * [BetaManagedAgentsStreamBedrockSessionThreadEvents] to a value of type [T].
     */
    interface Visitor<out T> {

        /** A user message event in the session conversation. */
        fun visitUserMessage(userMessage: BetaManagedAgentsBedrockUserMessageEvent): T

        /** An interrupt event that pauses agent execution and returns control to the user. */
        fun visitUserInterrupt(userInterrupt: BetaManagedAgentsBedrockUserInterruptEvent): T

        /** A tool confirmation event that approves or denies a pending tool execution. */
        fun visitUserToolConfirmation(
            userToolConfirmation: BetaManagedAgentsBedrockUserToolConfirmationEvent
        ): T

        /** Event sent by the client providing the result of a custom tool execution. */
        fun visitUserCustomToolResult(
            userCustomToolResult: BetaManagedAgentsBedrockUserCustomToolResultEvent
        ): T

        /**
         * A stored `user.define_outcome` event. It holds the server-generated `outcome_id` that the
         * `span.outcome_evaluation_*` events reference. Amazon Bedrock does not support outcomes: a
         * request that sends this event fails with a 400 error. When the error has details,
         * `error.details.error_code` is `feature_unsupported_on_platform`.
         */
        fun visitUserDefineOutcome(
            userDefineOutcome: BetaManagedAgentsBedrockUserDefineOutcomeEvent
        ): T

        /**
         * Event sent by the client providing the result of an agent-toolset tool execution. Only
         * valid on `self_hosted` environments, where sandbox-routed tools are executed by the
         * client rather than the server.
         */
        fun visitUserToolResult(userToolResult: BetaManagedAgentsUserToolResultEvent): T

        /**
         * A mid-conversation system message event. Carries system-role content that is appended to
         * the session as a `role: "system"` turn.
         */
        fun visitSystemMessage(systemMessage: BetaManagedAgentsBedrockSystemMessageEvent): T

        /**
         * Event emitted when the agent calls a custom tool. When `evaluated_permission` is present,
         * act on it as soon as this event arrives, without waiting for `session.status_idle`: on
         * `allow`, run the tool and send `user.custom_tool_result`; on `ask`, send
         * `user.tool_confirmation`; on `deny`, do not run the tool. The session stays `running`
         * while it has other work to do, so an idle event for this call can come much later, or
         * never. When `evaluated_permission` is absent, no decision is shown and the server may
         * have refused the call: run it only once a `session.status_idle` lists its id in
         * `stop_reason.event_ids`, even if that takes a long time or never happens. In either case,
         * the server can close a call before the client answers it, for example at an interrupt: a
         * result for this event's id that the client did not send then appears on the thread that
         * made the call. The call is then over: do not start the tool, stop it if it is running,
         * and send nothing more for this id.
         */
        fun visitAgentCustomToolUse(agentCustomToolUse: BetaManagedAgentsAgentCustomToolUseEvent): T

        /** An agent response event in the session conversation. */
        fun visitAgentMessage(agentMessage: BetaManagedAgentsAgentMessageEvent): T

        /**
         * Indicates the agent is making forward progress via extended thinking. A progress signal,
         * not a content carrier.
         */
        fun visitAgentThinking(agentThinking: BetaManagedAgentsAgentThinkingEvent): T

        /** Event emitted when the agent invokes a tool provided by an MCP server. */
        fun visitAgentMcpToolUse(agentMcpToolUse: BetaManagedAgentsAgentMcpToolUseEvent): T

        /** Event representing the result of an MCP tool execution. */
        fun visitAgentMcpToolResult(
            agentMcpToolResult: BetaManagedAgentsBedrockAgentMcpToolResultEvent
        ): T

        /** Event emitted when the agent invokes a built-in agent tool. */
        fun visitAgentToolUse(agentToolUse: BetaManagedAgentsAgentToolUseEvent): T

        /**
         * The result of a tool call that the service ran or ended itself, such as a memory tool
         * call, or a built-in tool call that was interrupted or denied. A call that goes to the
         * sandbox normally gets a `user.tool_result` event instead, even when the sandbox does not
         * start or stops answering. Clients cannot send either event.
         */
        fun visitAgentToolResult(agentToolResult: BetaManagedAgentsBedrockAgentToolResultEvent): T

        /**
         * Delivery event written to the target thread's input stream when an agent-to-agent message
         * arrives.
         */
        fun visitAgentThreadMessageReceived(
            agentThreadMessageReceived: BetaManagedAgentsAgentThreadMessageReceivedEvent
        ): T

        /**
         * Observability event emitted to the sender's output stream when an agent-to-agent message
         * is sent.
         */
        fun visitAgentThreadMessageSent(
            agentThreadMessageSent: BetaManagedAgentsAgentThreadMessageSentEvent
        ): T

        /** Indicates that context compaction (summarization) occurred during the session. */
        fun visitAgentThreadContextCompacted(
            agentThreadContextCompacted: BetaManagedAgentsAgentThreadContextCompactedEvent
        ): T

        /** An error event indicating a problem occurred during session execution. */
        fun visitSessionError(sessionError: BetaManagedAgentsBedrockSessionErrorEvent): T

        /**
         * Indicates the session is recovering from an error state and is rescheduled for execution.
         */
        fun visitSessionStatusRescheduled(
            sessionStatusRescheduled: BetaManagedAgentsSessionStatusRescheduledEvent
        ): T

        /** Indicates the session is actively running and the agent is working. */
        fun visitSessionStatusRunning(
            sessionStatusRunning: BetaManagedAgentsSessionStatusRunningEvent
        ): T

        /** Indicates the agent has paused and is awaiting user input. */
        fun visitSessionStatusIdle(sessionStatusIdle: BetaManagedAgentsSessionStatusIdleEvent): T

        /** Indicates the session has terminated, either due to an error or completion. */
        fun visitSessionStatusTerminated(
            sessionStatusTerminated: BetaManagedAgentsSessionStatusTerminatedEvent
        ): T

        /**
         * Emitted when a child thread is created. Written to the parent thread's output stream so
         * clients observing the session see child creation.
         */
        fun visitSessionThreadCreated(
            sessionThreadCreated: BetaManagedAgentsSessionThreadCreatedEvent
        ): T

        /**
         * A session thread has begun executing. Emitted on the thread's own stream and cross-posted
         * to the primary stream for child threads.
         */
        fun visitSessionThreadStatusRunning(
            sessionThreadStatusRunning: BetaManagedAgentsSessionThreadStatusRunningEvent
        ): T

        /**
         * A session thread has yielded and is awaiting input. Emitted on the thread's own stream
         * and cross-posted to the primary stream for child threads.
         */
        fun visitSessionThreadStatusIdle(
            sessionThreadStatusIdle: BetaManagedAgentsSessionThreadStatusIdleEvent
        ): T

        /**
         * A session thread has terminated and will accept no further input. Emitted on the thread's
         * own stream and cross-posted to the primary stream for child threads.
         */
        fun visitSessionThreadStatusTerminated(
            sessionThreadStatusTerminated: BetaManagedAgentsSessionThreadStatusTerminatedEvent
        ): T

        /**
         * A session thread hit a transient error and is retrying automatically. Emitted on the
         * thread's own stream and cross-posted to the primary stream for child threads.
         */
        fun visitSessionThreadStatusRescheduled(
            sessionThreadStatusRescheduled: BetaManagedAgentsSessionThreadStatusRescheduledEvent
        ): T

        /**
         * Emitted when a session update changed at least one field. The new configuration applies
         * from the next turn.
         */
        fun visitSessionUpdated(sessionUpdated: BetaManagedAgentsBedrockSessionUpdatedEvent): T

        /**
         * Emitted when a session has been deleted. Terminates any active event stream — no further
         * events will be emitted for this session.
         */
        fun visitSessionDeleted(sessionDeleted: BetaManagedAgentsSessionDeletedEvent): T

        /** Periodic snapshot of the session's cumulative usage and tracked list cost. */
        fun visitSessionUsage(sessionUsage: BetaManagedAgentsSessionUsageEvent): T

        /**
         * An MCP server needs a person to act before it can finish a tool call, for example to sign
         * in or give consent at a link. MCP calls this an elicitation. The person is the one who
         * signed in through an identity provider and created the session: the `person_actor` in the
         * session's `created_by`. The service sends this event only on a session that a person
         * created and whose agent names a gateway that takes the person's token. On any other
         * session, for example one whose `created_by` is a `role_actor`, a tool call whose MCP
         * server asks ends with an error result.
         *
         * Show the request to the person, then send a `user.mcp_elicitation_response` event. Until
         * then, or until a `user.interrupt` reaches the thread, the call waits. Such an interrupt
         * ends the tool call with an error result, and the service applies no answer after it. The
         * wait has no default answer and no time limit, but you can answer only while the session
         * accepts events: a terminated or archived session accepts none. If the person needs a new
         * link, send `accept`. A new link comes only if the MCP server asks again.
         *
         * Act on this event when it arrives. Do not wait for `session.status_idle`, which comes
         * only when every thread is idle. The `session.thread_status_idle` event of the waiting
         * thread has `stop_reason.type` `requires_action`, and its `stop_reason.event_ids` holds
         * this event's id.
         */
        fun visitAgentMcpElicitation(
            agentMcpElicitation: BetaManagedAgentsBedrockAgentMcpElicitationEvent
        ): T

        /**
         * An answer to an `agent.mcp_elicitation`, as the service returns it. The event list holds
         * only the answer that the service applied. The response to your send-events request holds
         * this event for every answer, even for an answer that the service did not apply.
         */
        fun visitUserMcpElicitationResponse(
            userMcpElicitationResponse: BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
        ): T

        /** Emitted when a model request is initiated by the agent. */
        fun visitSpanModelRequestStart(
            spanModelRequestStart: BetaManagedAgentsSpanModelRequestStartEvent
        ): T

        /** Emitted when a model request completes. */
        fun visitSpanModelRequestEnd(
            spanModelRequestEnd: BetaManagedAgentsSpanModelRequestEndEvent
        ): T

        /** Emitted when an outcome evaluation cycle begins. */
        fun visitSpanOutcomeEvaluationStart(
            spanOutcomeEvaluationStart: BetaManagedAgentsSpanOutcomeEvaluationStartEvent
        ): T

        /**
         * Periodic heartbeat emitted while an outcome evaluation cycle is in progress.
         * Distinguishes 'evaluation is actively running' from 'evaluation is stuck' between the
         * corresponding `span.outcome_evaluation_start` and `span.outcome_evaluation_end` events.
         */
        fun visitSpanOutcomeEvaluationOngoing(
            spanOutcomeEvaluationOngoing: BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent
        ): T

        /**
         * Emitted when an outcome evaluation cycle completes. Carries the verdict and aggregate
         * token usage. A verdict of `needs_revision` means another evaluation cycle follows;
         * `satisfied`, `max_iterations_reached`, `failed`, or `interrupted` are terminal — no
         * further evaluation cycles follow.
         */
        fun visitSpanOutcomeEvaluationEnd(
            spanOutcomeEvaluationEnd: BetaManagedAgentsSpanOutcomeEvaluationEndEvent
        ): T

        /**
         * Opens a preview of a buffered event. Carries the previewed event's type and id only.
         * Followed by zero or more event_delta events with the same event id, normally concluded by
         * the buffered event carrying that id. If the producing model request ends without that
         * event (an error or interrupt mid-stream), its terminal span.model_request_end closes the
         * preview. Only sent on stream connections that opt in via event_deltas; never appears in
         * event history.
         */
        fun visitEventStart(eventStart: BetaManagedAgentsStartEvent): T

        /**
         * An incremental update to an event that is still being streamed. Deltas are best-effort
         * and may stop early; when the buffered event with id == event_id is produced it carries
         * the complete content. A model request that ends early (an error or interrupt) produces no
         * buffered event — its terminal span.model_request_end closes the preview. Only sent on
         * stream connections that opt in via event_deltas; never appears in event history.
         */
        fun visitEventDelta(eventDelta: BetaManagedAgentsDeltaEvent): T

        /**
         * Maps an unknown variant of [BetaManagedAgentsStreamBedrockSessionThreadEvents] to a value
         * of type [T].
         *
         * An instance of [BetaManagedAgentsStreamBedrockSessionThreadEvents] can contain an unknown
         * variant if it was deserialized from data that doesn't match any known variant. For
         * example, if the SDK is on an older version than the API, then the API may respond with
         * new variants that the SDK is unaware of.
         *
         * @throws AnthropicInvalidDataException in the default implementation.
         */
        fun unknown(json: JsonValue?): T {
            throw AnthropicInvalidDataException(
                "Unknown BetaManagedAgentsStreamBedrockSessionThreadEvents: $json"
            )
        }
    }

    internal class Deserializer :
        BaseDeserializer<BetaManagedAgentsStreamBedrockSessionThreadEvents>(
            BetaManagedAgentsStreamBedrockSessionThreadEvents::class
        ) {

        override fun ObjectCodec.deserialize(
            node: JsonNode
        ): BetaManagedAgentsStreamBedrockSessionThreadEvents {
            val json = JsonValue.fromJsonNode(node)
            val type = json.asObject().getOrNull()?.get("type")?.asString()?.getOrNull()

            when (type) {
                "user.message" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserMessageEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userMessage = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.interrupt" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserInterruptEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userInterrupt = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.tool_confirmation" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserToolConfirmationEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userToolConfirmation = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.custom_tool_result" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserCustomToolResultEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userCustomToolResult = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.define_outcome" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockUserDefineOutcomeEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userDefineOutcome = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.tool_result" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsUserToolResultEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userToolResult = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "system.message" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockSystemMessageEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                systemMessage = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.custom_tool_use" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentCustomToolUseEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentCustomToolUse = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.message" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentMessageEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentMessage = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.thinking" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentThinkingEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentThinking = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.mcp_tool_use" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentMcpToolUseEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentMcpToolUse = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.mcp_tool_result" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockAgentMcpToolResultEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentMcpToolResult = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.tool_use" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentToolUseEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentToolUse = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.tool_result" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockAgentToolResultEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentToolResult = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.thread_message_received" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentThreadMessageReceivedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentThreadMessageReceived = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.thread_message_sent" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentThreadMessageSentEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentThreadMessageSent = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.thread_context_compacted" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsAgentThreadContextCompactedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentThreadContextCompacted = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.error" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockSessionErrorEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionError = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.status_rescheduled" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionStatusRescheduledEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionStatusRescheduled = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.status_running" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionStatusRunningEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionStatusRunning = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.status_idle" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionStatusIdleEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionStatusIdle = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.status_terminated" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionStatusTerminatedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionStatusTerminated = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.thread_created" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionThreadCreatedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionThreadCreated = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.thread_status_running" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionThreadStatusRunningEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionThreadStatusRunning = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.thread_status_idle" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionThreadStatusIdleEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionThreadStatusIdle = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.thread_status_terminated" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionThreadStatusTerminatedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionThreadStatusTerminated = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.thread_status_rescheduled" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionThreadStatusRescheduledEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionThreadStatusRescheduled = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.updated" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockSessionUpdatedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionUpdated = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.deleted" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionDeletedEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionDeleted = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "session.usage" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSessionUsageEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                sessionUsage = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "agent.mcp_elicitation" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsBedrockAgentMcpElicitationEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                agentMcpElicitation = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "user.mcp_elicitation_response" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<
                                BetaManagedAgentsBedrockUserMcpElicitationResponseEvent
                            >(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                userMcpElicitationResponse = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "span.model_request_start" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSpanModelRequestStartEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                spanModelRequestStart = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "span.model_request_end" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSpanModelRequestEndEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                spanModelRequestEnd = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "span.outcome_evaluation_start" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSpanOutcomeEvaluationStartEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                spanOutcomeEvaluationStart = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "span.outcome_evaluation_ongoing" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                spanOutcomeEvaluationOngoing = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "span.outcome_evaluation_end" -> {
                    return tryDeserialize(
                            node,
                            jacksonTypeRef<BetaManagedAgentsSpanOutcomeEvaluationEndEvent>(),
                        )
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                spanOutcomeEvaluationEnd = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "event_start" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsStartEvent>())
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                eventStart = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
                "event_delta" -> {
                    return tryDeserialize(node, jacksonTypeRef<BetaManagedAgentsDeltaEvent>())
                        ?.let {
                            BetaManagedAgentsStreamBedrockSessionThreadEvents(
                                eventDelta = it,
                                _json = json,
                            )
                        } ?: BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
                }
            }

            return BetaManagedAgentsStreamBedrockSessionThreadEvents(_json = json)
        }
    }

    internal class Serializer :
        BaseSerializer<BetaManagedAgentsStreamBedrockSessionThreadEvents>(
            BetaManagedAgentsStreamBedrockSessionThreadEvents::class
        ) {

        override fun serialize(
            value: BetaManagedAgentsStreamBedrockSessionThreadEvents,
            generator: JsonGenerator,
            provider: SerializerProvider,
        ) {
            when {
                value.userMessage != null -> generator.writeObject(value.userMessage)
                value.userInterrupt != null -> generator.writeObject(value.userInterrupt)
                value.userToolConfirmation != null ->
                    generator.writeObject(value.userToolConfirmation)
                value.userCustomToolResult != null ->
                    generator.writeObject(value.userCustomToolResult)
                value.userDefineOutcome != null -> generator.writeObject(value.userDefineOutcome)
                value.userToolResult != null -> generator.writeObject(value.userToolResult)
                value.systemMessage != null -> generator.writeObject(value.systemMessage)
                value.agentCustomToolUse != null -> generator.writeObject(value.agentCustomToolUse)
                value.agentMessage != null -> generator.writeObject(value.agentMessage)
                value.agentThinking != null -> generator.writeObject(value.agentThinking)
                value.agentMcpToolUse != null -> generator.writeObject(value.agentMcpToolUse)
                value.agentMcpToolResult != null -> generator.writeObject(value.agentMcpToolResult)
                value.agentToolUse != null -> generator.writeObject(value.agentToolUse)
                value.agentToolResult != null -> generator.writeObject(value.agentToolResult)
                value.agentThreadMessageReceived != null ->
                    generator.writeObject(value.agentThreadMessageReceived)
                value.agentThreadMessageSent != null ->
                    generator.writeObject(value.agentThreadMessageSent)
                value.agentThreadContextCompacted != null ->
                    generator.writeObject(value.agentThreadContextCompacted)
                value.sessionError != null -> generator.writeObject(value.sessionError)
                value.sessionStatusRescheduled != null ->
                    generator.writeObject(value.sessionStatusRescheduled)
                value.sessionStatusRunning != null ->
                    generator.writeObject(value.sessionStatusRunning)
                value.sessionStatusIdle != null -> generator.writeObject(value.sessionStatusIdle)
                value.sessionStatusTerminated != null ->
                    generator.writeObject(value.sessionStatusTerminated)
                value.sessionThreadCreated != null ->
                    generator.writeObject(value.sessionThreadCreated)
                value.sessionThreadStatusRunning != null ->
                    generator.writeObject(value.sessionThreadStatusRunning)
                value.sessionThreadStatusIdle != null ->
                    generator.writeObject(value.sessionThreadStatusIdle)
                value.sessionThreadStatusTerminated != null ->
                    generator.writeObject(value.sessionThreadStatusTerminated)
                value.sessionThreadStatusRescheduled != null ->
                    generator.writeObject(value.sessionThreadStatusRescheduled)
                value.sessionUpdated != null -> generator.writeObject(value.sessionUpdated)
                value.sessionDeleted != null -> generator.writeObject(value.sessionDeleted)
                value.sessionUsage != null -> generator.writeObject(value.sessionUsage)
                value.agentMcpElicitation != null ->
                    generator.writeObject(value.agentMcpElicitation)
                value.userMcpElicitationResponse != null ->
                    generator.writeObject(value.userMcpElicitationResponse)
                value.spanModelRequestStart != null ->
                    generator.writeObject(value.spanModelRequestStart)
                value.spanModelRequestEnd != null ->
                    generator.writeObject(value.spanModelRequestEnd)
                value.spanOutcomeEvaluationStart != null ->
                    generator.writeObject(value.spanOutcomeEvaluationStart)
                value.spanOutcomeEvaluationOngoing != null ->
                    generator.writeObject(value.spanOutcomeEvaluationOngoing)
                value.spanOutcomeEvaluationEnd != null ->
                    generator.writeObject(value.spanOutcomeEvaluationEnd)
                value.eventStart != null -> generator.writeObject(value.eventStart)
                value.eventDelta != null -> generator.writeObject(value.eventDelta)
                value._json != null -> generator.writeObject(value._json)
                else ->
                    throw IllegalStateException(
                        "Invalid BetaManagedAgentsStreamBedrockSessionThreadEvents"
                    )
            }
        }
    }

    class Type private constructor(private val value: JsonField<String>) : Enum {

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

            @JvmField val USER_MESSAGE = Type(JsonField.of("user.message"))

            @JvmField val USER_INTERRUPT = Type(JsonField.of("user.interrupt"))

            @JvmField val USER_TOOL_CONFIRMATION = Type(JsonField.of("user.tool_confirmation"))

            @JvmField val USER_CUSTOM_TOOL_RESULT = Type(JsonField.of("user.custom_tool_result"))

            @JvmField val USER_DEFINE_OUTCOME = Type(JsonField.of("user.define_outcome"))

            @JvmField val USER_TOOL_RESULT = Type(JsonField.of("user.tool_result"))

            @JvmField val SYSTEM_MESSAGE = Type(JsonField.of("system.message"))

            @JvmField val AGENT_CUSTOM_TOOL_USE = Type(JsonField.of("agent.custom_tool_use"))

            @JvmField val AGENT_MESSAGE = Type(JsonField.of("agent.message"))

            @JvmField val AGENT_THINKING = Type(JsonField.of("agent.thinking"))

            @JvmField val AGENT_MCP_TOOL_USE = Type(JsonField.of("agent.mcp_tool_use"))

            @JvmField val AGENT_MCP_TOOL_RESULT = Type(JsonField.of("agent.mcp_tool_result"))

            @JvmField val AGENT_TOOL_USE = Type(JsonField.of("agent.tool_use"))

            @JvmField val AGENT_TOOL_RESULT = Type(JsonField.of("agent.tool_result"))

            @JvmField
            val AGENT_THREAD_MESSAGE_RECEIVED = Type(JsonField.of("agent.thread_message_received"))

            @JvmField
            val AGENT_THREAD_MESSAGE_SENT = Type(JsonField.of("agent.thread_message_sent"))

            @JvmField
            val AGENT_THREAD_CONTEXT_COMPACTED =
                Type(JsonField.of("agent.thread_context_compacted"))

            @JvmField val SESSION_ERROR = Type(JsonField.of("session.error"))

            @JvmField
            val SESSION_STATUS_RESCHEDULED = Type(JsonField.of("session.status_rescheduled"))

            @JvmField val SESSION_STATUS_RUNNING = Type(JsonField.of("session.status_running"))

            @JvmField val SESSION_STATUS_IDLE = Type(JsonField.of("session.status_idle"))

            @JvmField
            val SESSION_STATUS_TERMINATED = Type(JsonField.of("session.status_terminated"))

            @JvmField val SESSION_THREAD_CREATED = Type(JsonField.of("session.thread_created"))

            @JvmField
            val SESSION_THREAD_STATUS_RUNNING = Type(JsonField.of("session.thread_status_running"))

            @JvmField
            val SESSION_THREAD_STATUS_IDLE = Type(JsonField.of("session.thread_status_idle"))

            @JvmField
            val SESSION_THREAD_STATUS_TERMINATED =
                Type(JsonField.of("session.thread_status_terminated"))

            @JvmField
            val SESSION_THREAD_STATUS_RESCHEDULED =
                Type(JsonField.of("session.thread_status_rescheduled"))

            @JvmField val SESSION_UPDATED = Type(JsonField.of("session.updated"))

            @JvmField val SESSION_DELETED = Type(JsonField.of("session.deleted"))

            @JvmField val SESSION_USAGE = Type(JsonField.of("session.usage"))

            @JvmField val AGENT_MCP_ELICITATION = Type(JsonField.of("agent.mcp_elicitation"))

            @JvmField
            val USER_MCP_ELICITATION_RESPONSE = Type(JsonField.of("user.mcp_elicitation_response"))

            @JvmField val SPAN_MODEL_REQUEST_START = Type(JsonField.of("span.model_request_start"))

            @JvmField val SPAN_MODEL_REQUEST_END = Type(JsonField.of("span.model_request_end"))

            @JvmField
            val SPAN_OUTCOME_EVALUATION_START = Type(JsonField.of("span.outcome_evaluation_start"))

            @JvmField
            val SPAN_OUTCOME_EVALUATION_ONGOING =
                Type(JsonField.of("span.outcome_evaluation_ongoing"))

            @JvmField
            val SPAN_OUTCOME_EVALUATION_END = Type(JsonField.of("span.outcome_evaluation_end"))

            @JvmField val EVENT_START = Type(JsonField.of("event_start"))

            @JvmField val EVENT_DELTA = Type(JsonField.of("event_delta"))

            @JvmStatic
            fun of(value: String): Type =
                // Intern known values so `==` works
                when (value) {
                    "user.message" -> USER_MESSAGE
                    "user.interrupt" -> USER_INTERRUPT
                    "user.tool_confirmation" -> USER_TOOL_CONFIRMATION
                    "user.custom_tool_result" -> USER_CUSTOM_TOOL_RESULT
                    "user.define_outcome" -> USER_DEFINE_OUTCOME
                    "user.tool_result" -> USER_TOOL_RESULT
                    "system.message" -> SYSTEM_MESSAGE
                    "agent.custom_tool_use" -> AGENT_CUSTOM_TOOL_USE
                    "agent.message" -> AGENT_MESSAGE
                    "agent.thinking" -> AGENT_THINKING
                    "agent.mcp_tool_use" -> AGENT_MCP_TOOL_USE
                    "agent.mcp_tool_result" -> AGENT_MCP_TOOL_RESULT
                    "agent.tool_use" -> AGENT_TOOL_USE
                    "agent.tool_result" -> AGENT_TOOL_RESULT
                    "agent.thread_message_received" -> AGENT_THREAD_MESSAGE_RECEIVED
                    "agent.thread_message_sent" -> AGENT_THREAD_MESSAGE_SENT
                    "agent.thread_context_compacted" -> AGENT_THREAD_CONTEXT_COMPACTED
                    "session.error" -> SESSION_ERROR
                    "session.status_rescheduled" -> SESSION_STATUS_RESCHEDULED
                    "session.status_running" -> SESSION_STATUS_RUNNING
                    "session.status_idle" -> SESSION_STATUS_IDLE
                    "session.status_terminated" -> SESSION_STATUS_TERMINATED
                    "session.thread_created" -> SESSION_THREAD_CREATED
                    "session.thread_status_running" -> SESSION_THREAD_STATUS_RUNNING
                    "session.thread_status_idle" -> SESSION_THREAD_STATUS_IDLE
                    "session.thread_status_terminated" -> SESSION_THREAD_STATUS_TERMINATED
                    "session.thread_status_rescheduled" -> SESSION_THREAD_STATUS_RESCHEDULED
                    "session.updated" -> SESSION_UPDATED
                    "session.deleted" -> SESSION_DELETED
                    "session.usage" -> SESSION_USAGE
                    "agent.mcp_elicitation" -> AGENT_MCP_ELICITATION
                    "user.mcp_elicitation_response" -> USER_MCP_ELICITATION_RESPONSE
                    "span.model_request_start" -> SPAN_MODEL_REQUEST_START
                    "span.model_request_end" -> SPAN_MODEL_REQUEST_END
                    "span.outcome_evaluation_start" -> SPAN_OUTCOME_EVALUATION_START
                    "span.outcome_evaluation_ongoing" -> SPAN_OUTCOME_EVALUATION_ONGOING
                    "span.outcome_evaluation_end" -> SPAN_OUTCOME_EVALUATION_END
                    "event_start" -> EVENT_START
                    "event_delta" -> EVENT_DELTA
                    else -> Type(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Type =
                value.asString().getOrNull()?.let { of(it) } ?: Type(value)
        }

        /** An enum containing [Type]'s known values. */
        enum class Known {
            USER_MESSAGE,
            USER_INTERRUPT,
            USER_TOOL_CONFIRMATION,
            USER_CUSTOM_TOOL_RESULT,
            USER_DEFINE_OUTCOME,
            USER_TOOL_RESULT,
            SYSTEM_MESSAGE,
            AGENT_CUSTOM_TOOL_USE,
            AGENT_MESSAGE,
            AGENT_THINKING,
            AGENT_MCP_TOOL_USE,
            AGENT_MCP_TOOL_RESULT,
            AGENT_TOOL_USE,
            AGENT_TOOL_RESULT,
            AGENT_THREAD_MESSAGE_RECEIVED,
            AGENT_THREAD_MESSAGE_SENT,
            AGENT_THREAD_CONTEXT_COMPACTED,
            SESSION_ERROR,
            SESSION_STATUS_RESCHEDULED,
            SESSION_STATUS_RUNNING,
            SESSION_STATUS_IDLE,
            SESSION_STATUS_TERMINATED,
            SESSION_THREAD_CREATED,
            SESSION_THREAD_STATUS_RUNNING,
            SESSION_THREAD_STATUS_IDLE,
            SESSION_THREAD_STATUS_TERMINATED,
            SESSION_THREAD_STATUS_RESCHEDULED,
            SESSION_UPDATED,
            SESSION_DELETED,
            SESSION_USAGE,
            AGENT_MCP_ELICITATION,
            USER_MCP_ELICITATION_RESPONSE,
            SPAN_MODEL_REQUEST_START,
            SPAN_MODEL_REQUEST_END,
            SPAN_OUTCOME_EVALUATION_START,
            SPAN_OUTCOME_EVALUATION_ONGOING,
            SPAN_OUTCOME_EVALUATION_END,
            EVENT_START,
            EVENT_DELTA,
        }

        /**
         * An enum containing [Type]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Type] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            USER_MESSAGE,
            USER_INTERRUPT,
            USER_TOOL_CONFIRMATION,
            USER_CUSTOM_TOOL_RESULT,
            USER_DEFINE_OUTCOME,
            USER_TOOL_RESULT,
            SYSTEM_MESSAGE,
            AGENT_CUSTOM_TOOL_USE,
            AGENT_MESSAGE,
            AGENT_THINKING,
            AGENT_MCP_TOOL_USE,
            AGENT_MCP_TOOL_RESULT,
            AGENT_TOOL_USE,
            AGENT_TOOL_RESULT,
            AGENT_THREAD_MESSAGE_RECEIVED,
            AGENT_THREAD_MESSAGE_SENT,
            AGENT_THREAD_CONTEXT_COMPACTED,
            SESSION_ERROR,
            SESSION_STATUS_RESCHEDULED,
            SESSION_STATUS_RUNNING,
            SESSION_STATUS_IDLE,
            SESSION_STATUS_TERMINATED,
            SESSION_THREAD_CREATED,
            SESSION_THREAD_STATUS_RUNNING,
            SESSION_THREAD_STATUS_IDLE,
            SESSION_THREAD_STATUS_TERMINATED,
            SESSION_THREAD_STATUS_RESCHEDULED,
            SESSION_UPDATED,
            SESSION_DELETED,
            SESSION_USAGE,
            AGENT_MCP_ELICITATION,
            USER_MCP_ELICITATION_RESPONSE,
            SPAN_MODEL_REQUEST_START,
            SPAN_MODEL_REQUEST_END,
            SPAN_OUTCOME_EVALUATION_START,
            SPAN_OUTCOME_EVALUATION_ONGOING,
            SPAN_OUTCOME_EVALUATION_END,
            EVENT_START,
            EVENT_DELTA,
            /** An enum member indicating that [Type] was instantiated with an unknown value. */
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
                USER_MESSAGE -> Value.USER_MESSAGE
                USER_INTERRUPT -> Value.USER_INTERRUPT
                USER_TOOL_CONFIRMATION -> Value.USER_TOOL_CONFIRMATION
                USER_CUSTOM_TOOL_RESULT -> Value.USER_CUSTOM_TOOL_RESULT
                USER_DEFINE_OUTCOME -> Value.USER_DEFINE_OUTCOME
                USER_TOOL_RESULT -> Value.USER_TOOL_RESULT
                SYSTEM_MESSAGE -> Value.SYSTEM_MESSAGE
                AGENT_CUSTOM_TOOL_USE -> Value.AGENT_CUSTOM_TOOL_USE
                AGENT_MESSAGE -> Value.AGENT_MESSAGE
                AGENT_THINKING -> Value.AGENT_THINKING
                AGENT_MCP_TOOL_USE -> Value.AGENT_MCP_TOOL_USE
                AGENT_MCP_TOOL_RESULT -> Value.AGENT_MCP_TOOL_RESULT
                AGENT_TOOL_USE -> Value.AGENT_TOOL_USE
                AGENT_TOOL_RESULT -> Value.AGENT_TOOL_RESULT
                AGENT_THREAD_MESSAGE_RECEIVED -> Value.AGENT_THREAD_MESSAGE_RECEIVED
                AGENT_THREAD_MESSAGE_SENT -> Value.AGENT_THREAD_MESSAGE_SENT
                AGENT_THREAD_CONTEXT_COMPACTED -> Value.AGENT_THREAD_CONTEXT_COMPACTED
                SESSION_ERROR -> Value.SESSION_ERROR
                SESSION_STATUS_RESCHEDULED -> Value.SESSION_STATUS_RESCHEDULED
                SESSION_STATUS_RUNNING -> Value.SESSION_STATUS_RUNNING
                SESSION_STATUS_IDLE -> Value.SESSION_STATUS_IDLE
                SESSION_STATUS_TERMINATED -> Value.SESSION_STATUS_TERMINATED
                SESSION_THREAD_CREATED -> Value.SESSION_THREAD_CREATED
                SESSION_THREAD_STATUS_RUNNING -> Value.SESSION_THREAD_STATUS_RUNNING
                SESSION_THREAD_STATUS_IDLE -> Value.SESSION_THREAD_STATUS_IDLE
                SESSION_THREAD_STATUS_TERMINATED -> Value.SESSION_THREAD_STATUS_TERMINATED
                SESSION_THREAD_STATUS_RESCHEDULED -> Value.SESSION_THREAD_STATUS_RESCHEDULED
                SESSION_UPDATED -> Value.SESSION_UPDATED
                SESSION_DELETED -> Value.SESSION_DELETED
                SESSION_USAGE -> Value.SESSION_USAGE
                AGENT_MCP_ELICITATION -> Value.AGENT_MCP_ELICITATION
                USER_MCP_ELICITATION_RESPONSE -> Value.USER_MCP_ELICITATION_RESPONSE
                SPAN_MODEL_REQUEST_START -> Value.SPAN_MODEL_REQUEST_START
                SPAN_MODEL_REQUEST_END -> Value.SPAN_MODEL_REQUEST_END
                SPAN_OUTCOME_EVALUATION_START -> Value.SPAN_OUTCOME_EVALUATION_START
                SPAN_OUTCOME_EVALUATION_ONGOING -> Value.SPAN_OUTCOME_EVALUATION_ONGOING
                SPAN_OUTCOME_EVALUATION_END -> Value.SPAN_OUTCOME_EVALUATION_END
                EVENT_START -> Value.EVENT_START
                EVENT_DELTA -> Value.EVENT_DELTA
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
                USER_MESSAGE -> Known.USER_MESSAGE
                USER_INTERRUPT -> Known.USER_INTERRUPT
                USER_TOOL_CONFIRMATION -> Known.USER_TOOL_CONFIRMATION
                USER_CUSTOM_TOOL_RESULT -> Known.USER_CUSTOM_TOOL_RESULT
                USER_DEFINE_OUTCOME -> Known.USER_DEFINE_OUTCOME
                USER_TOOL_RESULT -> Known.USER_TOOL_RESULT
                SYSTEM_MESSAGE -> Known.SYSTEM_MESSAGE
                AGENT_CUSTOM_TOOL_USE -> Known.AGENT_CUSTOM_TOOL_USE
                AGENT_MESSAGE -> Known.AGENT_MESSAGE
                AGENT_THINKING -> Known.AGENT_THINKING
                AGENT_MCP_TOOL_USE -> Known.AGENT_MCP_TOOL_USE
                AGENT_MCP_TOOL_RESULT -> Known.AGENT_MCP_TOOL_RESULT
                AGENT_TOOL_USE -> Known.AGENT_TOOL_USE
                AGENT_TOOL_RESULT -> Known.AGENT_TOOL_RESULT
                AGENT_THREAD_MESSAGE_RECEIVED -> Known.AGENT_THREAD_MESSAGE_RECEIVED
                AGENT_THREAD_MESSAGE_SENT -> Known.AGENT_THREAD_MESSAGE_SENT
                AGENT_THREAD_CONTEXT_COMPACTED -> Known.AGENT_THREAD_CONTEXT_COMPACTED
                SESSION_ERROR -> Known.SESSION_ERROR
                SESSION_STATUS_RESCHEDULED -> Known.SESSION_STATUS_RESCHEDULED
                SESSION_STATUS_RUNNING -> Known.SESSION_STATUS_RUNNING
                SESSION_STATUS_IDLE -> Known.SESSION_STATUS_IDLE
                SESSION_STATUS_TERMINATED -> Known.SESSION_STATUS_TERMINATED
                SESSION_THREAD_CREATED -> Known.SESSION_THREAD_CREATED
                SESSION_THREAD_STATUS_RUNNING -> Known.SESSION_THREAD_STATUS_RUNNING
                SESSION_THREAD_STATUS_IDLE -> Known.SESSION_THREAD_STATUS_IDLE
                SESSION_THREAD_STATUS_TERMINATED -> Known.SESSION_THREAD_STATUS_TERMINATED
                SESSION_THREAD_STATUS_RESCHEDULED -> Known.SESSION_THREAD_STATUS_RESCHEDULED
                SESSION_UPDATED -> Known.SESSION_UPDATED
                SESSION_DELETED -> Known.SESSION_DELETED
                SESSION_USAGE -> Known.SESSION_USAGE
                AGENT_MCP_ELICITATION -> Known.AGENT_MCP_ELICITATION
                USER_MCP_ELICITATION_RESPONSE -> Known.USER_MCP_ELICITATION_RESPONSE
                SPAN_MODEL_REQUEST_START -> Known.SPAN_MODEL_REQUEST_START
                SPAN_MODEL_REQUEST_END -> Known.SPAN_MODEL_REQUEST_END
                SPAN_OUTCOME_EVALUATION_START -> Known.SPAN_OUTCOME_EVALUATION_START
                SPAN_OUTCOME_EVALUATION_ONGOING -> Known.SPAN_OUTCOME_EVALUATION_ONGOING
                SPAN_OUTCOME_EVALUATION_END -> Known.SPAN_OUTCOME_EVALUATION_END
                EVENT_START -> Known.EVENT_START
                EVENT_DELTA -> Known.EVENT_DELTA
                else -> throw AnthropicInvalidDataException("Unknown Type: $value")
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
        fun validate(): Type = apply {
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

            return other is Type && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }
}
