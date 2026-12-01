package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfig
import com.anthropic.models.beta.agents.BetaManagedAgentsEffortLow
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.anthropic.models.beta.agents.BetaManagedAgentsModelConfig
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServer
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentTool
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServer
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxSkill
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionThreadAgentTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionThreadAgent =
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
                        .effort(BetaManagedAgentsEffortLow.builder().build())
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

        assertThat(betaManagedAgentsBedrockSessionThreadAgent.id()).isEqualTo("id")
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.description()).contains("description")
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.mcpServers())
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
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.model())
            .isEqualTo(
                BetaManagedAgentsModelConfig.builder()
                    .id(BetaManagedAgentsModel.CLAUDE_OPUS_5_5)
                    .effort(BetaManagedAgentsEffortLow.builder().build())
                    .inferenceGeo("inference_geo")
                    .speed(BetaManagedAgentsModelConfig.Speed.STANDARD)
                    .build()
            )
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.name()).isEqualTo("name")
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.skills())
            .containsExactly(BetaManagedAgentsSandboxSkill.ofSandboxPath("/workspace/skills"))
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.system()).contains("system")
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.tools())
            .containsExactly(
                BetaManagedAgentsBedrockAgentTool.ofAgentToolset20260401(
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
            )
        assertThat(betaManagedAgentsBedrockSessionThreadAgent.version()).isEqualTo(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionThreadAgent =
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
                        .effort(BetaManagedAgentsEffortLow.builder().build())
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

        val roundtrippedBetaManagedAgentsBedrockSessionThreadAgent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionThreadAgent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionThreadAgent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionThreadAgent)
            .isEqualTo(betaManagedAgentsBedrockSessionThreadAgent)
    }
}
