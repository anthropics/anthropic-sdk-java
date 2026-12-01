package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAskPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockExecutionIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.sessions.BetaManagedAgentsCacheCreationUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsServerToolUsage
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionStats
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionUsage
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSession =
            BetaManagedAgentsBedrockSession.builder()
                .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .agent(
                    BetaManagedAgentsBedrockSessionAgent.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .description("A general-purpose starter agent.")
                        .mcpServers(listOf())
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .multiagent(null)
                        .name("My First Agent")
                        .addSandboxPathSkill("/opt/company-skills")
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
                .budget(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .metadata(
                    BetaManagedAgentsBedrockSession.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .outcomeEvaluations(listOf())
                .resourceArn(null)
                .addResource(
                    BetaManagedAgentsS3MountResource.builder()
                        .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1b")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .description("The finished claim report")
                        .instructions(null)
                        .isOutput(true)
                        .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/sesn_011CZkZAtmR3yMPDzynEDxu7/")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .stats(
                    BetaManagedAgentsSessionStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsBedrockSession.Status.IDLE)
                .title("Claim 2291")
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
                .workingDirectory("/mnt/workspace")
                .awsRoleExecutionIdentity("arn:aws:iam::111122223333:role/ExampleRole")
                .build()

        assertThat(betaManagedAgentsBedrockSession.id()).isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        assertThat(betaManagedAgentsBedrockSession.agent())
            .isEqualTo(
                BetaManagedAgentsBedrockSessionAgent.builder()
                    .id("agent_011CZkYpogX7uDKUyvBTophP")
                    .description("A general-purpose starter agent.")
                    .mcpServers(listOf())
                    .model(
                        BetaManagedAgentsModelConfig.builder()
                            .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                            .effort(BetaManagedAgentsEffortLow.builder().build())
                            .inferenceGeo("inference_geo")
                            .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                            .build()
                    )
                    .multiagent(null)
                    .name("My First Agent")
                    .addSandboxPathSkill("/opt/company-skills")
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
        assertThat(betaManagedAgentsBedrockSession.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockSession.budget()).isEmpty
        assertThat(betaManagedAgentsBedrockSession.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSession.createdBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSession.environmentId())
            .isEqualTo(
                "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
            )
        assertThat(betaManagedAgentsBedrockSession.metadata())
            .isEqualTo(
                BetaManagedAgentsBedrockSession.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSession.outcomeEvaluations()).containsExactly()
        assertThat(betaManagedAgentsBedrockSession.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockSession.resources())
            .containsExactly(
                BetaManagedAgentsBedrockSessionResource.ofS3Mount(
                    BetaManagedAgentsS3MountResource.builder()
                        .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1b")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .description("The finished claim report")
                        .instructions(null)
                        .isOutput(true)
                        .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/sesn_011CZkZAtmR3yMPDzynEDxu7/")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSession.stats())
            .isEqualTo(
                BetaManagedAgentsSessionStats.builder()
                    .activeSeconds(0.0)
                    .durationSeconds(0.0)
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSession.status())
            .isEqualTo(BetaManagedAgentsBedrockSession.Status.IDLE)
        assertThat(betaManagedAgentsBedrockSession.title()).contains("Claim 2291")
        assertThat(betaManagedAgentsBedrockSession.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockSession.usage())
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
        assertThat(betaManagedAgentsBedrockSession.workingDirectory()).isEqualTo("/mnt/workspace")
        assertThat(betaManagedAgentsBedrockSession.executionIdentity())
            .contains(
                BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(
                    "arn:aws:iam::111122223333:role/ExampleRole"
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSession =
            BetaManagedAgentsBedrockSession.builder()
                .id("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .agent(
                    BetaManagedAgentsBedrockSessionAgent.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .description("A general-purpose starter agent.")
                        .mcpServers(listOf())
                        .model(
                            BetaManagedAgentsModelConfig.builder()
                                .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                                .effort(BetaManagedAgentsEffortLow.builder().build())
                                .inferenceGeo("inference_geo")
                                .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                                .build()
                        )
                        .multiagent(null)
                        .name("My First Agent")
                        .addSandboxPathSkill("/opt/company-skills")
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
                .budget(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .environmentId(
                    "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                )
                .metadata(
                    BetaManagedAgentsBedrockSession.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .outcomeEvaluations(listOf())
                .resourceArn(null)
                .addResource(
                    BetaManagedAgentsS3MountResource.builder()
                        .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1b")
                        .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .description("The finished claim report")
                        .instructions(null)
                        .isOutput(true)
                        .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_WRITE)
                        .mountPath("/mnt/outputs")
                        .region("us-east-1")
                        .s3Uri("s3://acme-agents/outputs/sesn_011CZkZAtmR3yMPDzynEDxu7/")
                        .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .stats(
                    BetaManagedAgentsSessionStats.builder()
                        .activeSeconds(0.0)
                        .durationSeconds(0.0)
                        .build()
                )
                .status(BetaManagedAgentsBedrockSession.Status.IDLE)
                .title("Claim 2291")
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
                .workingDirectory("/mnt/workspace")
                .awsRoleExecutionIdentity("arn:aws:iam::111122223333:role/ExampleRole")
                .build()

        val roundtrippedBetaManagedAgentsBedrockSession =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSession),
                jacksonTypeRef<BetaManagedAgentsBedrockSession>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSession)
            .isEqualTo(betaManagedAgentsBedrockSession)
    }
}
