package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialAnthropicOidcAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialAnthropicOidcAuth =
            BetaClaudeTagBundleCredentialAnthropicOidcAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAnthropicOidcAuth =
            BetaClaudeTagBundleCredentialAnthropicOidcAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialAnthropicOidcAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAnthropicOidcAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAnthropicOidcAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAnthropicOidcAuth)
            .isEqualTo(betaClaudeTagBundleCredentialAnthropicOidcAuth)
    }
}
