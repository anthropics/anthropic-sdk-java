package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsAwsRoleExecutionIdentityParams
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionArchiveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionCreateParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionDeleteParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionUpdateParams
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSessionAgentUpdate
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsS3MountResourceParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEventParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockSessionServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSession =
            bedrockSessionService.create(
                BedrockSessionCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .agent("agent_011CZkYpogX7uDKUyvBTophP")
                    .environmentId(
                        "arn:aws:bedrock-agentcore:us-east-1:111122223333:runtime/example-sandbox-a1b2c3d4e5"
                    )
                    .budget(
                        BetaManagedAgentsBudgetLimit.of(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                    )
                    .executionIdentity(
                        BetaManagedAgentsAwsRoleExecutionIdentityParams.of(
                            "arn:aws:iam::111122223333:role/ExampleRole"
                        )
                    )
                    .addInitialEvent(
                        BetaManagedAgentsBedrockUserMessageEventParams.builder()
                            .addTextContent("Summarize claim 2291.")
                            .build()
                    )
                    .metadata(
                        BedrockSessionCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .addResource(
                        BetaManagedAgentsS3MountResourceParams.builder()
                            .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_WRITE)
                            .mountPath("/mnt/outputs")
                            .region("us-east-1")
                            .s3Uri("s3://acme-agents/outputs/{session_id}/")
                            .description("The finished claim report")
                            .instructions(
                                "Cite the file and page for every fact you take from these."
                            )
                            .isOutput(true)
                            .build()
                    )
                    .roleArn("arn:y:iam::i:role/y")
                    .title("Claim 2291")
                    .workingDirectory("/")
                    .build()
            )

        betaManagedAgentsBedrockSession.validate()
    }

    @Test
    fun retrieve() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSession =
            bedrockSessionService.retrieve(
                BedrockSessionRetrieveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockSession.validate()
    }

    @Test
    fun update() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSession =
            bedrockSessionService.update(
                BedrockSessionUpdateParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .agent(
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
                    )
                    .budget(
                        BetaManagedAgentsBudgetLimit.of(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                    )
                    .metadata(
                        BedrockSessionUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .title("Claim 2291")
                    .build()
            )

        betaManagedAgentsBedrockSession.validate()
    }

    @Test
    fun list() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockSessionService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsDeletedSession =
            bedrockSessionService.delete(
                BedrockSessionDeleteParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsDeletedSession.validate()
    }

    @Test
    fun archive() {
        val bedrockSessionService =
            client.beta().bedrock().sessions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSession =
            bedrockSessionService.archive(
                BedrockSessionArchiveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockSession.validate()
    }
}
