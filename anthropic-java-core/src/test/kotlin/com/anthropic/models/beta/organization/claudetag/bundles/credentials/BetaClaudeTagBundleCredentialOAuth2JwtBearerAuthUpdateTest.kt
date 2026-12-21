package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdateTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .privateKey("private_key")
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.audience())
            .contains("audience")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.issuer())
            .contains("issuer")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.jwtLifetimeSeconds())
            .contains(0)
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.privateKey())
            .contains("private_key")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.subject())
            .contains("subject")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.tokenEndpoint())
            .contains("token_endpoint")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate.builder()
                .audience("audience")
                .issuer("issuer")
                .jwtLifetimeSeconds(0)
                .privateKey("private_key")
                .scope("scope")
                .subject("subject")
                .tokenEndpoint("token_endpoint")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthUpdate)
    }
}
