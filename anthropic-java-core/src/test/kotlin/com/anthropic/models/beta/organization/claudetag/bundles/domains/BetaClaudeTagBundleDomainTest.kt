package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomain =
            BetaClaudeTagBundleDomain.builder()
                .id("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .createdAt(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
                .match(
                    BetaClaudeTagBundleDomainMatch.builder()
                        .condition(null)
                        .addHost("example.com")
                        .methods(
                            listOf(
                                BetaClaudeTagBundleDomainMethod.GET,
                                BetaClaudeTagBundleDomainMethod.HEAD,
                                BetaClaudeTagBundleDomainMethod.OPTIONS,
                            )
                        )
                        .addPathPattern("^/docs(/|\$)")
                        .addPort(443)
                        .build()
                )
                .readOnly(false)
                .updatedAt(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
                .build()

        assertThat(betaClaudeTagBundleDomain.id()).isEqualTo("apr_01SvpyRQK3nN6eH9uhRA7n1q")
        assertThat(betaClaudeTagBundleDomain.action())
            .isEqualTo(
                BetaClaudeTagBundleDomainAction.ofAllow(
                    BetaClaudeTagBundleDomainAllow.builder().build()
                )
            )
        assertThat(betaClaudeTagBundleDomain.bundleId()).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(betaClaudeTagBundleDomain.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
        assertThat(betaClaudeTagBundleDomain.match())
            .isEqualTo(
                BetaClaudeTagBundleDomainMatch.builder()
                    .condition(null)
                    .addHost("example.com")
                    .methods(
                        listOf(
                            BetaClaudeTagBundleDomainMethod.GET,
                            BetaClaudeTagBundleDomainMethod.HEAD,
                            BetaClaudeTagBundleDomainMethod.OPTIONS,
                        )
                    )
                    .addPathPattern("^/docs(/|\$)")
                    .addPort(443)
                    .build()
            )
        assertThat(betaClaudeTagBundleDomain.readOnly()).isEqualTo(false)
        assertThat(betaClaudeTagBundleDomain.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomain =
            BetaClaudeTagBundleDomain.builder()
                .id("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                .action(BetaClaudeTagBundleDomainAllow.builder().build())
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .createdAt(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
                .match(
                    BetaClaudeTagBundleDomainMatch.builder()
                        .condition(null)
                        .addHost("example.com")
                        .methods(
                            listOf(
                                BetaClaudeTagBundleDomainMethod.GET,
                                BetaClaudeTagBundleDomainMethod.HEAD,
                                BetaClaudeTagBundleDomainMethod.OPTIONS,
                            )
                        )
                        .addPathPattern("^/docs(/|\$)")
                        .addPort(443)
                        .build()
                )
                .readOnly(false)
                .updatedAt(OffsetDateTime.parse("2026-12-01T17:00:00Z"))
                .build()

        val roundtrippedBetaClaudeTagBundleDomain =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomain),
                jacksonTypeRef<BetaClaudeTagBundleDomain>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomain).isEqualTo(betaClaudeTagBundleDomain)
    }
}
