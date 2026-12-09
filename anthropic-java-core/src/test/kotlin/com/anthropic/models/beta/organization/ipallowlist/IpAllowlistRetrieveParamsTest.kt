package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IpAllowlistRetrieveParamsTest {

    @Test
    fun create() {
        IpAllowlistRetrieveParams.builder().addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22).build()
    }

    @Test
    fun headers() {
        val params =
            IpAllowlistRetrieveParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "admin-ip-allowlist-2026-10-22")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = IpAllowlistRetrieveParams.builder().build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }
}
