package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth =
            BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth =
            BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth)
            .isEqualTo(betaClaudeTagBundleCredentialOAuth2ClientCredentialsAuth)
    }
}
