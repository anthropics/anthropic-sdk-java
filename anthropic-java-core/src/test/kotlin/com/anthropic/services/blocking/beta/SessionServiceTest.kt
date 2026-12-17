package com.anthropic.services.blocking.beta

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolset20260401Params
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentToolsetDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsAlwaysAllowPolicy
import com.anthropic.models.beta.agents.BetaManagedAgentsBashToolConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsDefaultConfigParams
import com.anthropic.models.beta.agents.BetaManagedAgentsMcpSkillsEnabledParams
import com.anthropic.models.beta.agents.BetaManagedAgentsUrlMcpServerParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsFileResourceParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAgentUpdate
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAsyncToolsEnabledParams
import com.anthropic.models.beta.sessions.SessionArchiveParams
import com.anthropic.models.beta.sessions.SessionCreateParams
import com.anthropic.models.beta.sessions.SessionDeleteParams
import com.anthropic.models.beta.sessions.SessionRetrieveParams
import com.anthropic.models.beta.sessions.SessionUpdateParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEventParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class SessionServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsSession =
            sessionService.create(
                SessionCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .agent("agent_011CZkYpogX7uDKUyvBTophP")
                    .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                    .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
                    .budget(
                        BetaManagedAgentsBudgetLimit.of(
                            BetaMonetaryAmount.builder()
                                .amount("2500")
                                .currency(BetaCurrency.USD)
                                .build()
                        )
                    )
                    .addUserMessageInitialEvent(
                        listOf(
                            BetaManagedAgentsUserMessageEventParams.Content.ofText(
                                "Where is my order #1234?"
                            )
                        )
                    )
                    .metadata(
                        SessionCreateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .addResource(
                        BetaManagedAgentsFileResourceParams.builder()
                            .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                            .mountPath("/uploads/receipt.pdf")
                            .build()
                    )
                    .title("Order #1234 inquiry")
                    .addVaultId("string")
                    .build()
            )

        betaManagedAgentsSession.validate()
    }

    @Test
    fun retrieve() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsSession =
            sessionService.retrieve(
                SessionRetrieveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        betaManagedAgentsSession.validate()
    }

    @Test
    fun update() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsSession =
            sessionService.update(
                SessionUpdateParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .agent(
                        BetaManagedAgentsSessionAgentUpdate.builder()
                            .addMcpServer(
                                BetaManagedAgentsUrlMcpServerParams.builder()
                                    .name("example-mcp")
                                    .url("https://example-server.modelcontextprotocol.io/sse")
                                    .skills(
                                        BetaManagedAgentsMcpSkillsEnabledParams.builder()
                                            .defaultConfig(
                                                BetaManagedAgentsMcpSkillsDefaultConfigParams
                                                    .builder()
                                                    .permissionPolicy(
                                                        BetaManagedAgentsAlwaysAllowPolicy.builder()
                                                            .build()
                                                    )
                                                    .build()
                                            )
                                            .build()
                                    )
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
                        SessionUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .title("Order #1234 inquiry")
                    .addVaultId("string")
                    .build()
            )

        betaManagedAgentsSession.validate()
    }

    @Test
    fun list() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val page = sessionService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsDeletedSession =
            sessionService.delete(
                SessionDeleteParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        betaManagedAgentsDeletedSession.validate()
    }

    @Test
    fun archive() {
        val sessionService =
            client.beta().sessions().withOptions { it.putQueryParam("beta", "true") }

        val betaManagedAgentsSession =
            sessionService.archive(
                SessionArchiveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )

        betaManagedAgentsSession.validate()
    }
}
