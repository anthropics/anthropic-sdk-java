package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServer
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionAgent
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionRosterEntry
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionThreadAgent
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionUpdatedEvent
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSystemMessageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsCacheCreationUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsServerToolUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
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
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolEvaluationAlwaysAllow
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsAgentToolUseEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusExhausted
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionDeletedEvent
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSessionEndTurn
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
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsToolUseLimitReachedError
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionEventTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaManagedAgentsBedrockUserMessageEvent.builder()
                .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                .addTextContent("Summarize claim 2291.")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserMessage(
                BetaManagedAgentsBedrockUserMessageEvent.builder()
                    .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                    .addTextContent("Summarize claim 2291.")
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofUserInterrupt() {
        val userInterrupt =
            BetaManagedAgentsBedrockUserInterruptEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserInterrupt(userInterrupt)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userInterrupt" to Optional.of(userInterrupt)))
    }

    @Test
    fun ofUserInterruptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserInterrupt(
                BetaManagedAgentsBedrockUserInterruptEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofUserToolConfirmation() {
        val userToolConfirmation =
            BetaManagedAgentsBedrockUserToolConfirmationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .result(BetaManagedAgentsBedrockUserToolConfirmationEvent.Result.ALLOW)
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .toolUseId("sevt_c")
                .denyMessage("deny_message")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserToolConfirmation(userToolConfirmation)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userToolConfirmation" to Optional.of(userToolConfirmation)))
    }

    @Test
    fun ofUserToolConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserToolConfirmation(
                BetaManagedAgentsBedrockUserToolConfirmationEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .result(BetaManagedAgentsBedrockUserToolConfirmationEvent.Result.ALLOW)
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .toolUseId("sevt_c")
                    .denyMessage("deny_message")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofUserCustomToolResult() {
        val userCustomToolResult =
            BetaManagedAgentsBedrockUserCustomToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .customToolUseId("custom_tool_use_id")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserCustomToolResult(userCustomToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userCustomToolResult" to Optional.of(userCustomToolResult)))
    }

    @Test
    fun ofUserCustomToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserCustomToolResult(
                BetaManagedAgentsBedrockUserCustomToolResultEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .customToolUseId("custom_tool_use_id")
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofUserDefineOutcome() {
        val userDefineOutcome =
            BetaManagedAgentsBedrockUserDefineOutcomeEvent.builder()
                .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                .description("Produce a 2-page summary as summary.md")
                .maxIterations(3)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .textRubric("Must cover all five sections; cite sources inline.")
                .sentBy(null)
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserDefineOutcome(userDefineOutcome)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userDefineOutcome" to Optional.of(userDefineOutcome)))
    }

    @Test
    fun ofUserDefineOutcomeRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserDefineOutcome(
                BetaManagedAgentsBedrockUserDefineOutcomeEvent.builder()
                    .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                    .description("Produce a 2-page summary as summary.md")
                    .maxIterations(3)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .textRubric("Must cover all five sections; cite sources inline.")
                    .sentBy(null)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserToolResult(userToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("userToolResult" to Optional.of(userToolResult)))
    }

    @Test
    fun ofUserToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserToolResult(
                BetaManagedAgentsUserToolResultEvent.builder()
                    .id("id")
                    .toolUseId("tool_use_id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSystemMessage() {
        val systemMessage =
            BetaManagedAgentsBedrockSystemMessageEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSystemMessage(systemMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("systemMessage" to Optional.of(systemMessage)))
    }

    @Test
    fun ofSystemMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSystemMessage(
                BetaManagedAgentsBedrockSystemMessageEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentCustomToolUse(agentCustomToolUse)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentCustomToolUse" to Optional.of(agentCustomToolUse)))
    }

    @Test
    fun ofAgentCustomToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentCustomToolUse(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentMessage() {
        val agentMessage =
            BetaManagedAgentsAgentMessageEvent.builder()
                .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                .addTextContent("Let me look up order #1234 for you.")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMessage(agentMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentMessage" to Optional.of(agentMessage)))
    }

    @Test
    fun ofAgentMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMessage(
                BetaManagedAgentsAgentMessageEvent.builder()
                    .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                    .addTextContent("Let me look up order #1234 for you.")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentThinking() {
        val agentThinking =
            BetaManagedAgentsAgentThinkingEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThinking(agentThinking)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentThinking" to Optional.of(agentThinking)))
    }

    @Test
    fun ofAgentThinkingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThinking(
                BetaManagedAgentsAgentThinkingEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolUse(agentMcpToolUse)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentMcpToolUse" to Optional.of(agentMcpToolUse)))
    }

    @Test
    fun ofAgentMcpToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolUse(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentMcpToolResult() {
        val agentMcpToolResult =
            BetaManagedAgentsBedrockAgentMcpToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolResult(agentMcpToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentMcpToolResult" to Optional.of(agentMcpToolResult)))
    }

    @Test
    fun ofAgentMcpToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpToolResult(
                BetaManagedAgentsBedrockAgentMcpToolResultEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentToolUse(agentToolUse)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentToolUse" to Optional.of(agentToolUse)))
    }

    @Test
    fun ofAgentToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentToolUse(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentToolResult() {
        val agentToolResult =
            BetaManagedAgentsBedrockAgentToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentToolResult(agentToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentToolResult" to Optional.of(agentToolResult)))
    }

    @Test
    fun ofAgentToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentToolResult(
                BetaManagedAgentsBedrockAgentToolResultEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageReceived(
                agentThreadMessageReceived
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("agentThreadMessageReceived" to Optional.of(agentThreadMessageReceived))
            )
    }

    @Test
    fun ofAgentThreadMessageReceivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageReceived(
                BetaManagedAgentsAgentThreadMessageReceivedEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .fromSessionThreadId("from_session_thread_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .fromAgentName("from_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageSent(agentThreadMessageSent)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentThreadMessageSent" to Optional.of(agentThreadMessageSent)))
    }

    @Test
    fun ofAgentThreadMessageSentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadMessageSent(
                BetaManagedAgentsAgentThreadMessageSentEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toSessionThreadId("to_session_thread_id")
                    .toAgentName("to_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentThreadContextCompacted() {
        val agentThreadContextCompacted =
            BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadContextCompacted(
                agentThreadContextCompacted
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("agentThreadContextCompacted" to Optional.of(agentThreadContextCompacted))
            )
    }

    @Test
    fun ofAgentThreadContextCompactedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentThreadContextCompacted(
                BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionError() {
        val sessionError =
            BetaManagedAgentsBedrockSessionErrorEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionError(sessionError)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionError" to Optional.of(sessionError)))
    }

    @Test
    fun ofSessionErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionError(
                BetaManagedAgentsBedrockSessionErrorEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionStatusRescheduled() {
        val sessionStatusRescheduled =
            BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRescheduled(
                sessionStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionStatusRescheduled" to Optional.of(sessionStatusRescheduled)))
    }

    @Test
    fun ofSessionStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRescheduled(
                BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionStatusRunning() {
        val sessionStatusRunning =
            BetaManagedAgentsSessionStatusRunningEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRunning(sessionStatusRunning)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionStatusRunning" to Optional.of(sessionStatusRunning)))
    }

    @Test
    fun ofSessionStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusRunning(
                BetaManagedAgentsSessionStatusRunningEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusIdle(sessionStatusIdle)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionStatusIdle" to Optional.of(sessionStatusIdle)))
    }

    @Test
    fun ofSessionStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusIdle(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionStatusTerminated() {
        val sessionStatusTerminated =
            BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusTerminated(sessionStatusTerminated)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionStatusTerminated" to Optional.of(sessionStatusTerminated)))
    }

    @Test
    fun ofSessionStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionStatusTerminated(
                BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadCreated(sessionThreadCreated)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionThreadCreated" to Optional.of(sessionThreadCreated)))
    }

    @Test
    fun ofSessionThreadCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadCreated(
                BetaManagedAgentsSessionThreadCreatedEvent.builder()
                    .id("sevt_011CZkZWXb7pJkx1shYaqoCu")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .workflowRunId(null)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRunning(
                sessionThreadStatusRunning
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("sessionThreadStatusRunning" to Optional.of(sessionThreadStatusRunning))
            )
    }

    @Test
    fun ofSessionThreadStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRunning(
                BetaManagedAgentsSessionThreadStatusRunningEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusIdle(sessionThreadStatusIdle)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionThreadStatusIdle" to Optional.of(sessionThreadStatusIdle)))
    }

    @Test
    fun ofSessionThreadStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusIdle(
                BetaManagedAgentsSessionThreadStatusIdleEvent.builder()
                    .id("sevt_011CZkZXYc8qKmy2tiZbrpDv")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .stopDetails(null)
                    .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusTerminated(
                sessionThreadStatusTerminated
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("sessionThreadStatusTerminated" to Optional.of(sessionThreadStatusTerminated))
            )
    }

    @Test
    fun ofSessionThreadStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusTerminated(
                BetaManagedAgentsSessionThreadStatusTerminatedEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRescheduled(
                sessionThreadStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf(
                    "sessionThreadStatusRescheduled" to Optional.of(sessionThreadStatusRescheduled)
                )
            )
    }

    @Test
    fun ofSessionThreadStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionThreadStatusRescheduled(
                BetaManagedAgentsSessionThreadStatusRescheduledEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionUpdated() {
        val sessionUpdated =
            BetaManagedAgentsBedrockSessionUpdatedEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .agent(
                    BetaManagedAgentsBedrockSessionAgent.builder()
                        .id("id")
                        .description("description")
                        .addMcpServer(
                            BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                                .gatewayArn(
                                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                                )
                                .name("example-mcp")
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
                        .coordinatorMultiagent(
                            listOf(
                                BetaManagedAgentsBedrockSessionRosterEntry.ofAgent(
                                    BetaManagedAgentsBedrockSessionThreadAgent.builder()
                                        .id("id")
                                        .description("description")
                                        .addMcpServer(
                                            BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                                                .gatewayArn(
                                                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                                                )
                                                .name("example-mcp")
                                                .build()
                                        )
                                        .model(
                                            BetaManagedAgentsModelConfig.builder()
                                                .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                                                .effort(
                                                    BetaManagedAgentsEffortLow.builder().build()
                                                )
                                                .inferenceGeo("inference_geo")
                                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                                .build()
                                        )
                                        .name("name")
                                        .addSandboxPathSkill("/workspace/skills")
                                        .system("system")
                                        .addTool(
                                            BetaManagedAgentsAgentToolset20260401.builder()
                                                .addConfig(
                                                    BetaManagedAgentsBashToolConfig.builder()
                                                        .enabled(true)
                                                        .permissionPolicy(
                                                            BetaManagedAgentsAlwaysAllowPolicy
                                                                .builder()
                                                                .build()
                                                        )
                                                        .build()
                                                )
                                                .defaultConfig(
                                                    BetaManagedAgentsAgentToolsetDefaultConfig
                                                        .builder()
                                                        .enabled(true)
                                                        .permissionPolicy(
                                                            BetaManagedAgentsAlwaysAllowPolicy
                                                                .builder()
                                                                .build()
                                                        )
                                                        .build()
                                                )
                                                .build()
                                        )
                                        .version(0)
                                        .build()
                                )
                            )
                        )
                        .name("name")
                        .addSandboxPathSkill("/workspace/skills")
                        .system("system")
                        .addTool(
                            BetaManagedAgentsAgentToolset20260401.builder()
                                .addConfig(
                                    BetaManagedAgentsBashToolConfig.builder()
                                        .enabled(true)
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .defaultConfig(
                                    BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                        .enabled(true)
                                        .permissionPolicy(
                                            BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                        )
                                        .build()
                                )
                                .build()
                        )
                        .version(0)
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
                    BetaManagedAgentsBedrockSessionUpdatedEvent.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .title("title")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionUpdated(sessionUpdated)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionUpdated" to Optional.of(sessionUpdated)))
    }

    @Test
    fun ofSessionUpdatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionUpdated(
                BetaManagedAgentsBedrockSessionUpdatedEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .agent(
                        BetaManagedAgentsBedrockSessionAgent.builder()
                            .id("id")
                            .description("description")
                            .addMcpServer(
                                BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                                    .gatewayArn(
                                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                                    )
                                    .name("example-mcp")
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
                            .coordinatorMultiagent(
                                listOf(
                                    BetaManagedAgentsBedrockSessionRosterEntry.ofAgent(
                                        BetaManagedAgentsBedrockSessionThreadAgent.builder()
                                            .id("id")
                                            .description("description")
                                            .addMcpServer(
                                                BetaManagedAgentsAwsAgentCoreGatewayMcpServer
                                                    .builder()
                                                    .gatewayArn(
                                                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                                                    )
                                                    .name("example-mcp")
                                                    .build()
                                            )
                                            .model(
                                                BetaManagedAgentsModelConfig.builder()
                                                    .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                                                    .effort(
                                                        BetaManagedAgentsEffortLow.builder().build()
                                                    )
                                                    .inferenceGeo("inference_geo")
                                                    .speed(
                                                        BetaManagedAgentsModelConfig.Speed.STANDARD
                                                    )
                                                    .build()
                                            )
                                            .name("name")
                                            .addSandboxPathSkill("/workspace/skills")
                                            .system("system")
                                            .addTool(
                                                BetaManagedAgentsAgentToolset20260401.builder()
                                                    .addConfig(
                                                        BetaManagedAgentsBashToolConfig.builder()
                                                            .enabled(true)
                                                            .permissionPolicy(
                                                                BetaManagedAgentsAlwaysAllowPolicy
                                                                    .builder()
                                                                    .build()
                                                            )
                                                            .build()
                                                    )
                                                    .defaultConfig(
                                                        BetaManagedAgentsAgentToolsetDefaultConfig
                                                            .builder()
                                                            .enabled(true)
                                                            .permissionPolicy(
                                                                BetaManagedAgentsAlwaysAllowPolicy
                                                                    .builder()
                                                                    .build()
                                                            )
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .version(0)
                                            .build()
                                    )
                                )
                            )
                            .name("name")
                            .addSandboxPathSkill("/workspace/skills")
                            .system("system")
                            .addTool(
                                BetaManagedAgentsAgentToolset20260401.builder()
                                    .addConfig(
                                        BetaManagedAgentsBashToolConfig.builder()
                                            .enabled(true)
                                            .permissionPolicy(
                                                BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                            )
                                            .build()
                                    )
                                    .defaultConfig(
                                        BetaManagedAgentsAgentToolsetDefaultConfig.builder()
                                            .enabled(true)
                                            .permissionPolicy(
                                                BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                            )
                                            .build()
                                    )
                                    .build()
                            )
                            .version(0)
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
                        BetaManagedAgentsBedrockSessionUpdatedEvent.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .title("title")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSessionDeleted() {
        val sessionDeleted =
            BetaManagedAgentsSessionDeletedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionDeleted(sessionDeleted)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionDeleted" to Optional.of(sessionDeleted)))
    }

    @Test
    fun ofSessionDeletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionDeleted(
                BetaManagedAgentsSessionDeletedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionUsage(sessionUsage)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("sessionUsage" to Optional.of(sessionUsage)))
    }

    @Test
    fun ofSessionUsageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSessionUsage(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofAgentMcpElicitation() {
        val agentMcpElicitation =
            BetaManagedAgentsBedrockAgentMcpElicitationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpServerName("mcp_server_name")
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .request(
                    BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                        .message("message")
                        .url("url")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpElicitation(agentMcpElicitation)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("agentMcpElicitation" to Optional.of(agentMcpElicitation)))
    }

    @Test
    fun ofAgentMcpElicitationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofAgentMcpElicitation(
                BetaManagedAgentsBedrockAgentMcpElicitationEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .mcpServerName("mcp_server_name")
                    .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .request(
                        BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                            .message("message")
                            .url("url")
                            .build()
                    )
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofUserMcpElicitationResponse() {
        val userMcpElicitationResponse =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpElicitationId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserMcpElicitationResponse(
                userMcpElicitationResponse
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("userMcpElicitationResponse" to Optional.of(userMcpElicitationResponse))
            )
    }

    @Test
    fun ofUserMcpElicitationResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofUserMcpElicitationResponse(
                BetaManagedAgentsBedrockUserMcpElicitationResponseEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .mcpElicitationId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun ofSpanModelRequestStart() {
        val spanModelRequestStart =
            BetaManagedAgentsSpanModelRequestStartEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestStart(spanModelRequestStart)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("spanModelRequestStart" to Optional.of(spanModelRequestStart)))
    }

    @Test
    fun ofSpanModelRequestStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestStart(
                BetaManagedAgentsSpanModelRequestStartEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestEnd(spanModelRequestEnd)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("spanModelRequestEnd" to Optional.of(spanModelRequestEnd)))
    }

    @Test
    fun ofSpanModelRequestEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanModelRequestEnd(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationStart(
                spanOutcomeEvaluationStart
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationStart" to Optional.of(spanOutcomeEvaluationStart))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationStart(
                BetaManagedAgentsSpanOutcomeEvaluationStartEvent.builder()
                    .id("sevt_011CZkZTUy4mGhu8peVXnmzr")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationOngoing(
                spanOutcomeEvaluationOngoing
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationOngoing" to Optional.of(spanOutcomeEvaluationOngoing))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationOngoingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationOngoing(
                BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent.builder()
                    .id("sevt_011CZkZbCG2uPpc6xmDfvTzh")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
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

        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationEnd(
                spanOutcomeEvaluationEnd
            )

        assertThat(presentVariants(betaManagedAgentsBedrockSessionEvent))
            .isEqualTo(mapOf("spanOutcomeEvaluationEnd" to Optional.of(spanOutcomeEvaluationEnd)))
    }

    @Test
    fun ofSpanOutcomeEvaluationEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionEvent =
            BetaManagedAgentsBedrockSessionEvent.ofSpanOutcomeEvaluationEnd(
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

        val roundtrippedBetaManagedAgentsBedrockSessionEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionEvent)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsBedrockSessionEvent =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to "sevt_011CZkZGPp1iBcp4kaQSihUm",
                            "sent_by" to
                                mapOf(
                                    "arn" to "arn:aws:iam::111122223333:role/ExampleRole",
                                    "role_id" to "AROAEXAMPLEID",
                                    "type" to "role_actor",
                                ),
                            "processed_at" to "2026-03-15T10:00:00Z",
                            "session_thread_id" to "sthr_012LX7dNApLCnCkFdLAa4pCh",
                            "tool_use_id" to "sevt_c",
                            "is_error" to true,
                            "outcome_id" to "outc_011CZkZRSw2kEfs6ncTVmjxP",
                            "name" to "name",
                            "evaluated_permission" to "allow",
                            "evaluation" to mapOf("type" to "always_allow"),
                            "mcp_server_name" to "mcp_server_name",
                            "mcp_tool_use_id" to "sevt_012LX7dNApLCnCkFdLAa4pCh",
                            "stop_details" to
                                mapOf(
                                    "category" to "cyber",
                                    "explanation" to "explanation",
                                    "type" to "refusal",
                                ),
                            "agent_name" to "Researcher",
                            "budget" to
                                mapOf(
                                    "max_list_cost" to
                                        mapOf("amount" to "2500", "currency" to "USD"),
                                    "type" to "limit",
                                ),
                            "iteration" to 0,
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionEvent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockSessionEvent.id())
            .isEqualTo("sevt_011CZkZGPp1iBcp4kaQSihUm")
        assertThat(betaManagedAgentsBedrockSessionEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSessionEvent.processedAt())
            .contains(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockSessionEvent.toolUseId()).contains("sevt_c")
        assertThat(betaManagedAgentsBedrockSessionEvent.isError()).contains(true)
        assertThat(betaManagedAgentsBedrockSessionEvent.outcomeId())
            .contains("outc_011CZkZRSw2kEfs6ncTVmjxP")
        assertThat(betaManagedAgentsBedrockSessionEvent.name()).contains("name")
        assertThat(betaManagedAgentsBedrockSessionEvent.evaluatedPermission())
            .contains(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
        assertThat(betaManagedAgentsBedrockSessionEvent.evaluation())
            .contains(
                BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(
                    BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build()
                )
            )
        assertThat(betaManagedAgentsBedrockSessionEvent.mcpServerName()).contains("mcp_server_name")
        assertThat(betaManagedAgentsBedrockSessionEvent.mcpToolUseId())
            .contains("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockSessionEvent.stopDetails())
            .contains(
                BetaManagedAgentsSessionRefusalStopDetails.builder()
                    .category(BetaManagedAgentsSessionRefusalStopDetails.Category.CYBER)
                    .explanation("explanation")
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSessionEvent.agentName()).contains("Researcher")
        assertThat(betaManagedAgentsBedrockSessionEvent.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(betaManagedAgentsBedrockSessionEvent.iteration()).contains(0)

        val mismatchedBetaManagedAgentsBedrockSessionEvent =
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
                            "outcome_id" to listOf("invalid"),
                            "name" to listOf("invalid"),
                            "mcp_server_name" to listOf("invalid"),
                            "mcp_tool_use_id" to listOf("invalid"),
                            "stop_details" to listOf("invalid"),
                            "agent_name" to listOf("invalid"),
                            "budget" to listOf("invalid"),
                            "iteration" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
                )

        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockSessionEvent.id()
        }
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.processedAt()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.sessionThreadId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.toolUseId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.isError()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.outcomeId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.name()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.mcpServerName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.mcpToolUseId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.stopDetails()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.agentName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.budget()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockSessionEvent.iteration()).isEmpty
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
        val betaManagedAgentsBedrockSessionEvent =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionEvent>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionEvent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThrows<AnthropicInvalidDataException> { betaManagedAgentsBedrockSessionEvent.id() }
        assertThat(betaManagedAgentsBedrockSessionEvent.sentBy()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.processedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.sessionThreadId()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.toolUseId()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.isError()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.outcomeId()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.name()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.evaluatedPermission()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.evaluation()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.mcpServerName()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.mcpToolUseId()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.stopDetails()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.agentName()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.budget()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionEvent.iteration()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionEvent: BetaManagedAgentsBedrockSessionEvent
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsBedrockSessionEvent.userMessage(),
                "userInterrupt" to betaManagedAgentsBedrockSessionEvent.userInterrupt(),
                "userToolConfirmation" to
                    betaManagedAgentsBedrockSessionEvent.userToolConfirmation(),
                "userCustomToolResult" to
                    betaManagedAgentsBedrockSessionEvent.userCustomToolResult(),
                "userDefineOutcome" to betaManagedAgentsBedrockSessionEvent.userDefineOutcome(),
                "userToolResult" to betaManagedAgentsBedrockSessionEvent.userToolResult(),
                "systemMessage" to betaManagedAgentsBedrockSessionEvent.systemMessage(),
                "agentCustomToolUse" to betaManagedAgentsBedrockSessionEvent.agentCustomToolUse(),
                "agentMessage" to betaManagedAgentsBedrockSessionEvent.agentMessage(),
                "agentThinking" to betaManagedAgentsBedrockSessionEvent.agentThinking(),
                "agentMcpToolUse" to betaManagedAgentsBedrockSessionEvent.agentMcpToolUse(),
                "agentMcpToolResult" to betaManagedAgentsBedrockSessionEvent.agentMcpToolResult(),
                "agentToolUse" to betaManagedAgentsBedrockSessionEvent.agentToolUse(),
                "agentToolResult" to betaManagedAgentsBedrockSessionEvent.agentToolResult(),
                "agentThreadMessageReceived" to
                    betaManagedAgentsBedrockSessionEvent.agentThreadMessageReceived(),
                "agentThreadMessageSent" to
                    betaManagedAgentsBedrockSessionEvent.agentThreadMessageSent(),
                "agentThreadContextCompacted" to
                    betaManagedAgentsBedrockSessionEvent.agentThreadContextCompacted(),
                "sessionError" to betaManagedAgentsBedrockSessionEvent.sessionError(),
                "sessionStatusRescheduled" to
                    betaManagedAgentsBedrockSessionEvent.sessionStatusRescheduled(),
                "sessionStatusRunning" to
                    betaManagedAgentsBedrockSessionEvent.sessionStatusRunning(),
                "sessionStatusIdle" to betaManagedAgentsBedrockSessionEvent.sessionStatusIdle(),
                "sessionStatusTerminated" to
                    betaManagedAgentsBedrockSessionEvent.sessionStatusTerminated(),
                "sessionThreadCreated" to
                    betaManagedAgentsBedrockSessionEvent.sessionThreadCreated(),
                "sessionThreadStatusRunning" to
                    betaManagedAgentsBedrockSessionEvent.sessionThreadStatusRunning(),
                "sessionThreadStatusIdle" to
                    betaManagedAgentsBedrockSessionEvent.sessionThreadStatusIdle(),
                "sessionThreadStatusTerminated" to
                    betaManagedAgentsBedrockSessionEvent.sessionThreadStatusTerminated(),
                "sessionThreadStatusRescheduled" to
                    betaManagedAgentsBedrockSessionEvent.sessionThreadStatusRescheduled(),
                "sessionUpdated" to betaManagedAgentsBedrockSessionEvent.sessionUpdated(),
                "sessionDeleted" to betaManagedAgentsBedrockSessionEvent.sessionDeleted(),
                "sessionUsage" to betaManagedAgentsBedrockSessionEvent.sessionUsage(),
                "agentMcpElicitation" to betaManagedAgentsBedrockSessionEvent.agentMcpElicitation(),
                "userMcpElicitationResponse" to
                    betaManagedAgentsBedrockSessionEvent.userMcpElicitationResponse(),
                "spanModelRequestStart" to
                    betaManagedAgentsBedrockSessionEvent.spanModelRequestStart(),
                "spanModelRequestEnd" to betaManagedAgentsBedrockSessionEvent.spanModelRequestEnd(),
                "spanOutcomeEvaluationStart" to
                    betaManagedAgentsBedrockSessionEvent.spanOutcomeEvaluationStart(),
                "spanOutcomeEvaluationOngoing" to
                    betaManagedAgentsBedrockSessionEvent.spanOutcomeEvaluationOngoing(),
                "spanOutcomeEvaluationEnd" to
                    betaManagedAgentsBedrockSessionEvent.spanOutcomeEvaluationEnd(),
            )
            .filterValues { it.isPresent }
}
