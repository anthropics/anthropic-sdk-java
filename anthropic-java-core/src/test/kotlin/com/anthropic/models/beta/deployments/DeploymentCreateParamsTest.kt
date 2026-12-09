package com.anthropic.models.beta.deployments

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsFileResourceParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAsyncToolsEnabledParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAsyncToolsParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEventParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeploymentCreateParamsTest {

    @Test
    fun create() {
        DeploymentCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .agent(
                BetaManagedAgentsAgentParams.builder()
                    .id("agent_011CZkYpogX7uDKUyvBTophP")
                    .version(0)
                    .build()
            )
            .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
            .addUserMessageInitialEvent(
                listOf(
                    BetaManagedAgentsUserMessageEventParams.Content.ofText(
                        "Compile yesterday's orders into report.md."
                    )
                )
            )
            .name("Daily order report")
            .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
            .budget(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
            .description("description")
            .metadata(
                DeploymentCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .addResource(
                BetaManagedAgentsFileResourceParams.builder()
                    .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                    .mountPath("/uploads/receipt.pdf")
                    .build()
            )
            .schedule(
                BetaManagedAgentsScheduleParams.builder()
                    .expression("0 9 * * 1-5")
                    .timezone("America/Los_Angeles")
                    .build()
            )
            .addVaultId("string")
            .build()
    }

    @Test
    fun headers() {
        val params =
            DeploymentCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .agent(
                    BetaManagedAgentsAgentParams.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .version(0)
                        .build()
                )
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Compile yesterday's orders into report.md."
                        )
                    )
                )
                .name("Daily order report")
                .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .description("description")
                .metadata(
                    DeploymentCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsFileResourceParams.builder()
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .build()
                )
                .schedule(
                    BetaManagedAgentsScheduleParams.builder()
                        .expression("0 9 * * 1-5")
                        .timezone("America/Los_Angeles")
                        .build()
                )
                .addVaultId("string")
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
                    .put("anthropic-workspace-id", "wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            DeploymentCreateParams.builder()
                .agent(BetaManagedAgentsAgentParams.of("agent_011CZkYpogX7uDKUyvBTophP"))
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Compile yesterday's orders into report.md."
                        )
                    )
                )
                .name("Daily order report")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            DeploymentCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .agent(
                    BetaManagedAgentsAgentParams.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .version(0)
                        .build()
                )
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Compile yesterday's orders into report.md."
                        )
                    )
                )
                .name("Daily order report")
                .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
                .budget(
                    BetaManagedAgentsBudgetLimit.of(
                        BetaMonetaryAmount.builder()
                            .amount("2500")
                            .currency(BetaCurrency.USD)
                            .build()
                    )
                )
                .description("description")
                .metadata(
                    DeploymentCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .addResource(
                    BetaManagedAgentsFileResourceParams.builder()
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .build()
                )
                .schedule(
                    BetaManagedAgentsScheduleParams.builder()
                        .expression("0 9 * * 1-5")
                        .timezone("America/Los_Angeles")
                        .build()
                )
                .addVaultId("string")
                .build()

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(
                DeploymentCreateParams.Agent.ofBetaManagedAgentsAgentParams(
                    BetaManagedAgentsAgentParams.builder()
                        .id("agent_011CZkYpogX7uDKUyvBTophP")
                        .version(0)
                        .build()
                )
            )
        assertThat(body.environmentId()).isEqualTo("env_011CZkZ9X2dpNyB7HsEFoRfW")
        assertThat(body.initialEvents())
            .containsExactly(
                BetaManagedAgentsDeploymentInitialEventParams.ofUserMessage(
                    BetaManagedAgentsUserMessageEventParams.builder()
                        .addTextContent("Compile yesterday's orders into report.md.")
                        .build()
                )
            )
        assertThat(body.name()).isEqualTo("Daily order report")
        assertThat(body.asyncTools())
            .contains(
                BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(
                    BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build()
                )
            )
        assertThat(body.budget())
            .contains(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
        assertThat(body.description()).contains("description")
        assertThat(body.metadata())
            .contains(
                DeploymentCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.resources().getOrNull())
            .containsExactly(
                DeploymentCreateParams.Resource.ofFile(
                    BetaManagedAgentsFileResourceParams.builder()
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .build()
                )
            )
        assertThat(body.schedule())
            .contains(
                BetaManagedAgentsScheduleParams.builder()
                    .expression("0 9 * * 1-5")
                    .timezone("America/Los_Angeles")
                    .build()
            )
        assertThat(body.vaultIds().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DeploymentCreateParams.builder()
                .agent(BetaManagedAgentsAgentParams.of("agent_011CZkYpogX7uDKUyvBTophP"))
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Compile yesterday's orders into report.md."
                        )
                    )
                )
                .name("Daily order report")
                .build()

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(
                DeploymentCreateParams.Agent.ofBetaManagedAgentsAgentParams(
                    "agent_011CZkYpogX7uDKUyvBTophP"
                )
            )
        assertThat(body.environmentId()).isEqualTo("env_011CZkZ9X2dpNyB7HsEFoRfW")
        assertThat(body.initialEvents())
            .containsExactly(
                BetaManagedAgentsDeploymentInitialEventParams.ofUserMessage(
                    BetaManagedAgentsUserMessageEventParams.builder()
                        .addTextContent("Compile yesterday's orders into report.md.")
                        .build()
                )
            )
        assertThat(body.name()).isEqualTo("Daily order report")
    }
}
