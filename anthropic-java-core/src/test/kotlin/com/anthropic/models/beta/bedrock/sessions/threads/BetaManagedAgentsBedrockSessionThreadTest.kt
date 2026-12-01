package com.anthropic.models.beta.bedrock.sessions.threads

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAskPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionThreadAgent
import com.anthropic.models.beta.sessions.BetaManagedAgentsCacheCreationUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsServerToolUsage
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadStats
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadStatus
import com.anthropic.models.beta.sessions.threads.BetaManagedAgentsSessionThreadUsage
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionThreadTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionThread =
            BetaManagedAgentsBedrockSessionThread.builder()
                .id("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                .agent(
                    BetaManagedAgentsBedrockSessionThreadAgent.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .description("A focused research subagent.")
                        .mcpServers(listOf())
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .name("Researcher")
                        .skills(listOf())
                        .system(
                            "You are a research subagent that gathers and summarises sources for the coordinating agent."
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
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .parentThreadId(null)
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .stats(
                    BetaManagedAgentsSessionThreadStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .startupSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsSessionThreadStatus.IDLE)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .usage(
                    BetaManagedAgentsSessionThreadUsage.builder()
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
                .build()

        assertThat(betaManagedAgentsBedrockSessionThread.id())
            .isEqualTo("sthr_011CZkZVWa6oJjw1rgXZpnBt")
        assertThat(betaManagedAgentsBedrockSessionThread.agent())
            .isEqualTo(
                BetaManagedAgentsBedrockSessionThreadAgentEntry.ofAgent(
                    BetaManagedAgentsBedrockSessionThreadAgent.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .description("A focused research subagent.")
                        .mcpServers(listOf())
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .name("Researcher")
                        .skills(listOf())
                        .system(
                            "You are a research subagent that gathers and summarises sources for the coordinating agent."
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
            )
        assertThat(betaManagedAgentsBedrockSessionThread.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionThread.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionThread.parentThreadId()).isEmpty
        assertThat(betaManagedAgentsBedrockSessionThread.sessionId())
            .isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        assertThat(betaManagedAgentsBedrockSessionThread.stats())
            .contains(
                BetaManagedAgentsSessionThreadStats.builder()
                    .activeSeconds(0.0)
                    .durationSeconds(0.0)
                    .startupSeconds(0.0)
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSessionThread.status())
            .isEqualTo(BetaManagedAgentsSessionThreadStatus.IDLE)
        assertThat(betaManagedAgentsBedrockSessionThread.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSessionThread.usage())
            .contains(
                BetaManagedAgentsSessionThreadUsage.builder()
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
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionThread =
            BetaManagedAgentsBedrockSessionThread.builder()
                .id("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                .agent(
                    BetaManagedAgentsBedrockSessionThreadAgent.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .description("A focused research subagent.")
                        .mcpServers(listOf())
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .name("Researcher")
                        .skills(listOf())
                        .system(
                            "You are a research subagent that gathers and summarises sources for the coordinating agent."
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
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .parentThreadId(null)
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .stats(
                    BetaManagedAgentsSessionThreadStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .startupSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsSessionThreadStatus.IDLE)
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .usage(
                    BetaManagedAgentsSessionThreadUsage.builder()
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
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionThread =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionThread),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionThread>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionThread)
            .isEqualTo(betaManagedAgentsBedrockSessionThread)
    }
}
