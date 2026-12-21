package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredential =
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

        assertThat(betaClaudeTagBundleCredential.id()).isEqualTo("apc_01SvpyRQK3nN6eH9uhRA7n1q")
        assertThat(betaClaudeTagBundleCredential.allowedHosts()).containsExactly("api.example.com")
        assertThat(betaClaudeTagBundleCredential.auth())
            .isEqualTo(
                BetaClaudeTagBundleCredentialAuth.ofBearer(
                    BetaClaudeTagBundleCredentialBearerAuth.builder()
                        .addHeader(BetaClaudeTagBundleCredentialHeader.of("Authorization"))
                        .build()
                )
            )
        assertThat(betaClaudeTagBundleCredential.bundleId())
            .isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(betaClaudeTagBundleCredential.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
        assertThat(betaClaudeTagBundleCredential.displayName()).isEqualTo("Internal billing API")
        assertThat(betaClaudeTagBundleCredential.lastUsedAt()).isEmpty
        assertThat(betaClaudeTagBundleCredential.pathPrefixes().getOrNull())
            .containsExactly("/api/v1/")
        assertThat(betaClaudeTagBundleCredential.readOnly()).isEqualTo(false)
        assertThat(betaClaudeTagBundleCredential.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-12-09T18:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredential =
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

        val roundtrippedBetaClaudeTagBundleCredential =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredential),
                jacksonTypeRef<BetaClaudeTagBundleCredential>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredential)
            .isEqualTo(betaClaudeTagBundleCredential)
    }
}
