package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockAgentCreateParamsTest {

    @Test
    fun create() {
        BedrockAgentCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .executionIdentity(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::111122223333:role/ExampleAgentRole"
                )
            )
            .model("us.anthropic.claude-sonnet-5-5")
            .name("My First Agent")
            .description("A general-purpose starter agent.")
            .addMcpServer(
                BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                    .gatewayArn(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                    )
                    .name("example-mcp")
                    .build()
            )
            .metadata(
                BedrockAgentCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
            .multiagent(
                BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                    .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                    .build()
            )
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
            .build()
    }

    @Test
    fun headers() {
        val params =
            BedrockAgentCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleAgentRole"
                    )
                )
                .model("us.anthropic.claude-sonnet-5-5")
                .name("My First Agent")
                .description("A general-purpose starter agent.")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BedrockAgentCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .multiagent(
                    BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                        .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                        .build()
                )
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
            BedrockAgentCreateParams.builder()
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleAgentRole"
                    )
                )
                .model("us.anthropic.claude-sonnet-5-5")
                .name("My First Agent")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockAgentCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleAgentRole"
                    )
                )
                .model("us.anthropic.claude-sonnet-5-5")
                .name("My First Agent")
                .description("A general-purpose starter agent.")
                .addMcpServer(
                    BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams.builder()
                        .gatewayArn(
                            "arn:aws:bedrock-agentcore:us-east-1:111122223333:gateway/example-gateway-a1b2c3d4e5"
                        )
                        .name("example-mcp")
                        .build()
                )
                .metadata(
                    BedrockAgentCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("bar"))
                        .build()
                )
                .multiagent(
                    BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                        .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                        .build()
                )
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
                .build()

        val body = params._body()

        assertThat(body.executionIdentity())
            .isEqualTo(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::111122223333:role/ExampleAgentRole"
                )
            )
        assertThat(body.model())
            .isEqualTo(BedrockAgentCreateParams.Model.ofString("us.anthropic.claude-sonnet-5-5"))
        assertThat(body.name()).isEqualTo("My First Agent")
        assertThat(body.description()).contains("A general-purpose starter agent.")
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
                BedrockAgentCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("bar"))
                    .build()
            )
        assertThat(body.multiagent())
            .contains(
                BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                    .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                    .build()
            )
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
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockAgentCreateParams.builder()
                .executionIdentity(
                    BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                        "arn:aws:iam::111122223333:role/ExampleAgentRole"
                    )
                )
                .model("us.anthropic.claude-sonnet-5-5")
                .name("My First Agent")
                .build()

        val body = params._body()

        assertThat(body.executionIdentity())
            .isEqualTo(
                BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                    "arn:aws:iam::111122223333:role/ExampleAgentRole"
                )
            )
        assertThat(body.model())
            .isEqualTo(BedrockAgentCreateParams.Model.ofString("us.anthropic.claude-sonnet-5-5"))
        assertThat(body.name()).isEqualTo("My First Agent")
    }
}
