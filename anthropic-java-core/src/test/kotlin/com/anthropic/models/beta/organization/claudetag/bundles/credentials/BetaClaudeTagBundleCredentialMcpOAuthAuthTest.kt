package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialMcpOAuthAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialMcpOAuthAuth =
            BetaClaudeTagBundleCredentialMcpOAuthAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialMcpOAuthAuth =
            BetaClaudeTagBundleCredentialMcpOAuthAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialMcpOAuthAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialMcpOAuthAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialMcpOAuthAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialMcpOAuthAuth)
            .isEqualTo(betaClaudeTagBundleCredentialMcpOAuthAuth)
    }
}
