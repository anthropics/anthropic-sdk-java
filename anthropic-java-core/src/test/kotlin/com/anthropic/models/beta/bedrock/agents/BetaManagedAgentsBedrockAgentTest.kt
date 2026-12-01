package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAskPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolset
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgent =
            BetaManagedAgentsBedrockAgent.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .description("A general-purpose starter agent.")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BetaManagedAgentsBedrockAgent.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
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
                .resourceArn(null)
                .addSandboxPathSkill("/workspace/skills")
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
                .addTool(
                    BetaManagedAgentsMcpToolset.builder()
                        .configs(listOf())
                        .defaultConfig(
                            BetaManagedAgentsMcpToolsetDefaultConfig.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAskPolicy.builder().build()
                                )
                                .build()
                        )
                        .mcpServerName("example-mcp")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .version(1)
                .awsRoleExecutionIdentity("arn:aws:iam::111122223333:role/ExampleAgentRole")
                .build()

        assertThat(betaManagedAgentsBedrockAgent.id()).isEqualTo("agent_011CZkYpogX7uDKUyvBTophP")
        assertThat(betaManagedAgentsBedrockAgent.archivedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockAgent.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockAgent.createdBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgent.description())
            .contains("A general-purpose starter agent.")
        assertThat(betaManagedAgentsBedrockAgent.mcpServers())
            .containsExactly(
                BetaManagedAgentsGatewayMcpServer.ofAwsAgentcoreGateway(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgent.metadata())
            .isEqualTo(
                BetaManagedAgentsBedrockAgent.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(betaManagedAgentsBedrockAgent.model())
            .isEqualTo(
                BetaManagedAgentsModelConfig.builder()
                    .id(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
                    .effort(BetaManagedAgentsEffortLow.builder().build())
                    .inferenceGeo("inference_geo")
                    .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                    .build()
            )
        assertThat(betaManagedAgentsBedrockAgent.multiagent()).isEmpty
        assertThat(betaManagedAgentsBedrockAgent.name()).isEqualTo("My First Agent")
        assertThat(betaManagedAgentsBedrockAgent.resourceArn()).isEmpty
        assertThat(betaManagedAgentsBedrockAgent.skills())
            .containsExactly(BetaManagedAgentsSandboxSkill.ofSandboxPath("/workspace/skills"))
        assertThat(betaManagedAgentsBedrockAgent.system())
            .contains(
                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
            )
        assertThat(betaManagedAgentsBedrockAgent.tools())
            .containsExactly(
                BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(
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
                ),
                BetaManagedAgentsBedrockAgentTool.ofMcpToolset(
                    BetaManagedAgentsMcpToolset.builder()
                        .configs(listOf())
                        .defaultConfig(
                            BetaManagedAgentsMcpToolsetDefaultConfig.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAskPolicy.builder().build()
                                )
                                .build()
                        )
                        .mcpServerName("example-mcp")
                        .build()
                ),
            )
        assertThat(betaManagedAgentsBedrockAgent.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockAgent.version()).isEqualTo(1)
        assertThat(betaManagedAgentsBedrockAgent.executionIdentity())
            .contains(
                BetaManagedAgentsBedrockExecutionIdentity.ofAwsRole(
                    "arn:aws:iam::111122223333:role/ExampleAgentRole"
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgent =
            BetaManagedAgentsBedrockAgent.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .archivedAt(null)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .createdBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .description("A general-purpose starter agent.")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServer.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BetaManagedAgentsBedrockAgent.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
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
                .resourceArn(null)
                .addSandboxPathSkill("/workspace/skills")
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
                .addTool(
                    BetaManagedAgentsMcpToolset.builder()
                        .configs(listOf())
                        .defaultConfig(
                            BetaManagedAgentsMcpToolsetDefaultConfig.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAskPolicy.builder().build()
                                )
                                .build()
                        )
                        .mcpServerName("example-mcp")
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .version(1)
                .awsRoleExecutionIdentity("arn:aws:iam::111122223333:role/ExampleAgentRole")
                .build()

        val roundtrippedBetaManagedAgentsBedrockAgent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgent),
                jacksonTypeRef<BetaManagedAgentsBedrockAgent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgent)
            .isEqualTo(betaManagedAgentsBedrockAgent)
    }
}
