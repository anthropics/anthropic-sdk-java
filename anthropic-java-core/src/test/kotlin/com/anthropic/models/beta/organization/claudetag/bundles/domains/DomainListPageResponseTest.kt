package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DomainListPageResponseTest {

    @Test
    fun create() {
        val domainListPageResponse =
            DomainListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(domainListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(domainListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val domainListPageResponse =
            DomainListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedDomainListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(domainListPageResponse),
                jacksonTypeRef<DomainListPageResponse>(),
            )

        assertThat(roundtrippedDomainListPageResponse).isEqualTo(domainListPageResponse)
    }
}
