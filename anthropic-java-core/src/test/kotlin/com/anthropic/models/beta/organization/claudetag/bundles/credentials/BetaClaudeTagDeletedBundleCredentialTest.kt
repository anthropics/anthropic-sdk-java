package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagDeletedBundleCredentialTest {

    @Test
    fun create() {
        val betaClaudeTagDeletedBundleCredential =
            BetaClaudeTagDeletedBundleCredential.of("bundle_credential_id")

        assertThat(betaClaudeTagDeletedBundleCredential.bundleCredentialId())
            .isEqualTo("bundle_credential_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagDeletedBundleCredential =
            BetaClaudeTagDeletedBundleCredential.of("bundle_credential_id")

        val roundtrippedBetaClaudeTagDeletedBundleCredential =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagDeletedBundleCredential),
                jacksonTypeRef<BetaClaudeTagDeletedBundleCredential>(),
            )

        assertThat(roundtrippedBetaClaudeTagDeletedBundleCredential)
            .isEqualTo(betaClaudeTagDeletedBundleCredential)
    }
}
