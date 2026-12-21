package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DomainUpdateParamsTest {

    @Test
    fun create() {
        DomainUpdateParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .action(BetaClaudeTagBundleDomainAllow.builder().build())
            .match(
                BetaClaudeTagBundleDomainMatchUpdate.builder()
                    .addHost("example.com")
                    .addHost("*.example.com")
                    .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                    .addPathPattern("string")
                    .addPort(0)
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            DomainUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(params._pathParam(1)).isEqualTo("apr_01SvpyRQK3nN6eH9uhRA7n1q")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            DomainUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(
                    BetaClaudeTagBundleDomainMatchUpdate.builder()
                        .addHost("example.com")
                        .addHost("*.example.com")
                        .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                        .addPathPattern("string")
                        .addPort(0)
                        .build()
                )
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
            DomainUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            DomainUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(
                    BetaClaudeTagBundleDomainMatchUpdate.builder()
                        .addHost("example.com")
                        .addHost("*.example.com")
                        .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                        .addPathPattern("string")
                        .addPort(0)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.action())
            .contains(
                BetaClaudeTagBundleDomainAction.ofAllow(
                    BetaClaudeTagBundleDomainAllow.builder().build()
                )
            )
        assertThat(body.match())
            .contains(
                BetaClaudeTagBundleDomainMatchUpdate.builder()
                    .addHost("example.com")
                    .addHost("*.example.com")
                    .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                    .addPathPattern("string")
                    .addPort(0)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DomainUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .build()

        val body = params._body()
    }
}
