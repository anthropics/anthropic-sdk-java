package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EligibilityListRetrieveParamsTest {

    @Test
    fun create() {
        EligibilityListRetrieveParams.builder()
            .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            EligibilityListRetrieveParams.builder()
                .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("elst_011CZkZEw1jJdr7oATSiWoB2")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            EligibilityListRetrieveParams.builder()
                .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .workspaceId("wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "platform-efs-attestation-2026-11-05")
                            .joinToString(","),
                    )
                    .put("anthropic-workspace-id", "wrkspc_011CZkZaBF1tNoB5wlCeusgy")
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            EligibilityListRetrieveParams.builder()
                .eligibilityListId("elst_011CZkZEw1jJdr7oATSiWoB2")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }
}
