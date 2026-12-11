package com.anthropic.models.beta.organization.claudetag.bundles.repositories

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RepositoryUpdateParamsTest {

    @Test
    fun create() {
        RepositoryUpdateParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .addReadOnlyRepository("acme/docs")
            .addRepository("acme/api")
            .addRepository("acme-labs/*")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            RepositoryUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            RepositoryUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addReadOnlyRepository("acme/docs")
                .addRepository("acme/api")
                .addRepository("acme-labs/*")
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
            RepositoryUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            RepositoryUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addReadOnlyRepository("acme/docs")
                .addRepository("acme/api")
                .addRepository("acme-labs/*")
                .build()

        val body = params._body()

        assertThat(body.readOnlyRepositories().getOrNull()).containsExactly("acme/docs")
        assertThat(body.repositories().getOrNull()).containsExactly("acme/api", "acme-labs/*")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            RepositoryUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        val body = params._body()
    }
}
