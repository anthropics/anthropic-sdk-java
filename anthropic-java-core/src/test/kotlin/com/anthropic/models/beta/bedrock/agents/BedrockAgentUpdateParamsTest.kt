package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockAgentUpdateParamsTest {

    @Test
    fun create() {
        BedrockAgentUpdateParams.builder()
            .agentId("agent_011CZkYpogX7uDKUyvBTophP")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .description("description")
            .addMcpServer(
                BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                    .gatewayArn(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                    )
                    .name("example-mcp")
                    .build()
            )
            .metadata(
                BedrockAgentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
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
            .multiagent(
                BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                    .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                    .build()
            )
            .name("x")
            .addSandboxPathSkill("/workspace/skills")
            .system(
                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
            )
            .addTool(
                BetaManagedAgentsAgentToolset20260401Params.builder()
                    .addConfig(
                        BetaManagedAgentsBashToolConfigParams.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .type(BetaManagedAgentsBashToolConfigParams.Type.BASH)
                            .build()
                    )
                    .defaultConfig(
                        BetaManagedAgentsAgentToolsetDefaultConfigParams.builder()
                            .enabled(true)
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .build()
            )
            .version(1)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BedrockAgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        assertThat(params._pathParam(0)).isEqualTo("agent_011CZkYpogX7uDKUyvBTophP")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            BedrockAgentUpdateParams.builder()
                .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .description("description")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BedrockAgentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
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
                .multiagent(
                    BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                        .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                        .build()
                )
                .name("x")
                .addSandboxPathSkill("/workspace/skills")
                .system(
                    "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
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
                .version(1)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "managed-agents-2026-04-01")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            BedrockAgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockAgentUpdateParams.builder()
                .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .description("description")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BedrockAgentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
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
                .multiagent(
                    BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                        .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                        .build()
                )
                .name("x")
                .addSandboxPathSkill("/workspace/skills")
                .system(
                    "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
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
                .version(1)
                .build()

        val body = params._body()

        assertThat(body.description()).contains("description")
        assertThat(body.mcpServers().getOrNull())
            .containsExactly(
                BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                    .gatewayArn(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                    )
                    .name("example-mcp")
                    .build()
            )
        assertThat(body.metadata())
            .contains(
                BedrockAgentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.model())
            .contains(
                BedrockAgentUpdateParams.Model.ofBetaManagedAgentsBedrockModelConfigParams(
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
        assertThat(body.multiagent())
            .contains(
                BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                    .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                    .build()
            )
        assertThat(body.name()).contains("x")
        assertThat(body.skills().getOrNull())
            .containsExactly(BetaManagedAgentsSandboxSkillParams.ofSandboxPath("/workspace/skills"))
        assertThat(body.system())
            .contains(
                "You are a general-purpose agent that can research, write code, run commands, and use connected tools to complete the user's task end to end."
            )
        assertThat(body.tools().getOrNull())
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
        assertThat(body.version()).contains(1)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockAgentUpdateParams.builder().agentId("agent_011CZkYpogX7uDKUyvBTophP").build()

        val body = params._body()
    }
}
