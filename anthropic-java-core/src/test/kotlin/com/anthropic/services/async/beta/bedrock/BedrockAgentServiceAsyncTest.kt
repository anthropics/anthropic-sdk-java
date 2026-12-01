package com.anthropic.services.async.beta.bedrock

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentArchiveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentCreateParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentRetrieveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentUpdateParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockModelConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockMultiagentCoordinatorParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockAgentServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bedrockAgentServiceAsync =
            client.beta().bedrock().agents().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockAgentFuture =
            bedrockAgentServiceAsync.create(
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
            )

        val betaManagedAgentsBedrockAgent = betaManagedAgentsBedrockAgentFuture.get()
        betaManagedAgentsBedrockAgent.validate()
    }

    @Test
    fun retrieve() {
        val bedrockAgentServiceAsync =
            client.beta().bedrock().agents().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockAgentFuture =
            bedrockAgentServiceAsync.retrieve(
                BedrockAgentRetrieveParams.builder()
                    .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                    .version(0)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockAgent = betaManagedAgentsBedrockAgentFuture.get()
        betaManagedAgentsBedrockAgent.validate()
    }

    @Test
    fun update() {
        val bedrockAgentServiceAsync =
            client.beta().bedrock().agents().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockAgentFuture =
            bedrockAgentServiceAsync.update(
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
            )

        val betaManagedAgentsBedrockAgent = betaManagedAgentsBedrockAgentFuture.get()
        betaManagedAgentsBedrockAgent.validate()
    }

    @Test
    fun list() {
        val bedrockAgentServiceAsync =
            client.beta().bedrock().agents().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture = bedrockAgentServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun archive() {
        val bedrockAgentServiceAsync =
            client.beta().bedrock().agents().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockAgentFuture =
            bedrockAgentServiceAsync.archive(
                BedrockAgentArchiveParams.builder()
                    .agentId("agent_011CZkYpogX7uDKUyvBTophP")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockAgent = betaManagedAgentsBedrockAgentFuture.get()
        betaManagedAgentsBedrockAgent.validate()
    }
}
