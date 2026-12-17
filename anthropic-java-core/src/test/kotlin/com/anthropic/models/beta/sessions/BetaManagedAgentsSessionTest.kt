package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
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
import com.anthropic.models.beta.sessions.resources.BetaManagedAgentsFileResource
import com.anthropic.models.beta.sessions.resources.BetaManagedAgentsGitHubRepositoryResource
import com.anthropic.models.beta.sessions.resources.BetaManagedAgentsSessionResource
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionTest {

    @Test
    fun create() {
        val betaManagedAgentsSession =
            BetaManagedAgentsSession.builder()
                .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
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
                .archivedAt(null)
                .asyncTools(BetaManagedAgentsSessionAsyncToolsDisabled.builder().build())
                .budget(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .metadata(BetaManagedAgentsSession.Metadata.builder().build())
                .addOutcomeEvaluation(
                    BetaManagedAgentsOutcomeEvaluationResource.builder()
                        .completedAt(OffsetDateTime.parse("2026-03-15T10:02:31Z"))
                        .description("Produce a 2-page summary as summary.md")
                        .explanation("All five sections present with inline citations.")
                        .iteration(0)
                        .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                        .result("satisfied")
                        .build()
                )
                .addResource(
                    BetaManagedAgentsFileResource.builder()
                        .id("sesrsc_011CZkZBJq5dWxk9fVLNcPht")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsGitHubRepositoryResource.builder()
                        .id("sesrsc_011CZkZCKr6eXym1gWMPdQiu")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .mountPath("/workspace/example-repo")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .url("https://github.com/example-org/example-repo")
                        .branchCheckout("main")
                        .build()
                )
                .stats(
                    BetaManagedAgentsSessionStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsSession.Status.IDLE)
                .title("Order #1234 inquiry")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .usage(
                    BetaManagedAgentsSessionUsage.builder()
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
                .addVaultId("vlt_011CZkZDLs7fYzm1hXNPeRjv")
                .deploymentId("deployment_id")
                .build()

        assertThat(betaManagedAgentsSession.id()).isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        assertThat(betaManagedAgentsSession.agent())
            .isEqualTo(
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
        assertThat(betaManagedAgentsSession.archivedAt()).isEmpty
        assertThat(betaManagedAgentsSession.asyncTools())
            .isEqualTo(
                BetaManagedAgentsSessionAsyncTools.ofDisabled(
                    BetaManagedAgentsSessionAsyncToolsDisabled.builder().build()
                )
            )
        assertThat(betaManagedAgentsSession.budget()).isEmpty
        assertThat(betaManagedAgentsSession.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsSession.environmentId())
            .isEqualTo("env_011CZkZ9X2dpNyB7HsEFoRfW")
        assertThat(betaManagedAgentsSession.metadata())
            .isEqualTo(BetaManagedAgentsSession.Metadata.builder().build())
        assertThat(betaManagedAgentsSession.outcomeEvaluations())
            .containsExactly(
                BetaManagedAgentsOutcomeEvaluationResource.builder()
                    .completedAt(OffsetDateTime.parse("2026-03-15T10:02:31Z"))
                    .description("Produce a 2-page summary as summary.md")
                    .explanation("All five sections present with inline citations.")
                    .iteration(0)
                    .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                    .result("satisfied")
                    .build()
            )
        assertThat(betaManagedAgentsSession.resources())
            .containsExactly(
                BetaManagedAgentsSessionResource.ofFile(
                    BetaManagedAgentsFileResource.builder()
                        .id("sesrsc_011CZkZBJq5dWxk9fVLNcPht")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                ),
                BetaManagedAgentsSessionResource.ofGitHubRepository(
                    BetaManagedAgentsGitHubRepositoryResource.builder()
                        .id("sesrsc_011CZkZCKr6eXym1gWMPdQiu")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .mountPath("/workspace/example-repo")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .url("https://github.com/example-org/example-repo")
                        .branchCheckout("main")
                        .build()
                ),
            )
        assertThat(betaManagedAgentsSession.stats())
            .isEqualTo(
                BetaManagedAgentsSessionStats.builder()
                    .activeSeconds(0.0)
                    .durationSeconds(0.0)
                    .build()
            )
        assertThat(betaManagedAgentsSession.status())
            .isEqualTo(BetaManagedAgentsSession.Status.IDLE)
        assertThat(betaManagedAgentsSession.title()).contains("Order #1234 inquiry")
        assertThat(betaManagedAgentsSession.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsSession.usage())
            .isEqualTo(
                BetaManagedAgentsSessionUsage.builder()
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
        assertThat(betaManagedAgentsSession.vaultIds())
            .containsExactly("vlt_011CZkZDLs7fYzm1hXNPeRjv")
        assertThat(betaManagedAgentsSession.deploymentId()).contains("deployment_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSession =
            BetaManagedAgentsSession.builder()
                .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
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
                .archivedAt(null)
                .asyncTools(BetaManagedAgentsSessionAsyncToolsDisabled.builder().build())
                .budget(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .metadata(BetaManagedAgentsSession.Metadata.builder().build())
                .addOutcomeEvaluation(
                    BetaManagedAgentsOutcomeEvaluationResource.builder()
                        .completedAt(OffsetDateTime.parse("2026-03-15T10:02:31Z"))
                        .description("Produce a 2-page summary as summary.md")
                        .explanation("All five sections present with inline citations.")
                        .iteration(0)
                        .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                        .result("satisfied")
                        .build()
                )
                .addResource(
                    BetaManagedAgentsFileResource.builder()
                        .id("sesrsc_011CZkZBJq5dWxk9fVLNcPht")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsGitHubRepositoryResource.builder()
                        .id("sesrsc_011CZkZCKr6eXym1gWMPdQiu")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .mountPath("/workspace/example-repo")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .url("https://github.com/example-org/example-repo")
                        .branchCheckout("main")
                        .build()
                )
                .stats(
                    BetaManagedAgentsSessionStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsSession.Status.IDLE)
                .title("Order #1234 inquiry")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .usage(
                    BetaManagedAgentsSessionUsage.builder()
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
                .addVaultId("vlt_011CZkZDLs7fYzm1hXNPeRjv")
                .deploymentId("deployment_id")
                .build()

        val roundtrippedBetaManagedAgentsSession =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSession),
                jacksonTypeRef<BetaManagedAgentsSession>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSession).isEqualTo(betaManagedAgentsSession)
    }
}
