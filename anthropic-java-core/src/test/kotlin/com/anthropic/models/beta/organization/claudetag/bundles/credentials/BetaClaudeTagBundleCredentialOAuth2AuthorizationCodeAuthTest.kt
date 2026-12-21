package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth =
            BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth =
            BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth)
            .isEqualTo(betaClaudeTagBundleCredentialOAuth2AuthorizationCodeAuth)
    }
}
