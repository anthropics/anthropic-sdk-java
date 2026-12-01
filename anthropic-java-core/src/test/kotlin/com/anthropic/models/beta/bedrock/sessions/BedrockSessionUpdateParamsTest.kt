package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsAwsAgentCoreGatewayMcpServerParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockSessionUpdateParamsTest {

    @Test
    fun create() {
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
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
            .metadata(
                BedrockSessionUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .title("Claim 2291")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BedrockSessionUpdateParams.builder().sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7").build()

        assertThat(params._pathParam(0)).isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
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
            BedrockSessionUpdateParams.builder().sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.agent())
            .contains(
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
        assertThat(body.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(body.metadata())
            .contains(
                BedrockSessionUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.title()).contains("Claim 2291")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockSessionUpdateParams.builder().sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7").build()

        val body = params._body()
    }
}
