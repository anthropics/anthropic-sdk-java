package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CredentialRetrieveParamsTest {

    @Test
    fun create() {
        CredentialRetrieveParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CredentialRetrieveParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(params._pathParam(1)).isEqualTo("apc_01SvpyRQK3nN6eH9uhRA7n1q")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            CredentialRetrieveParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "experimental-claude-tag-2026-10-21")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            CredentialRetrieveParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }
}
