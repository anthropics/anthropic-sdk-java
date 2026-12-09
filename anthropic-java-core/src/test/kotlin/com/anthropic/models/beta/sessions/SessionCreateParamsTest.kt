package com.anthropic.models.beta.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.BetaCurrency
import com.anthropic.models.beta.BetaMonetaryAmount
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserMessageEventParams
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SessionCreateParamsTest {

    @Test
    fun create() {
        SessionCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .agent("agent_011CZkYpogX7uDKUyvBTophP")
            .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
            .asyncTools(BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build())
            .budget(
                BetaManagedAgentsBudgetLimit.of(
                    BetaMonetaryAmount.builder().amount("2500").currency(BetaCurrency.USD).build()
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
    }

    @Test
    fun headers() {
        val params =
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
            SessionCreateParams.builder()
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(SessionCreateParams.Agent.ofString("agent_011CZkYpogX7uDKUyvBTophP"))
        assertThat(body.environmentId()).isEqualTo("env_011CZkZ9X2dpNyB7HsEFoRfW")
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
        assertThat(body.initialEvents().getOrNull())
            .containsExactly(
                SessionCreateParams.InitialEvent.ofUserMessage(
                    BetaManagedAgentsUserMessageEventParams.builder()
                        .addTextContent("Where is my order #1234?")
                        .build()
                )
            )
        assertThat(body.metadata())
            .contains(
                SessionCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.resources().getOrNull())
            .containsExactly(
                SessionCreateParams.Resource.ofFile(
                    BetaManagedAgentsFileResourceParams.builder()
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .mountPath("/uploads/receipt.pdf")
                        .build()
                )
            )
        assertThat(body.title()).contains("Order #1234 inquiry")
        assertThat(body.vaultIds().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            SessionCreateParams.builder()
                .agent("agent_011CZkYpogX7uDKUyvBTophP")
                .environmentId("env_011CZkZ9X2dpNyB7HsEFoRfW")
                .build()

        val body = params._body()

        assertThat(body.agent())
            .isEqualTo(SessionCreateParams.Agent.ofString("agent_011CZkYpogX7uDKUyvBTophP"))
        assertThat(body.environmentId()).isEqualTo("env_011CZkZ9X2dpNyB7HsEFoRfW")
    }
}
