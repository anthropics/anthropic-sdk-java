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
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaContent
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeltaEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsServerToolUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsStartEvent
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
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsToolUseLimitReachedError
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsStreamBedrockSessionEventsTest {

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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserMessage(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserInterrupt(userInterrupt)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userInterrupt" to Optional.of(userInterrupt)))
    }

    @Test
    fun ofUserInterruptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserInterrupt(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserToolConfirmation(userToolConfirmation)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userToolConfirmation" to Optional.of(userToolConfirmation)))
    }

    @Test
    fun ofUserToolConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserToolConfirmation(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserCustomToolResult(userCustomToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userCustomToolResult" to Optional.of(userCustomToolResult)))
    }

    @Test
    fun ofUserCustomToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserCustomToolResult(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserDefineOutcome(userDefineOutcome)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userDefineOutcome" to Optional.of(userDefineOutcome)))
    }

    @Test
    fun ofUserDefineOutcomeRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserDefineOutcome(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserToolResult(userToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("userToolResult" to Optional.of(userToolResult)))
    }

    @Test
    fun ofUserToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserToolResult(
                BetaManagedAgentsUserToolResultEvent.builder()
                    .id("id")
                    .toolUseId("tool_use_id")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSystemMessage(systemMessage)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("systemMessage" to Optional.of(systemMessage)))
    }

    @Test
    fun ofSystemMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSystemMessage(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentCustomToolUse(agentCustomToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentCustomToolUse" to Optional.of(agentCustomToolUse)))
    }

    @Test
    fun ofAgentCustomToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentCustomToolUse(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofAgentMessage() {
        val agentMessage =
            BetaManagedAgentsAgentMessageEvent.builder()
                .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                .addTextContent("Let me look up order #1234 for you.")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMessage(agentMessage)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentMessage" to Optional.of(agentMessage)))
    }

    @Test
    fun ofAgentMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMessage(
                BetaManagedAgentsAgentMessageEvent.builder()
                    .id("sevt_011CZkZHPq1jCdq5mbRTjiVn")
                    .addTextContent("Let me look up order #1234 for you.")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofAgentThinking() {
        val agentThinking =
            BetaManagedAgentsAgentThinkingEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThinking(agentThinking)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentThinking" to Optional.of(agentThinking)))
    }

    @Test
    fun ofAgentThinkingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThinking(
                BetaManagedAgentsAgentThinkingEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpToolUse(agentMcpToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentMcpToolUse" to Optional.of(agentMcpToolUse)))
    }

    @Test
    fun ofAgentMcpToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpToolUse(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpToolResult(agentMcpToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentMcpToolResult" to Optional.of(agentMcpToolResult)))
    }

    @Test
    fun ofAgentMcpToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpToolResult(
                BetaManagedAgentsBedrockAgentMcpToolResultEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentToolUse(agentToolUse)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentToolUse" to Optional.of(agentToolUse)))
    }

    @Test
    fun ofAgentToolUseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentToolUse(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentToolResult(agentToolResult)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentToolResult" to Optional.of(agentToolResult)))
    }

    @Test
    fun ofAgentToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentToolResult(
                BetaManagedAgentsBedrockAgentToolResultEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadMessageReceived(
                agentThreadMessageReceived
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("agentThreadMessageReceived" to Optional.of(agentThreadMessageReceived))
            )
    }

    @Test
    fun ofAgentThreadMessageReceivedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadMessageReceived(
                BetaManagedAgentsAgentThreadMessageReceivedEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .fromSessionThreadId("from_session_thread_id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .fromAgentName("from_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadMessageSent(
                agentThreadMessageSent
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentThreadMessageSent" to Optional.of(agentThreadMessageSent)))
    }

    @Test
    fun ofAgentThreadMessageSentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadMessageSent(
                BetaManagedAgentsAgentThreadMessageSentEvent.builder()
                    .id("id")
                    .addTextContent("Where is my order #1234?")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .toSessionThreadId("to_session_thread_id")
                    .toAgentName("to_agent_name")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofAgentThreadContextCompacted() {
        val agentThreadContextCompacted =
            BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadContextCompacted(
                agentThreadContextCompacted
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("agentThreadContextCompacted" to Optional.of(agentThreadContextCompacted))
            )
    }

    @Test
    fun ofAgentThreadContextCompactedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentThreadContextCompacted(
                BetaManagedAgentsAgentThreadContextCompactedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionError(sessionError)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionError" to Optional.of(sessionError)))
    }

    @Test
    fun ofSessionErrorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionError(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofSessionStatusRescheduled() {
        val sessionStatusRescheduled =
            BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusRescheduled(
                sessionStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionStatusRescheduled" to Optional.of(sessionStatusRescheduled)))
    }

    @Test
    fun ofSessionStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusRescheduled(
                BetaManagedAgentsSessionStatusRescheduledEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofSessionStatusRunning() {
        val sessionStatusRunning =
            BetaManagedAgentsSessionStatusRunningEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusRunning(sessionStatusRunning)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionStatusRunning" to Optional.of(sessionStatusRunning)))
    }

    @Test
    fun ofSessionStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusRunning(
                BetaManagedAgentsSessionStatusRunningEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusIdle(sessionStatusIdle)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionStatusIdle" to Optional.of(sessionStatusIdle)))
    }

    @Test
    fun ofSessionStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusIdle(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofSessionStatusTerminated() {
        val sessionStatusTerminated =
            BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusTerminated(
                sessionStatusTerminated
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionStatusTerminated" to Optional.of(sessionStatusTerminated)))
    }

    @Test
    fun ofSessionStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionStatusTerminated(
                BetaManagedAgentsSessionStatusTerminatedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadCreated(sessionThreadCreated)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionThreadCreated" to Optional.of(sessionThreadCreated)))
    }

    @Test
    fun ofSessionThreadCreatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadCreated(
                BetaManagedAgentsSessionThreadCreatedEvent.builder()
                    .id("sevt_011CZkZWXb7pJkx1shYaqoCu")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .workflowRunId(null)
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusRunning(
                sessionThreadStatusRunning
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("sessionThreadStatusRunning" to Optional.of(sessionThreadStatusRunning))
            )
    }

    @Test
    fun ofSessionThreadStatusRunningRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusRunning(
                BetaManagedAgentsSessionThreadStatusRunningEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusIdle(
                sessionThreadStatusIdle
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionThreadStatusIdle" to Optional.of(sessionThreadStatusIdle)))
    }

    @Test
    fun ofSessionThreadStatusIdleRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusIdle(
                BetaManagedAgentsSessionThreadStatusIdleEvent.builder()
                    .id("sevt_011CZkZXYc8qKmy2tiZbrpDv")
                    .agentName("Researcher")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                    .sessionThreadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .stopDetails(null)
                    .stopReason(BetaManagedAgentsSessionEndTurn.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusTerminated(
                sessionThreadStatusTerminated
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("sessionThreadStatusTerminated" to Optional.of(sessionThreadStatusTerminated))
            )
    }

    @Test
    fun ofSessionThreadStatusTerminatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusTerminated(
                BetaManagedAgentsSessionThreadStatusTerminatedEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusRescheduled(
                sessionThreadStatusRescheduled
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf(
                    "sessionThreadStatusRescheduled" to Optional.of(sessionThreadStatusRescheduled)
                )
            )
    }

    @Test
    fun ofSessionThreadStatusRescheduledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionThreadStatusRescheduled(
                BetaManagedAgentsSessionThreadStatusRescheduledEvent.builder()
                    .id("id")
                    .agentName("agent_name")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionUpdated(sessionUpdated)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionUpdated" to Optional.of(sessionUpdated)))
    }

    @Test
    fun ofSessionUpdatedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionUpdated(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofSessionDeleted() {
        val sessionDeleted =
            BetaManagedAgentsSessionDeletedEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionDeleted(sessionDeleted)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionDeleted" to Optional.of(sessionDeleted)))
    }

    @Test
    fun ofSessionDeletedRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionDeleted(
                BetaManagedAgentsSessionDeletedEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionUsage(sessionUsage)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("sessionUsage" to Optional.of(sessionUsage)))
    }

    @Test
    fun ofSessionUsageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSessionUsage(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpElicitation(agentMcpElicitation)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("agentMcpElicitation" to Optional.of(agentMcpElicitation)))
    }

    @Test
    fun ofAgentMcpElicitationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofAgentMcpElicitation(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserMcpElicitationResponse(
                userMcpElicitationResponse
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("userMcpElicitationResponse" to Optional.of(userMcpElicitationResponse))
            )
    }

    @Test
    fun ofUserMcpElicitationResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofUserMcpElicitationResponse(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofSpanModelRequestStart() {
        val spanModelRequestStart =
            BetaManagedAgentsSpanModelRequestStartEvent.builder()
                .id("id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanModelRequestStart(
                spanModelRequestStart
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("spanModelRequestStart" to Optional.of(spanModelRequestStart)))
    }

    @Test
    fun ofSpanModelRequestStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanModelRequestStart(
                BetaManagedAgentsSpanModelRequestStartEvent.builder()
                    .id("id")
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanModelRequestEnd(spanModelRequestEnd)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("spanModelRequestEnd" to Optional.of(spanModelRequestEnd)))
    }

    @Test
    fun ofSpanModelRequestEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanModelRequestEnd(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationStart(
                spanOutcomeEvaluationStart
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationStart" to Optional.of(spanOutcomeEvaluationStart))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationStart(
                BetaManagedAgentsSpanOutcomeEvaluationStartEvent.builder()
                    .id("sevt_011CZkZTUy4mGhu8peVXnmzr")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationOngoing(
                spanOutcomeEvaluationOngoing
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(
                mapOf("spanOutcomeEvaluationOngoing" to Optional.of(spanOutcomeEvaluationOngoing))
            )
    }

    @Test
    fun ofSpanOutcomeEvaluationOngoingRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationOngoing(
                BetaManagedAgentsSpanOutcomeEvaluationOngoingEvent.builder()
                    .id("sevt_011CZkZbCG2uPpc6xmDfvTzh")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationEnd(
                spanOutcomeEvaluationEnd
            )

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("spanOutcomeEvaluationEnd" to Optional.of(spanOutcomeEvaluationEnd)))
    }

    @Test
    fun ofSpanOutcomeEvaluationEndRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofSpanOutcomeEvaluationEnd(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun ofEventStart() {
        val eventStart = BetaManagedAgentsStartEvent.builder().agentMessageEvent("id").build()

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofEventStart(eventStart)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("eventStart" to Optional.of(eventStart)))
    }

    @Test
    fun ofEventStartRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofEventStart(
                BetaManagedAgentsStartEvent.builder().agentMessageEvent("id").build()
            )

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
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

        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofEventDelta(eventDelta)

        assertThat(presentVariants(betaManagedAgentsStreamBedrockSessionEvents))
            .isEqualTo(mapOf("eventDelta" to Optional.of(eventDelta)))
    }

    @Test
    fun ofEventDeltaRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsStreamBedrockSessionEvents =
            BetaManagedAgentsStreamBedrockSessionEvents.ofEventDelta(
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

        val roundtrippedBetaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsStreamBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsStreamBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsStreamBedrockSessionEvents)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsStreamBedrockSessionEvents =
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
                    jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsStreamBedrockSessionEvents.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsStreamBedrockSessionEvents.id())
            .contains("sevt_011CZkZGPp1iBcp4kaQSihUm")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.processedAt())
            .contains(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.toolUseId()).contains("sevt_c")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.isError()).contains(true)
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.outcomeId())
            .contains("outc_011CZkZRSw2kEfs6ncTVmjxP")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.name()).contains("name")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.evaluatedPermission())
            .contains(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.evaluation())
            .contains(
                BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(
                    BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build()
                )
            )
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.mcpServerName())
            .contains("mcp_server_name")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.mcpToolUseId())
            .contains("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.stopDetails())
            .contains(
                BetaManagedAgentsSessionRefusalStopDetails.builder()
                    .category(BetaManagedAgentsSessionRefusalStopDetails.Category.CYBER)
                    .explanation("explanation")
                    .build()
            )
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.agentName()).contains("Researcher")
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.iteration()).contains(0)

        val mismatchedBetaManagedAgentsStreamBedrockSessionEvents =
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
                    jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
                )

        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.id()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.processedAt()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.sessionThreadId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.toolUseId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.isError()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.outcomeId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.name()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.mcpServerName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.mcpToolUseId()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.stopDetails()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.agentName()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.budget()).isEmpty
        assertThat(mismatchedBetaManagedAgentsStreamBedrockSessionEvents.iteration()).isEmpty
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
        val betaManagedAgentsStreamBedrockSessionEvents =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsStreamBedrockSessionEvents>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsStreamBedrockSessionEvents.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsStreamBedrockSessionEvents.id()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.sentBy()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.processedAt()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.sessionThreadId()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.toolUseId()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.isError()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.outcomeId()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.name()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.evaluatedPermission()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.evaluation()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.mcpServerName()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.mcpToolUseId()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.stopDetails()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.agentName()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.budget()).isEmpty
        assertThat(betaManagedAgentsStreamBedrockSessionEvents.iteration()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsStreamBedrockSessionEvents: BetaManagedAgentsStreamBedrockSessionEvents
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsStreamBedrockSessionEvents.userMessage(),
                "userInterrupt" to betaManagedAgentsStreamBedrockSessionEvents.userInterrupt(),
                "userToolConfirmation" to
                    betaManagedAgentsStreamBedrockSessionEvents.userToolConfirmation(),
                "userCustomToolResult" to
                    betaManagedAgentsStreamBedrockSessionEvents.userCustomToolResult(),
                "userDefineOutcome" to
                    betaManagedAgentsStreamBedrockSessionEvents.userDefineOutcome(),
                "userToolResult" to betaManagedAgentsStreamBedrockSessionEvents.userToolResult(),
                "systemMessage" to betaManagedAgentsStreamBedrockSessionEvents.systemMessage(),
                "agentCustomToolUse" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentCustomToolUse(),
                "agentMessage" to betaManagedAgentsStreamBedrockSessionEvents.agentMessage(),
                "agentThinking" to betaManagedAgentsStreamBedrockSessionEvents.agentThinking(),
                "agentMcpToolUse" to betaManagedAgentsStreamBedrockSessionEvents.agentMcpToolUse(),
                "agentMcpToolResult" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentMcpToolResult(),
                "agentToolUse" to betaManagedAgentsStreamBedrockSessionEvents.agentToolUse(),
                "agentToolResult" to betaManagedAgentsStreamBedrockSessionEvents.agentToolResult(),
                "agentThreadMessageReceived" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentThreadMessageReceived(),
                "agentThreadMessageSent" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentThreadMessageSent(),
                "agentThreadContextCompacted" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentThreadContextCompacted(),
                "sessionError" to betaManagedAgentsStreamBedrockSessionEvents.sessionError(),
                "sessionStatusRescheduled" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionStatusRescheduled(),
                "sessionStatusRunning" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionStatusRunning(),
                "sessionStatusIdle" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionStatusIdle(),
                "sessionStatusTerminated" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionStatusTerminated(),
                "sessionThreadCreated" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionThreadCreated(),
                "sessionThreadStatusRunning" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionThreadStatusRunning(),
                "sessionThreadStatusIdle" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionThreadStatusIdle(),
                "sessionThreadStatusTerminated" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionThreadStatusTerminated(),
                "sessionThreadStatusRescheduled" to
                    betaManagedAgentsStreamBedrockSessionEvents.sessionThreadStatusRescheduled(),
                "sessionUpdated" to betaManagedAgentsStreamBedrockSessionEvents.sessionUpdated(),
                "sessionDeleted" to betaManagedAgentsStreamBedrockSessionEvents.sessionDeleted(),
                "sessionUsage" to betaManagedAgentsStreamBedrockSessionEvents.sessionUsage(),
                "agentMcpElicitation" to
                    betaManagedAgentsStreamBedrockSessionEvents.agentMcpElicitation(),
                "userMcpElicitationResponse" to
                    betaManagedAgentsStreamBedrockSessionEvents.userMcpElicitationResponse(),
                "spanModelRequestStart" to
                    betaManagedAgentsStreamBedrockSessionEvents.spanModelRequestStart(),
                "spanModelRequestEnd" to
                    betaManagedAgentsStreamBedrockSessionEvents.spanModelRequestEnd(),
                "spanOutcomeEvaluationStart" to
                    betaManagedAgentsStreamBedrockSessionEvents.spanOutcomeEvaluationStart(),
                "spanOutcomeEvaluationOngoing" to
                    betaManagedAgentsStreamBedrockSessionEvents.spanOutcomeEvaluationOngoing(),
                "spanOutcomeEvaluationEnd" to
                    betaManagedAgentsStreamBedrockSessionEvents.spanOutcomeEvaluationEnd(),
                "eventStart" to betaManagedAgentsStreamBedrockSessionEvents.eventStart(),
                "eventDelta" to betaManagedAgentsStreamBedrockSessionEvents.eventDelta(),
            )
            .filterValues { it.isPresent }
}
