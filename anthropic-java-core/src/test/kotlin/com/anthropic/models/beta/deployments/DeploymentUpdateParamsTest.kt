package com.anthropic.models.beta.deployments

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.sessions.BetaManagedAgentsBudgetLimit
import com.anthropic.models.beta.sessions.BetaManagedAgentsFileResourceParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAsyncToolsEnabledParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsSessionAsyncToolsParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEventParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeploymentUpdateParamsTest {

    @Test
    fun create() {
        DeploymentUpdateParams.builder()
            .deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .agent("string")
            .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
            .budget(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
                )
            )
            .description("description")
            .environmentId("environment_id")
            .addUserMessageInitialEvent(
                listOf(
                    BetaManagedAgentsUserMessageEventParams.Content.ofText(
                        "Where is my order #1234?"
                    )
                )
            )
            .metadata(
                DeploymentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .name("name")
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
    fun pathParams() {
        val params =
            DeploymentUpdateParams.builder().deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai").build()

        assertThat(params._pathParam(0)).isEqualTo("depl_011CZkZcDH3vPqd7xnEfwTai")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            DeploymentUpdateParams.builder()
                .deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .agent("string")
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
                .environmentId("environment_id")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Where is my order #1234?"
                        )
                    )
                )
                .metadata(
                    DeploymentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("name")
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
            DeploymentUpdateParams.builder().deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            DeploymentUpdateParams.builder()
                .deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .agent("string")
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
                .environmentId("environment_id")
                .addUserMessageInitialEvent(
                    listOf(
                        BetaManagedAgentsUserMessageEventParams.Content.ofText(
                            "Where is my order #1234?"
                        )
                    )
                )
                .metadata(
                    DeploymentUpdateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .name("name")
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

        assertThat(body.agent()).contains(DeploymentUpdateParams.Agent.ofString("string"))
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
        assertThat(body.environmentId()).contains("environment_id")
        assertThat(body.initialEvents().getOrNull())
            .containsExactly(
                BetaManagedAgentsDeploymentInitialEventParams.ofUserMessage(
                    BetaManagedAgentsUserMessageEventParams.builder()
                        .addTextContent("Where is my order #1234?")
                        .build()
                )
            )
        assertThat(body.metadata())
            .contains(
                DeploymentUpdateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.name()).contains("name")
        assertThat(body.resources().getOrNull())
            .containsExactly(
                DeploymentUpdateParams.Resource.ofFile(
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
            DeploymentUpdateParams.builder().deploymentId("depl_011CZkZcDH3vPqd7xnEfwTai").build()

        val body = params._body()
    }
}
