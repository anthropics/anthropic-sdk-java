package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CredentialListPageResponseTest {

    @Test
    fun create() {
        val credentialListPageResponse =
            CredentialListPageResponse.builder()
                .addData(
                    BetaClaudeTagBundleCredential.builder()
                        .id("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                        .addAllowedHost("api.example.com")
                        .bearerAuth(listOf(BetaClaudeTagBundleCredentialHeader.of("Authorization")))
                        .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                        .createdAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                        .displayName("Internal billing API")
                        .lastUsedAt(null)
                        .addPathPrefix("/api/v1/")
                        .readOnly(false)
                        .updatedAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(credentialListPageResponse.data())
            .containsExactly(
                BetaClaudeTagBundleCredential.builder()
                    .id("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addAllowedHost("api.example.com")
                    .bearerAuth(listOf(BetaClaudeTagBundleCredentialHeader.of("Authorization")))
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .createdAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                    .displayName("Internal billing API")
                    .lastUsedAt(null)
                    .addPathPrefix("/api/v1/")
                    .readOnly(false)
                    .updatedAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                    .build()
            )
        assertThat(credentialListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val credentialListPageResponse =
            CredentialListPageResponse.builder()
                .addData(
                    BetaClaudeTagBundleCredential.builder()
                        .id("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                        .addAllowedHost("api.example.com")
                        .bearerAuth(listOf(BetaClaudeTagBundleCredentialHeader.of("Authorization")))
                        .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                        .createdAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                        .displayName("Internal billing API")
                        .lastUsedAt(null)
                        .addPathPrefix("/api/v1/")
                        .readOnly(false)
                        .updatedAt(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedCredentialListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(credentialListPageResponse),
                jacksonTypeRef<CredentialListPageResponse>(),
            )

        assertThat(roundtrippedCredentialListPageResponse).isEqualTo(credentialListPageResponse)
    }
}
