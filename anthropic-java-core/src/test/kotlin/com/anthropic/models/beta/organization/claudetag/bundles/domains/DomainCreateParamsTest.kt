package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DomainCreateParamsTest {

    @Test
    fun create() {
        DomainCreateParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .action(BetaClaudeTagBundleDomainAllow.builder().build())
            .match(
                BetaClaudeTagBundleDomainMatchParam.builder()
                    .addHost("example.com")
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
            DomainCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(BetaClaudeTagBundleDomainMatchParam.builder().addHost("example.com").build())
                .build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            DomainCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(
                    BetaClaudeTagBundleDomainMatchParam.builder()
                        .addHost("example.com")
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
            DomainCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(BetaClaudeTagBundleDomainMatchParam.builder().addHost("example.com").build())
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            DomainCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(
                    BetaClaudeTagBundleDomainMatchParam.builder()
                        .addHost("example.com")
                        .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                        .addPathPattern("string")
                        .addPort(0)
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.action())
            .isEqualTo(
                BetaClaudeTagBundleDomainAction.ofAllow(
                    BetaClaudeTagBundleDomainAllow.builder().build()
                )
            )
        assertThat(body.match())
            .isEqualTo(
                BetaClaudeTagBundleDomainMatchParam.builder()
                    .addHost("example.com")
                    .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                    .addPathPattern("string")
                    .addPort(0)
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            DomainCreateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .match(BetaClaudeTagBundleDomainMatchParam.builder().addHost("example.com").build())
                .build()

        val body = params._body()

        assertThat(body.action())
            .isEqualTo(
                BetaClaudeTagBundleDomainAction.ofAllow(
                    BetaClaudeTagBundleDomainAllow.builder().build()
                )
            )
        assertThat(body.match())
            .isEqualTo(BetaClaudeTagBundleDomainMatchParam.builder().addHost("example.com").build())
    }
}
