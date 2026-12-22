package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialBasicAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialBasicAuth =
            BetaClaudeTagBundleCredentialBasicAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialBasicAuth =
            BetaClaudeTagBundleCredentialBasicAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialBasicAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialBasicAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialBasicAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialBasicAuth)
            .isEqualTo(betaClaudeTagBundleCredentialBasicAuth)
    }
}
