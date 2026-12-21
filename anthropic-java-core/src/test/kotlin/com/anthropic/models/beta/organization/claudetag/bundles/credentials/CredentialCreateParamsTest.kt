package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CredentialCreateParamsTest {

    @Test
    fun create() {
        CredentialCreateParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .addAllowedHost("api.example.com")
            .bearerAuth(
                listOf(
                    BetaClaudeTagBundleCredentialHeaderParam.builder()
                        .name("Authorization")
                        .value("Bearer YOUR_TOKEN")
                        .build()
                )
            )
            .displayName("Internal billing API")
            .addPathPrefix("string")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            CredentialCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addAllowedHost("api.example.com")
                .bearerAuth(
                    listOf(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("Authorization")
                            .value("Bearer YOUR_TOKEN")
                            .build()
                    )
                )
                .displayName("Internal billing API")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            CredentialCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addAllowedHost("api.example.com")
                .bearerAuth(
                    listOf(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("Authorization")
                            .value("Bearer YOUR_TOKEN")
                            .build()
                    )
                )
                .displayName("Internal billing API")
                .addPathPrefix("string")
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
            CredentialCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addAllowedHost("api.example.com")
                .bearerAuth(
                    listOf(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("Authorization")
                            .value("Bearer YOUR_TOKEN")
                            .build()
                    )
                )
                .displayName("Internal billing API")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            CredentialCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addAllowedHost("api.example.com")
                .bearerAuth(
                    listOf(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("Authorization")
                            .value("Bearer YOUR_TOKEN")
                            .build()
                    )
                )
                .displayName("Internal billing API")
                .addPathPrefix("string")
                .build()

        val body = params._body()

        assertThat(body.allowedHosts()).containsExactly("api.example.com")
        assertThat(body.auth())
            .isEqualTo(
                BetaClaudeTagBundleCredentialAuthParam.ofBearer(
                    BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                        .addHeader(
                            BetaClaudeTagBundleCredentialHeaderParam.builder()
                                .name("Authorization")
                                .value("Bearer YOUR_TOKEN")
                                .build()
                        )
                        .build()
                )
            )
        assertThat(body.displayName()).isEqualTo("Internal billing API")
        assertThat(body.pathPrefixes().getOrNull()).containsExactly("string")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            CredentialCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addAllowedHost("api.example.com")
                .bearerAuth(
                    listOf(
                        BetaClaudeTagBundleCredentialHeaderParam.builder()
                            .name("Authorization")
                            .value("Bearer YOUR_TOKEN")
                            .build()
                    )
                )
                .displayName("Internal billing API")
                .build()

        val body = params._body()

        assertThat(body.allowedHosts()).containsExactly("api.example.com")
        assertThat(body.auth())
            .isEqualTo(
                BetaClaudeTagBundleCredentialAuthParam.ofBearer(
                    BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                        .addHeader(
                            BetaClaudeTagBundleCredentialHeaderParam.builder()
                                .name("Authorization")
                                .value("Bearer YOUR_TOKEN")
                                .build()
                        )
                        .build()
                )
            )
        assertThat(body.displayName()).isEqualTo("Internal billing API")
    }
}
