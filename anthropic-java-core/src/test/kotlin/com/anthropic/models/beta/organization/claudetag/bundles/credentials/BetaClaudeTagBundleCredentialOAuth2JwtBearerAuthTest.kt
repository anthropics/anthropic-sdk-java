package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuth =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.audience())
            .isEqualTo("audience")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.issuer()).isEqualTo("issuer")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.jwtLifetimeSeconds())
            .isEqualTo(0)
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.subject()).contains("subject")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth.tokenEndpoint())
            .isEqualTo("token_endpoint")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuth =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuth)
            .isEqualTo(betaClaudeTagBundleCredentialOAuth2JwtBearerAuth)
    }
}
