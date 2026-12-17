package com.anthropic.models.beta.sessions.threads

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAskPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsAnthropicSkill
import com.anthropic.models.beta.agents.BetaManagedAgentsCustomSkill
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpServerUrlDefinition
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsDisabled
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsServiceAccountExecutionIdentity
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsCacheCreationUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaContent
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsServerToolUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAgent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUpdatedEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsStartEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemMessageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsUserToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentCustomToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentEvaluatedPermission
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpSkillReadEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpSkillReadResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMcpToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentMessageEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThinkingEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadContextCompactedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageReceivedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentThreadMessageSentEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolEvaluation
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolEvaluationAlwaysAllow
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsMcpSkillDecisionAllow
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusExhausted
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionDeletedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionEndTurn
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionErrorEvent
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
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionUsageSnapshot
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanModelRequestEndEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanModelRequestStartEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanModelUsage
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationEndEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSpanOutcomeEvaluationStartEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsToolUseLimitReachedError
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserCustomToolResultEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserDefineOutcomeEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserInterruptEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMcpSkillConfirmationEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserToolConfirmationEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunCreatedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunErrorEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunPhase
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunPhaseEndedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunPhaseStartedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunResultCompleted
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunStatusEndedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunStatusIdleEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsWorkflowRunStatusRunningEvent
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsStreamSessionThreadEventsTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaManagedAgentsUserMessageEvent.builder()
                .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                .addTextContent("Where is my order #1234?")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserMessage(
                BetaManagedAgentsUserMessageEvent.builder()
                    .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                    .addTextContent("Where is my order #1234?")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserInterrupt() {
        val userInterrupt =
            BetaManagedAgentsUserInterruptEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserInterrupt(userInterrupt)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userInterrupt" to Optional.of(userInterrupt)))
    }

    @Test
    fun ofUserInterruptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserInterrupt(
                BetaManagedAgentsUserInterruptEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserToolConfirmation() {
        val userToolConfirmation =
            BetaManagedAgentsUserToolConfirmationEvent.builder()
                .id("id")
                .result(BetaManagedAgentsUserToolConfirmationEvent.Result.ALLOW)
                .toolUseId("tool_use_id")
                .denyMessage("deny_message")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserToolConfirmation(userToolConfirmation)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userToolConfirmation" to Optional.of(userToolConfirmation)))
    }

    @Test
    fun ofUserToolConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserToolConfirmation(
                BetaManagedAgentsUserToolConfirmationEvent.builder()
                    .id("id")
                    .result(BetaManagedAgentsUserToolConfirmationEvent.Result.ALLOW)
                    .toolUseId("tool_use_id")
                    .denyMessage("deny_message")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserCustomToolResult() {
        val userCustomToolResult =
            BetaManagedAgentsUserCustomToolResultEvent.builder()
                .id("id")
                .customToolUseId("custom_tool_use_id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserCustomToolResult(userCustomToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userCustomToolResult" to Optional.of(userCustomToolResult)))
    }

    @Test
    fun ofUserCustomToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserCustomToolResult(
                BetaManagedAgentsUserCustomToolResultEvent.builder()
                    .id("id")
                    .customToolUseId("custom_tool_use_id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentCustomToolUse() {
        val agentCustomToolUse =
            BetaManagedAgentsAgentCustomToolUseEvent.builder()
                .id("id")
                .input(
                    BetaManagedAgentsAgentCustomToolUseEvent.Input.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .name("name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentCustomToolUse(agentCustomToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentCustomToolUse" to Optional.of(agentCustomToolUse)))
    }

    @Test
    fun ofAgentCustomToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentCustomToolUse(
                BetaManagedAgentsAgentCustomToolUseEvent.builder()
                    .id("id")
                    .input(
                        BetaManagedAgentsAgentCustomToolUseEvent.Input.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .name("name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                    .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentMessage() {
        val agentMessage =
            BetaManagedAgentsAgentMessageEvent.builder()
                .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                .addTextContent("Let me look up order #1234 for you.")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMessage(agentMessage)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentMessage" to Optional.of(agentMessage)))
    }

    @Test
    fun ofAgentMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMessage(
                BetaManagedAgentsAgentMessageEvent.builder()
                    .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                    .addTextContent("Let me look up order #1234 for you.")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentThinking() {
        val agentThinking =
            BetaManagedAgentsAgentThinkingEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThinking(agentThinking)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentThinking" to Optional.of(agentThinking)))
    }

    @Test
    fun ofAgentThinkingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThinking(
                BetaManagedAgentsAgentThinkingEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentMcpToolUse() {
        val agentMcpToolUse =
            BetaManagedAgentsAgentMcpToolUseEvent.builder()
                .id("id")
                .input(
                    BetaManagedAgentsAgentMcpToolUseEvent.Input.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .mcpServerName("mcp_server_name")
                .name("name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpToolUse(agentMcpToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentMcpToolUse" to Optional.of(agentMcpToolUse)))
    }

    @Test
    fun ofAgentMcpToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpToolUse(
                BetaManagedAgentsAgentMcpToolUseEvent.builder()
                    .id("id")
                    .input(
                        BetaManagedAgentsAgentMcpToolUseEvent.Input.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .mcpServerName("mcp_server_name")
                    .name("name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                    .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentMcpToolResult() {
        val agentMcpToolResult =
            BetaManagedAgentsAgentMcpToolResultEvent.builder()
                .id("id")
                .mcpToolUseId("mcp_tool_use_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpToolResult(agentMcpToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentMcpToolResult" to Optional.of(agentMcpToolResult)))
    }

    @Test
    fun ofAgentMcpToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpToolResult(
                BetaManagedAgentsAgentMcpToolResultEvent.builder()
                    .id("id")
                    .mcpToolUseId("mcp_tool_use_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentToolUse() {
        val agentToolUse =
            BetaManagedAgentsAgentToolUseEvent.builder()
                .id("id")
                .input(
                    BetaManagedAgentsAgentToolUseEvent.Input.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .name("name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentToolUse(agentToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentToolUse" to Optional.of(agentToolUse)))
    }

    @Test
    fun ofAgentToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentToolUse(
                BetaManagedAgentsAgentToolUseEvent.builder()
                    .id("id")
                    .input(
                        BetaManagedAgentsAgentToolUseEvent.Input.builder()
                            .putAdditionalProperty("foo", JsonValue.from("bar"))
                            .build()
                    )
                    .name("name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                    .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentToolResult() {
        val agentToolResult =
            BetaManagedAgentsAgentToolResultEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .toolUseId("tool_use_id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentToolResult(agentToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentToolResult" to Optional.of(agentToolResult)))
    }

    @Test
    fun ofAgentToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentToolResult(
                BetaManagedAgentsAgentToolResultEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toolUseId("tool_use_id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentThreadMessageReceived() {
        val agentThreadMessageReceived =
            BetaManagedAgentsAgentThreadMessageReceivedEvent.builder()
                .id("id")
                .addTextContent("Where is my order #1234?")
                .fromSessionThreadId("from_session_thread_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .fromAgentName("from_agent_name")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadMessageReceived(
                agentThreadMessageReceived
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("agentThreadMessageReceived" to Optional.of(agentThreadMessageReceived))
            )
    }

    @Test
    fun ofAgentThreadMessageReceivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadMessageReceived(
                BetaManagedAgentsAgentThreadMessageReceivedEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .fromSessionThreadId("from_session_thread_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .fromAgentName("from_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentThreadMessageSent() {
        val agentThreadMessageSent =
            BetaManagedAgentsAgentThreadMessageSentEvent.builder()
                .id("id")
                .addTextContent("Where is my order #1234?")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .toSessionThreadId("to_session_thread_id")
                .toAgentName("to_agent_name")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadMessageSent(
                agentThreadMessageSent
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentThreadMessageSent" to Optional.of(agentThreadMessageSent)))
    }

    @Test
    fun ofAgentThreadMessageSentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadMessageSent(
                BetaManagedAgentsAgentThreadMessageSentEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toSessionThreadId("to_session_thread_id")
                    .toAgentName("to_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentThreadContextCompacted() {
        val agentThreadContextCompacted =
            BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadContextCompacted(
                agentThreadContextCompacted
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("agentThreadContextCompacted" to Optional.of(agentThreadContextCompacted))
            )
    }

    @Test
    fun ofAgentThreadContextCompactedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentThreadContextCompacted(
                BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionError() {
        val sessionError =
            BetaManagedAgentsSessionErrorEvent.builder()
                .id("id")
                .error(
                    BetaManagedAgentsToolUseLimitReachedError.builder()
                        .message(
                            "This turn stopped because the agent loop reached its limit of 500 tool-use rounds since the turn started or last resumed. A round is one model response that calls tools, plus running those tools. Nothing failed. Send the session a new message to continue; nothing from the stopped turn is discarded."
                        )
                        .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionError(sessionError)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionError" to Optional.of(sessionError)))
    }

    @Test
    fun ofSessionErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionError(
                BetaManagedAgentsSessionErrorEvent.builder()
                    .id("id")
                    .error(
                        BetaManagedAgentsToolUseLimitReachedError.builder()
                            .message(
                                "This turn stopped because the agent loop reached its limit of 500 tool-use rounds since the turn started or last resumed. A round is one model response that calls tools, plus running those tools. Nothing failed. Send the session a new message to continue; nothing from the stopped turn is discarded."
                            )
                            .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionStatusRescheduled() {
        val sessionStatusRescheduled =
            BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusRescheduled(
                sessionStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionStatusRescheduled" to Optional.of(sessionStatusRescheduled)))
    }

    @Test
    fun ofSessionStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusRescheduled(
                BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionStatusRunning() {
        val sessionStatusRunning =
            BetaManagedAgentsSessionStatusRunningEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusRunning(sessionStatusRunning)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionStatusRunning" to Optional.of(sessionStatusRunning)))
    }

    @Test
    fun ofSessionStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusRunning(
                BetaManagedAgentsSessionStatusRunningEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionStatusIdle() {
        val sessionStatusIdle =
            BetaManagedAgentsSessionStatusIdleEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .stopDetails(
                    BetaManagedAgentsSessionRefusalStopDetails.builder()
                        .category(BetaManagedAgentsSessionRefusalStopDetails.Category.CYBER)
                        .explanation("explanation")
                        .build()
                )
                .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusIdle(sessionStatusIdle)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionStatusIdle" to Optional.of(sessionStatusIdle)))
    }

    @Test
    fun ofSessionStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusIdle(
                BetaManagedAgentsSessionStatusIdleEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .stopDetails(
                        BetaManagedAgentsSessionRefusalStopDetails.builder()
                            .category(BetaManagedAgentsSessionRefusalStopDetails.Category.CYBER)
                            .explanation("explanation")
                            .build()
                    )
                    .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionStatusTerminated() {
        val sessionStatusTerminated =
            BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusTerminated(
                sessionStatusTerminated
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionStatusTerminated" to Optional.of(sessionStatusTerminated)))
    }

    @Test
    fun ofSessionStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionStatusTerminated(
                BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionThreadCreated() {
        val sessionThreadCreated =
            BetaManagedAgentsSessionThreadCreatedEvent.builder()
                .id("sevt_011CZkZWXb7pJkx1shYaqoCu")
                .agentName("Researcher")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                .workflowRunId(null)
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadCreated(sessionThreadCreated)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionThreadCreated" to Optional.of(sessionThreadCreated)))
    }

    @Test
    fun ofSessionThreadCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadCreated(
                BetaManagedAgentsSessionThreadCreatedEvent.builder()
                    .id("sevt_011CZkZWXb7pJkx1shYaqoCu")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .workflowRunId(null)
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSpanOutcomeEvaluationStart() {
        val spanOutcomeEvaluationStart =
            BetaManagedAgentsSpanOutcomeEvaluationStartEvent.builder()
                .id("sevt_011CZkZTUy4mGhu8peVXnmzr")
                .iteration(0)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationStart(
                spanOutcomeEvaluationStart
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationStart" to Optional.of(spanOutcomeEvaluationStart))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationStart(
                BetaManagedAgentsSpanOutcomeEvaluationStartEvent.builder()
                    .id("sevt_011CZkZTUy4mGhu8peVXnmzr")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSpanOutcomeEvaluationEnd() {
        val spanOutcomeEvaluationEnd =
            BetaManagedAgentsSpanOutcomeEvaluationEndEvent.builder()
                .id("sevt_011CZkZUVz5nHiv9qfWYomas")
                .explanation("All five sections present with inline citations.")
                .iteration(0)
                .outcomeEvaluationStartId("sevt_011CZkZTUy4mGhu8peVXnmzr")
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:31Z"))
                .result("satisfied")
                .usage(
                    BetaManagedAgentsSpanModelUsage.builder()
                        .cacheCreationInputTokens(0)
                        .cacheReadInputTokens(1536)
                        .inputTokens(1842)
                        .outputTokens(213)
                        .speed(BetaManagedAgentsSpanModelUsage.Speed.STANDARD)
                        .build()
                )
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationEnd(
                spanOutcomeEvaluationEnd
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("spanOutcomeEvaluationEnd" to Optional.of(spanOutcomeEvaluationEnd)))
    }

    @Test
    fun ofSpanOutcomeEvaluationEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationEnd(
                BetaManagedAgentsSpanOutcomeEvaluationEndEvent.builder()
                    .id("sevt_011CZkZUVz5nHiv9qfWYomas")
                    .explanation("All five sections present with inline citations.")
                    .iteration(0)
                    .outcomeEvaluationStartId("sevt_011CZkZTUy4mGhu8peVXnmzr")
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:31Z"))
                    .result("satisfied")
                    .usage(
                        BetaManagedAgentsSpanModelUsage.builder()
                            .cacheCreationInputTokens(0)
                            .cacheReadInputTokens(1536)
                            .inputTokens(1842)
                            .outputTokens(213)
                            .speed(BetaManagedAgentsSpanModelUsage.Speed.STANDARD)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSpanModelRequestStart() {
        val spanModelRequestStart =
            BetaManagedAgentsSpanModelRequestStartEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanModelRequestStart(
                spanModelRequestStart
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("spanModelRequestStart" to Optional.of(spanModelRequestStart)))
    }

    @Test
    fun ofSpanModelRequestStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanModelRequestStart(
                BetaManagedAgentsSpanModelRequestStartEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSpanModelRequestEnd() {
        val spanModelRequestEnd =
            BetaManagedAgentsSpanModelRequestEndEvent.builder()
                .id("id")
                .isError(true)
                .modelRequestStartId("model_request_start_id")
                .modelUsage(
                    BetaManagedAgentsSpanModelUsage.builder()
                        .cacheCreationInputTokens(0)
                        .cacheReadInputTokens(0)
                        .inputTokens(0)
                        .outputTokens(0)
                        .speed(BetaManagedAgentsSpanModelUsage.Speed.STANDARD)
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanModelRequestEnd(spanModelRequestEnd)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("spanModelRequestEnd" to Optional.of(spanModelRequestEnd)))
    }

    @Test
    fun ofSpanModelRequestEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanModelRequestEnd(
                BetaManagedAgentsSpanModelRequestEndEvent.builder()
                    .id("id")
                    .isError(true)
                    .modelRequestStartId("model_request_start_id")
                    .modelUsage(
                        BetaManagedAgentsSpanModelUsage.builder()
                            .cacheCreationInputTokens(0)
                            .cacheReadInputTokens(0)
                            .inputTokens(0)
                            .outputTokens(0)
                            .speed(BetaManagedAgentsSpanModelUsage.Speed.STANDARD)
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSpanOutcomeEvaluationOngoing() {
        val spanOutcomeEvaluationOngoing =
            BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent.builder()
                .id("sevt_011CZkZbCG2uPpc6xmDfvTzh")
                .iteration(0)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationOngoing(
                spanOutcomeEvaluationOngoing
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationOngoing" to Optional.of(spanOutcomeEvaluationOngoing))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationOngoingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSpanOutcomeEvaluationOngoing(
                BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent.builder()
                    .id("sevt_011CZkZbCG2uPpc6xmDfvTzh")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserDefineOutcome() {
        val userDefineOutcome =
            BetaManagedAgentsUserDefineOutcomeEvent.builder()
                .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                .description("Produce a 2-page summary as summary.md")
                .maxIterations(3)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .textRubric("Must cover all five sections; cite sources inline.")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserDefineOutcome(userDefineOutcome)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userDefineOutcome" to Optional.of(userDefineOutcome)))
    }

    @Test
    fun ofUserDefineOutcomeRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserDefineOutcome(
                BetaManagedAgentsUserDefineOutcomeEvent.builder()
                    .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                    .description("Produce a 2-page summary as summary.md")
                    .maxIterations(3)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .textRubric("Must cover all five sections; cite sources inline.")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionDeleted() {
        val sessionDeleted =
            BetaManagedAgentsSessionDeletedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionDeleted(sessionDeleted)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionDeleted" to Optional.of(sessionDeleted)))
    }

    @Test
    fun ofSessionDeletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionDeleted(
                BetaManagedAgentsSessionDeletedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionThreadStatusRunning() {
        val sessionThreadStatusRunning =
            BetaManagedAgentsSessionThreadStatusRunningEvent.builder()
                .id("id")
                .agentName("agent_name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusRunning(
                sessionThreadStatusRunning
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("sessionThreadStatusRunning" to Optional.of(sessionThreadStatusRunning))
            )
    }

    @Test
    fun ofSessionThreadStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusRunning(
                BetaManagedAgentsSessionThreadStatusRunningEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionThreadStatusIdle() {
        val sessionThreadStatusIdle =
            BetaManagedAgentsSessionThreadStatusIdleEvent.builder()
                .id("sevt_011CZkZXYc8qKmy2tiZbrpDv")
                .agentName("Researcher")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                .stopDetails(null)
                .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusIdle(
                sessionThreadStatusIdle
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionThreadStatusIdle" to Optional.of(sessionThreadStatusIdle)))
    }

    @Test
    fun ofSessionThreadStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusIdle(
                BetaManagedAgentsSessionThreadStatusIdleEvent.builder()
                    .id("sevt_011CZkZXYc8qKmy2tiZbrpDv")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .stopDetails(null)
                    .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionThreadStatusTerminated() {
        val sessionThreadStatusTerminated =
            BetaManagedAgentsSessionThreadStatusTerminatedEvent.builder()
                .id("id")
                .agentName("agent_name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusTerminated(
                sessionThreadStatusTerminated
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf("sessionThreadStatusTerminated" to Optional.of(sessionThreadStatusTerminated))
            )
    }

    @Test
    fun ofSessionThreadStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusTerminated(
                BetaManagedAgentsSessionThreadStatusTerminatedEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserToolResult() {
        val userToolResult =
            BetaManagedAgentsUserToolResultEvent.builder()
                .id("id")
                .toolUseId("tool_use_id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserToolResult(userToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userToolResult" to Optional.of(userToolResult)))
    }

    @Test
    fun ofUserToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserToolResult(
                BetaManagedAgentsUserToolResultEvent.builder()
                    .id("id")
                    .toolUseId("tool_use_id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionThreadStatusRescheduled() {
        val sessionThreadStatusRescheduled =
            BetaManagedAgentsSessionThreadStatusRescheduledEvent.builder()
                .id("id")
                .agentName("agent_name")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusRescheduled(
                sessionThreadStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(
                mapOf(
                    "sessionThreadStatusRescheduled" to Optional.of(sessionThreadStatusRescheduled)
                )
            )
    }

    @Test
    fun ofSessionThreadStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionThreadStatusRescheduled(
                BetaManagedAgentsSessionThreadStatusRescheduledEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionUpdated() {
        val sessionUpdated =
            BetaManagedAgentsSessionUpdatedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .agent(
                    BetaManagedAgentsSessionAgent.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .description("A general-purpose starter agent.")
                        .executionIdentity(
                            BetaManagedAgentsServiceAccountExecutionIdentity.builder().build()
                        )
                        .addMcpServer(
                            BetaManagedAgentsMcpServerUrlDefinition.builder()
                                .name("example-mcp")
                                .skills(BetaManagedAgentsMcpSkillsDisabled.builder().build())
                                .url("https://example-server.modelcontextprotocol.io/sse")
                                .build()
                        )
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .multiagent(null)
                        .name("My First Agent")
                        .addSkill(
                            BetaManagedAgentsAnthropicSkill.builder()
                                .skillId("xlsx")
                                .version("1")
                                .build()
                        )
                        .addSkill(
                            BetaManagedAgentsCustomSkill.builder()
                                .skillId("skill_011CZkZFNu9hAbo3jZPRgTmx")
                                .version("2")
                                .build()
                        )
                        .system(
                            "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
                        )
                        .addTool(
                            BetaManagedAgentsAgentToolset20260401.builder()
                                .configs(listOf())
                                .defaultConfig(
                                    BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                        .enabled(true)
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAskPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .version(1)
                        .build()
                )
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .metadata(
                    BetaManagedAgentsSessionUpdatedEvent.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .title("title")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionUpdated(sessionUpdated)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionUpdated" to Optional.of(sessionUpdated)))
    }

    @Test
    fun ofSessionUpdatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionUpdated(
                BetaManagedAgentsSessionUpdatedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .agent(
                        BetaManagedAgentsSessionAgent.builder()
                            .id("agent_011CZkYpogX7uDKUyvBTophP")
                            .description("A general-purpose starter agent.")
                            .executionIdentity(
                                BetaManagedAgentsServiceAccountExecutionIdentity.builder().build()
                            )
                            .addMcpServer(
                                BetaManagedAgentsMcpServerUrlDefinition.builder()
                                    .name("example-mcp")
                                    .skills(BetaManagedAgentsMcpSkillsDisabled.builder().build())
                                    .url("https://example-server.modelcontextprotocol.io/sse")
                                    .build()
                            )
                            .model(
                                BetaManagedAgentsModelConfig.builder()
                                    .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                                    .effort(BetaManagedAgentsEffortLow.builder().build())
                                    .inferenceGeo("inference_geo")
                                    .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                    .build()
                            )
                            .multiagent(null)
                            .name("My First Agent")
                            .addSkill(
                                BetaManagedAgentsAnthropicSkill.builder()
                                    .skillId("xlsx")
                                    .version("1")
                                    .build()
                            )
                            .addSkill(
                                BetaManagedAgentsCustomSkill.builder()
                                    .skillId("skill_011CZkZFNu9hAbo3jZPRgTmx")
                                    .version("2")
                                    .build()
                            )
                            .system(
                                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
                            )
                            .addTool(
                                BetaManagedAgentsAgentToolset20260401.builder()
                                    .configs(listOf())
                                    .defaultConfig(
                                        BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                            .enabled(true)
                                            .permissionPolicy(
                                                BetaManagedAgentsAlwaysAskPolicy.builder().build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .version(1)
                            .build()
                    )
                    .budget(
                        BetaManagedAgentsBudgetLimit.of(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                    )
                    .metadata(
                        BetaManagedAgentsSessionUpdatedEvent.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .title("title")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofEventStart() {
        val eventStart = BetaManagedAgentsStartEvent.builder().agentMessageEvent("id").build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofEventStart(eventStart)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("eventStart" to Optional.of(eventStart)))
    }

    @Test
    fun ofEventStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofEventStart(
                BetaManagedAgentsStartEvent.builder().agentMessageEvent("id").build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofEventDelta() {
        val eventDelta =
            BetaManagedAgentsDeltaEvent.builder()
                .delta(
                    BetaManagedAgentsDeltaContent.builder()
                        .content(BetaManagedAgentsTextBlock.of("Where is my order #1234?"))
                        .index(0L)
                        .build()
                )
                .eventId("event_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofEventDelta(eventDelta)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("eventDelta" to Optional.of(eventDelta)))
    }

    @Test
    fun ofEventDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofEventDelta(
                BetaManagedAgentsDeltaEvent.builder()
                    .delta(
                        BetaManagedAgentsDeltaContent.builder()
                            .content(BetaManagedAgentsTextBlock.of("Where is my order #1234?"))
                            .index(0L)
                            .build()
                    )
                    .eventId("event_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSystemMessage() {
        val systemMessage =
            BetaManagedAgentsSystemMessageEvent.builder()
                .id("id")
                .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSystemMessage(systemMessage)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("systemMessage" to Optional.of(systemMessage)))
    }

    @Test
    fun ofSystemMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSystemMessage(
                BetaManagedAgentsSystemMessageEvent.builder()
                    .id("id")
                    .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofSessionUsage() {
        val sessionUsage =
            BetaManagedAgentsSessionUsageEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .usage(
                    BetaManagedAgentsSessionUsageSnapshot.builder()
                        .activeSeconds(0.0)
                        .cacheCreation(
                            BetaManagedAgentsCacheCreationUsage.builder()
                                .ephemeral1hInputTokens(0L)
                                .ephemeral5mInputTokens(0L)
                                .build()
                        )
                        .cacheReadInputTokens(0L)
                        .inputTokens(0L)
                        .listCost(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                        .outputTokens(0L)
                        .serverToolUse(
                            BetaManagedAgentsServerToolUsage.builder()
                                .webFetchRequests(0)
                                .webSearchRequests(3)
                                .build()
                        )
                        .build()
                )
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionUsage(sessionUsage)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("sessionUsage" to Optional.of(sessionUsage)))
    }

    @Test
    fun ofSessionUsageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofSessionUsage(
                BetaManagedAgentsSessionUsageEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .usage(
                        BetaManagedAgentsSessionUsageSnapshot.builder()
                            .activeSeconds(0.0)
                            .cacheCreation(
                                BetaManagedAgentsCacheCreationUsage.builder()
                                    .ephemeral1hInputTokens(0L)
                                    .ephemeral5mInputTokens(0L)
                                    .build()
                            )
                            .cacheReadInputTokens(0L)
                            .inputTokens(0L)
                            .listCost(
                                BetaMonetaryAmount.builder()
                                    .amount("2500")
                                    .currency(BetaCurrency.USD)
                                    .build()
                            )
                            .outputTokens(0L)
                            .serverToolUse(
                                BetaManagedAgentsServerToolUsage.builder()
                                    .webFetchRequests(0)
                                    .webSearchRequests(3)
                                    .build()
                            )
                            .build()
                    )
                    .budget(
                        BetaManagedAgentsBudgetLimit.of(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentMcpSkillRead() {
        val agentMcpSkillRead =
            BetaManagedAgentsAgentMcpSkillReadEvent.builder()
                .id("id")
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .mcpServerName("mcp_server_name")
                .path("path")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .skillDescription("skill_description")
                .skillName("skill_name")
                .skillUri("skill_uri")
                .skillVersion("skill_version")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpSkillRead(agentMcpSkillRead)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentMcpSkillRead" to Optional.of(agentMcpSkillRead)))
    }

    @Test
    fun ofAgentMcpSkillReadRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpSkillRead(
                BetaManagedAgentsAgentMcpSkillReadEvent.builder()
                    .id("id")
                    .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                    .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                    .mcpServerName("mcp_server_name")
                    .path("path")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .skillDescription("skill_description")
                    .skillName("skill_name")
                    .skillUri("skill_uri")
                    .skillVersion("skill_version")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofAgentMcpSkillReadResult() {
        val agentMcpSkillReadResult =
            BetaManagedAgentsAgentMcpSkillReadResultEvent.builder()
                .id("id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpSkillReadResult(
                agentMcpSkillReadResult
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("agentMcpSkillReadResult" to Optional.of(agentMcpSkillReadResult)))
    }

    @Test
    fun ofAgentMcpSkillReadResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofAgentMcpSkillReadResult(
                BetaManagedAgentsAgentMcpSkillReadResultEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .mcpSkillReadId("mcp_skill_read_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofUserMcpSkillConfirmation() {
        val userMcpSkillConfirmation =
            BetaManagedAgentsUserMcpSkillConfirmationEvent.builder()
                .id("id")
                .decision(BetaManagedAgentsMcpSkillDecisionAllow.builder().build())
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserMcpSkillConfirmation(
                userMcpSkillConfirmation
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("userMcpSkillConfirmation" to Optional.of(userMcpSkillConfirmation)))
    }

    @Test
    fun ofUserMcpSkillConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofUserMcpSkillConfirmation(
                BetaManagedAgentsUserMcpSkillConfirmationEvent.builder()
                    .id("id")
                    .decision(BetaManagedAgentsMcpSkillDecisionAllow.builder().build())
                    .mcpSkillReadId("mcp_skill_read_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunCreated() {
        val workflowRunCreated =
            BetaManagedAgentsWorkflowRunCreatedEvent.builder()
                .id("sevt_01JQ8Z6X8K2N4V7T9B3C5D1E")
                .description("Reads each vendor's pricing page and tabulates the plans.")
                .name("Compare the vendors")
                .addPhase(
                    BetaManagedAgentsWorkflowRunPhase.builder()
                        .id("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                        .description(null)
                        .name("Collect the sources")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2026-10-01T18:02:11.412Z"))
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunCreated(workflowRunCreated)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunCreated" to Optional.of(workflowRunCreated)))
    }

    @Test
    fun ofWorkflowRunCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunCreated(
                BetaManagedAgentsWorkflowRunCreatedEvent.builder()
                    .id("sevt_01JQ8Z6X8K2N4V7T9B3C5D1E")
                    .description("Reads each vendor's pricing page and tabulates the plans.")
                    .name("Compare the vendors")
                    .addPhase(
                        BetaManagedAgentsWorkflowRunPhase.builder()
                            .id("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                            .description(null)
                            .name("Collect the sources")
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:02:11.412Z"))
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunStatusEnded() {
        val workflowRunStatusEnded =
            BetaManagedAgentsWorkflowRunStatusEndedEvent.builder()
                .id("sevt_01JQ8ZC1V5B7N9M1K3J5H7GA")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:05:02.337Z"))
                .result(BetaManagedAgentsWorkflowRunResultCompleted.builder().build())
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusEnded(
                workflowRunStatusEnded
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunStatusEnded" to Optional.of(workflowRunStatusEnded)))
    }

    @Test
    fun ofWorkflowRunStatusEndedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusEnded(
                BetaManagedAgentsWorkflowRunStatusEndedEvent.builder()
                    .id("sevt_01JQ8ZC1V5B7N9M1K3J5H7GA")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:05:02.337Z"))
                    .result(BetaManagedAgentsWorkflowRunResultCompleted.builder().build())
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunPhaseStarted() {
        val workflowRunPhaseStarted =
            BetaManagedAgentsWorkflowRunPhaseStartedEvent.builder()
                .id("sevt_01JQ8Z7M3P5R7T9V1X3Z5B7D")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:02:14.020Z"))
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .workflowRunPhaseId("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunPhaseStarted(
                workflowRunPhaseStarted
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunPhaseStarted" to Optional.of(workflowRunPhaseStarted)))
    }

    @Test
    fun ofWorkflowRunPhaseStartedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunPhaseStarted(
                BetaManagedAgentsWorkflowRunPhaseStartedEvent.builder()
                    .id("sevt_01JQ8Z7M3P5R7T9V1X3Z5B7D")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:02:14.020Z"))
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .workflowRunPhaseId("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunPhaseEnded() {
        val workflowRunPhaseEnded =
            BetaManagedAgentsWorkflowRunPhaseEndedEvent.builder()
                .id("sevt_01JQ8ZB9W2Y4A6C8E1G2J4L6")
                .phaseStartedId("sevt_01JQ8Z7M3P5R7T9V1X3Z5B7D")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:04:47.905Z"))
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .workflowRunPhaseId("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunPhaseEnded(
                workflowRunPhaseEnded
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunPhaseEnded" to Optional.of(workflowRunPhaseEnded)))
    }

    @Test
    fun ofWorkflowRunPhaseEndedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunPhaseEnded(
                BetaManagedAgentsWorkflowRunPhaseEndedEvent.builder()
                    .id("sevt_01JQ8ZB9W2Y4A6C8E1G2J4L6")
                    .phaseStartedId("sevt_01JQ8Z7M3P5R7T9V1X3Z5B7D")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:04:47.905Z"))
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .workflowRunPhaseId("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunStatusRunning() {
        val workflowRunStatusRunning =
            BetaManagedAgentsWorkflowRunStatusRunningEvent.builder()
                .id("sevt_01JQ8Z6Y1M3P5R7T9V1X3Z5B")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:02:11.430Z"))
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusRunning(
                workflowRunStatusRunning
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunStatusRunning" to Optional.of(workflowRunStatusRunning)))
    }

    @Test
    fun ofWorkflowRunStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusRunning(
                BetaManagedAgentsWorkflowRunStatusRunningEvent.builder()
                    .id("sevt_01JQ8Z6Y1M3P5R7T9V1X3Z5B")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:02:11.430Z"))
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunStatusIdle() {
        val workflowRunStatusIdle =
            BetaManagedAgentsWorkflowRunStatusIdleEvent.builder()
                .id("sevt_01JQ8Z9A4C6E8G1J2L4N6Q8S")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:03:20.118Z"))
                .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusIdle(
                workflowRunStatusIdle
            )

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunStatusIdle" to Optional.of(workflowRunStatusIdle)))
    }

    @Test
    fun ofWorkflowRunStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunStatusIdle(
                BetaManagedAgentsWorkflowRunStatusIdleEvent.builder()
                    .id("sevt_01JQ8Z9A4C6E8G1J2L4N6Q8S")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:03:20.118Z"))
                    .workflowRunId("wrun_011CZm3vQ8pKx2Lr7Nq9TbYd")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun ofWorkflowRunError() {
        val workflowRunError =
            BetaManagedAgentsWorkflowRunErrorEvent.builder()
                .id("sevt_01JQ8ZB7T3X5Z7C9E1G3J5L7")
                .programError("The workflow run's plan failed.")
                .processedAt(OffsetDateTime.parse("2026-10-01T18:05:02.301Z"))
                .workflowRunId("wrun_011CZm5tR2nHw6Jc9Ys4PdKf")
                .build()

        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunError(workflowRunError)

        assertThat(presentVariants(betaManagedAgentsStreamSessionThreadEvents))
            .isEqualTo(mapOf("workflowRunError" to Optional.of(workflowRunError)))
    }

    @Test
    fun ofWorkflowRunErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamSessionThreadEvents =
            BetaManagedAgentsStreamSessionThreadEvents.ofWorkflowRunError(
                BetaManagedAgentsWorkflowRunErrorEvent.builder()
                    .id("sevt_01JQ8ZB7T3X5Z7C9E1G3J5L7")
                    .programError("The workflow run's plan failed.")
                    .processedAt(OffsetDateTime.parse("2026-10-01T18:05:02.301Z"))
                    .workflowRunId("wrun_011CZm5tR2nHw6Jc9Ys4PdKf")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamSessionThreadEvents),
                jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamSessionThreadEvents)
            .isEqualTo(betaManagedAgentsStreamSessionThreadEvents)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsStreamSessionThreadEvents =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to "sevt_011CZkZGPp1iBcp4kaQSihUm",
                            "processed_at" to "2026-03-15T10:00:00Z",
                            "session_thread_id" to "session_thread_id",
                            "tool_use_id" to "tool_use_id",
                            "is_error" to true,
                            "name" to "name",
                            "evaluated_permission" to "allow",
                            "evaluation" to mapOf("type" to "always_allow"),
                            "mcp_server_name" to "mcp_server_name",
                            "stop_details" to
                                mapOf(
                                    "category" to "cyber",
                                    "explanation" to "explanation",
                                    "type" to "refusal",
                                ),
                            "agent_name" to "Researcher",
                            "workflow_run_id" to null,
                            "iteration" to 0,
                            "outcome_id" to "outc_011CZkZRSw2kEfs6ncTVmjxP",
                            "description" to "Produce a 2-page summary as summary.md",
                            "budget" to
                                mapOf(
                                    "max_list_cost" to
                                        mapOf("amount" to "2500", "currency" to "USD"),
                                    "type" to "limit",
                                ),
                            "mcp_skill_read_id" to "mcp_skill_read_id",
                            "workflow_run_phase_id" to "wrph_011CZm4Kq7RtY2Wn8Vx3LbHd",
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsStreamSessionThreadEvents.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsStreamSessionThreadEvents.id())
            .contains("sevt_011CZkZGPp1iBcp4kaQSihUm")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.processedAt())
            .contains(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsStreamSessionThreadEvents.sessionThreadId())
            .contains("session_thread_id")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.toolUseId()).contains("tool_use_id")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.isError()).contains(true)
        assertThat(betaManagedAgentsStreamSessionThreadEvents.name()).contains("name")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.evaluatedPermission())
            .contains(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
        assertThat(betaManagedAgentsStreamSessionThreadEvents.evaluation())
            .contains(
                BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(
                    BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build()
                )
            )
        assertThat(betaManagedAgentsStreamSessionThreadEvents.mcpServerName())
            .contains("mcp_server_name")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.stopDetails())
            .contains(
                BetaManagedAgentsSessionRefusalStopDetails.builder()
                    .category(BetaManagedAgentsSessionRefusalStopDetails.Category.CYBER)
                    .explanation("explanation")
                    .build()
            )
        assertThat(betaManagedAgentsStreamSessionThreadEvents.agentName()).contains("Researcher")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.workflowRunId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.iteration()).contains(0)
        assertThat(betaManagedAgentsStreamSessionThreadEvents.outcomeId())
            .contains("outc_011CZkZRSw2kEfs6ncTVmjxP")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.description())
            .contains("Produce a 2-page summary as summary.md")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(betaManagedAgentsStreamSessionThreadEvents.mcpSkillReadId())
            .contains("mcp_skill_read_id")
        assertThat(betaManagedAgentsStreamSessionThreadEvents.workflowRunPhaseId())
            .contains("wrph_011CZm4Kq7RtY2Wn8Vx3LbHd")

        val mismatchedBetaManagedAgentsStreamSessionThreadEvents =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to listOf("invalid"),
                            "processed_at" to listOf("invalid"),
                            "session_thread_id" to listOf("invalid"),
                            "tool_use_id" to listOf("invalid"),
                            "is_error" to listOf("invalid"),
                            "name" to listOf("invalid"),
                            "mcp_server_name" to listOf("invalid"),
                            "stop_details" to listOf("invalid"),
                            "agent_name" to listOf("invalid"),
                            "workflow_run_id" to listOf("invalid"),
                            "iteration" to listOf("invalid"),
                            "outcome_id" to listOf("invalid"),
                            "description" to listOf("invalid"),
                            "budget" to listOf("invalid"),
                            "mcp_skill_read_id" to listOf("invalid"),
                            "workflow_run_phase_id" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
                )

        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.id()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.processedAt()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.sessionThreadId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.toolUseId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.isError()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.name()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.mcpServerName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.stopDetails()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.agentName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.workflowRunId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.iteration()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.outcomeId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.description()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.budget()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.mcpSkillReadId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamSessionThreadEvents.workflowRunPhaseId())
            .isEmpty
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaManagedAgentsStreamSessionThreadEvents =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsStreamSessionThreadEvents>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsStreamSessionThreadEvents.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsStreamSessionThreadEvents.id()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.processedAt()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.sessionThreadId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.toolUseId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.isError()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.name()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.evaluatedPermission()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.evaluation()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.mcpServerName()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.stopDetails()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.agentName()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.workflowRunId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.iteration()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.outcomeId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.description()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.budget()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.mcpSkillReadId()).isEmpty
        assertThat(betaManagedAgentsStreamSessionThreadEvents.workflowRunPhaseId()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsStreamSessionThreadEvents: BetaManagedAgentsStreamSessionThreadEvents
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsStreamSessionThreadEvents.userMessage(),
                "userInterrupt" to betaManagedAgentsStreamSessionThreadEvents.userInterrupt(),
                "userToolConfirmation" to
                    betaManagedAgentsStreamSessionThreadEvents.userToolConfirmation(),
                "userCustomToolResult" to
                    betaManagedAgentsStreamSessionThreadEvents.userCustomToolResult(),
                "agentCustomToolUse" to
                    betaManagedAgentsStreamSessionThreadEvents.agentCustomToolUse(),
                "agentMessage" to betaManagedAgentsStreamSessionThreadEvents.agentMessage(),
                "agentThinking" to betaManagedAgentsStreamSessionThreadEvents.agentThinking(),
                "agentMcpToolUse" to betaManagedAgentsStreamSessionThreadEvents.agentMcpToolUse(),
                "agentMcpToolResult" to
                    betaManagedAgentsStreamSessionThreadEvents.agentMcpToolResult(),
                "agentToolUse" to betaManagedAgentsStreamSessionThreadEvents.agentToolUse(),
                "agentToolResult" to betaManagedAgentsStreamSessionThreadEvents.agentToolResult(),
                "agentThreadMessageReceived" to
                    betaManagedAgentsStreamSessionThreadEvents.agentThreadMessageReceived(),
                "agentThreadMessageSent" to
                    betaManagedAgentsStreamSessionThreadEvents.agentThreadMessageSent(),
                "agentThreadContextCompacted" to
                    betaManagedAgentsStreamSessionThreadEvents.agentThreadContextCompacted(),
                "sessionError" to betaManagedAgentsStreamSessionThreadEvents.sessionError(),
                "sessionStatusRescheduled" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionStatusRescheduled(),
                "sessionStatusRunning" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionStatusRunning(),
                "sessionStatusIdle" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionStatusIdle(),
                "sessionStatusTerminated" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionStatusTerminated(),
                "sessionThreadCreated" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionThreadCreated(),
                "spanOutcomeEvaluationStart" to
                    betaManagedAgentsStreamSessionThreadEvents.spanOutcomeEvaluationStart(),
                "spanOutcomeEvaluationEnd" to
                    betaManagedAgentsStreamSessionThreadEvents.spanOutcomeEvaluationEnd(),
                "spanModelRequestStart" to
                    betaManagedAgentsStreamSessionThreadEvents.spanModelRequestStart(),
                "spanModelRequestEnd" to
                    betaManagedAgentsStreamSessionThreadEvents.spanModelRequestEnd(),
                "spanOutcomeEvaluationOngoing" to
                    betaManagedAgentsStreamSessionThreadEvents.spanOutcomeEvaluationOngoing(),
                "userDefineOutcome" to
                    betaManagedAgentsStreamSessionThreadEvents.userDefineOutcome(),
                "sessionDeleted" to betaManagedAgentsStreamSessionThreadEvents.sessionDeleted(),
                "sessionThreadStatusRunning" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionThreadStatusRunning(),
                "sessionThreadStatusIdle" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionThreadStatusIdle(),
                "sessionThreadStatusTerminated" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionThreadStatusTerminated(),
                "userToolResult" to betaManagedAgentsStreamSessionThreadEvents.userToolResult(),
                "sessionThreadStatusRescheduled" to
                    betaManagedAgentsStreamSessionThreadEvents.sessionThreadStatusRescheduled(),
                "sessionUpdated" to betaManagedAgentsStreamSessionThreadEvents.sessionUpdated(),
                "eventStart" to betaManagedAgentsStreamSessionThreadEvents.eventStart(),
                "eventDelta" to betaManagedAgentsStreamSessionThreadEvents.eventDelta(),
                "systemMessage" to betaManagedAgentsStreamSessionThreadEvents.systemMessage(),
                "sessionUsage" to betaManagedAgentsStreamSessionThreadEvents.sessionUsage(),
                "agentMcpSkillRead" to
                    betaManagedAgentsStreamSessionThreadEvents.agentMcpSkillRead(),
                "agentMcpSkillReadResult" to
                    betaManagedAgentsStreamSessionThreadEvents.agentMcpSkillReadResult(),
                "userMcpSkillConfirmation" to
                    betaManagedAgentsStreamSessionThreadEvents.userMcpSkillConfirmation(),
                "workflowRunCreated" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunCreated(),
                "workflowRunStatusEnded" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunStatusEnded(),
                "workflowRunPhaseStarted" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunPhaseStarted(),
                "workflowRunPhaseEnded" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunPhaseEnded(),
                "workflowRunStatusRunning" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunStatusRunning(),
                "workflowRunStatusIdle" to
                    betaManagedAgentsStreamSessionThreadEvents.workflowRunStatusIdle(),
                "workflowRunError" to betaManagedAgentsStreamSessionThreadEvents.workflowRunError(),
            )
            .filterValues { it.isPresent }
}
