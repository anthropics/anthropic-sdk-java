package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.builder()
                .audience("audience")
                .issuer("issuer")
                .privateKey("private_key")
                .tokenEndpoint("token_endpoint")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .build()

        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.audience())
            .isEqualTo("audience")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.issuer())
            .isEqualTo("issuer")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.privateKey())
            .isEqualTo("private_key")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.tokenEndpoint())
            .isEqualTo("token_endpoint")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.jwtLifetimeSeconds())
            .contains(0)
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.scope()).contains("scope")
        assertThat(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.subject())
            .contains("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam =
            BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam.builder()
                .audience("audience")
                .issuer("issuer")
                .privateKey("private_key")
                .tokenEndpoint("token_endpoint")
                .jwtLifetimeSeconds(0)
                .scope("scope")
                .subject("subject")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialOAuth2JwtBearerAuthParam)
    }
}
