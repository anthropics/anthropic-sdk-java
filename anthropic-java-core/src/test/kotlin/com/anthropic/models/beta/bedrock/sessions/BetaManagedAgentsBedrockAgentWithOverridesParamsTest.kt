package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentToolParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockModelConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsSandboxSkillParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentWithOverridesParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentWithOverridesParams =
            BetaManagedAgentsBedrockAgentWithOverridesParams.builder()
                .id("id")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .model(
                    BetaManagedAgentsBedrockModelConfigParams.builder()
                        .id("us.anthropic.claude-sonnet-5-5")
                        .effort(
                            BetaManagedAgentsBedrockModelConfigParams.Effort
                                .BetaManagedAgentsEffortLevel
                                .LOW
                        )
                        .build()
                )
                .addSandboxPathSkill("/workspace/skills")
                .system("system")
                .addTool(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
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

        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.id()).isEqualTo("id")
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.mcpServers().getOrNull())
            .containsExactly(
                BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.model())
            .contains(
                BetaManagedAgentsBedrockAgentWithOverridesParams.Model
                    .ofBetaManagedAgentsBedrockModelConfigParams(
                        BetaManagedAgentsBedrockModelConfigParams.builder()
                            .id("us.anthropic.claude-sonnet-5-5")
                            .effort(
                                BetaManagedAgentsBedrockModelConfigParams.Effort
                                    .BetaManagedAgentsEffortLevel
                                    .LOW
                            )
                            .build()
                    )
            )
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.skills().getOrNull())
            .containsExactly(BetaManagedAgentsSandboxSkillParams.ofSandboxPath("/workspace/skills"))
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.system()).contains("system")
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.tools().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.version()).contains(0)
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaManagedAgentsBedrockAgentWithOverridesParams =
            BetaManagedAgentsBedrockAgentWithOverridesParams.of("id")

        val betaManagedAgentsBedrockAgentWithOverridesParams =
            baseBetaManagedAgentsBedrockAgentWithOverridesParams
                .toBuilder()
                .addMcpServer(
                    BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(
                        BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                            .gatewayArn(
                                "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                            )
                            .name("example-mcp")
                            .build()
                    )
                )
                .addSkill(BetaManagedAgentsSandboxSkillParams.ofSandboxPath("/workspace/skills"))
                .addTool(
                    BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(
                        BetaManagedAgentsAgentToolset20260401Params.builder()
                            .addConfig(
                                BetaManagedAgentsBashToolConfigParams.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                    .build()
                            )
                            .defaultConfig(
                                BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                    .enabled(true)
                                    .permissionPolicy(
                                        BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                    )
                                    .build()
                            )
                            .build()
                    )
                )
                .build()

        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.mcpServers().getOrNull())
            .containsExactly(
                BetaManagedAgentsGatewayMcpServerParams.ofAwsAgentcoreGateway(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.skills().getOrNull())
            .containsExactly(BetaManagedAgentsSandboxSkillParams.ofSandboxPath("/workspace/skills"))
        assertThat(betaManagedAgentsBedrockAgentWithOverridesParams.tools().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockAgentToolParams.ofAgentToolset20260401(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .build()
                        )
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentWithOverridesParams =
            BetaManagedAgentsBedrockAgentWithOverridesParams.builder()
                .id("id")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .model(
                    BetaManagedAgentsBedrockModelConfigParams.builder()
                        .id("us.anthropic.claude-sonnet-5-5")
                        .effort(
                            BetaManagedAgentsBedrockModelConfigParams.Effort
                                .BetaManagedAgentsEffortLevel
                                .LOW
                        )
                        .build()
                )
                .addSandboxPathSkill("/workspace/skills")
                .system("system")
                .addTool(
                    BetaManagedAgentsAgentToolset20260401Params.builder()
                        .addConfig(
                            BetaManagedAgentsBashToolConfigParams.builder()
                                .enabled(true)
                                .permissionPolicy(
                                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                                )
                                .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                                .build()
                        )
                        .defaultConfig(
                            BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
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

        val roundtrippedBetaManagedAgentsBedrockAgentWithOverridesParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentWithOverridesParams),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentWithOverridesParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentWithOverridesParams)
            .isEqualTo(betaManagedAgentsBedrockAgentWithOverridesParams)
    }
}
