package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgentToolParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsGatewayMcpServerParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionAgentUpdateTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionAgentUpdate =
            BetaManagedAgentsBedrockSessionAgentUpdate.builder()
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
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
                .build()

        assertThat(betaManagedAgentsBedrockSessionAgentUpdate.mcpServers().getOrNull())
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
        assertThat(betaManagedAgentsBedrockSessionAgentUpdate.tools().getOrNull())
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
    fun addToUnsetListsOnToBuilder() {
        val baseBetaManagedAgentsBedrockSessionAgentUpdate =
            BetaManagedAgentsBedrockSessionAgentUpdate.builder().build()

        val betaManagedAgentsBedrockSessionAgentUpdate =
            baseBetaManagedAgentsBedrockSessionAgentUpdate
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

        assertThat(betaManagedAgentsBedrockSessionAgentUpdate.mcpServers().getOrNull())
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
        assertThat(betaManagedAgentsBedrockSessionAgentUpdate.tools().getOrNull())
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
        val betaManagedAgentsBedrockSessionAgentUpdate =
            BetaManagedAgentsBedrockSessionAgentUpdate.builder()
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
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
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionAgentUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionAgentUpdate),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionAgentUpdate>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionAgentUpdate)
            .isEqualTo(betaManagedAgentsBedrockSessionAgentUpdate)
    }
}
