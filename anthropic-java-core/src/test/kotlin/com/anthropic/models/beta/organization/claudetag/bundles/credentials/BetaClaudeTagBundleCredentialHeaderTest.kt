package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialHeaderTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialHeader = BetaClaudeTagBundleCredentialHeader.of("name")

        assertThat(betaClaudeTagBundleCredentialHeader.name()).isEqualTo("name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialHeader = BetaClaudeTagBundleCredentialHeader.of("name")

        val roundtrippedBetaClaudeTagBundleCredentialHeader =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialHeader),
                jacksonTypeRef<BetaClaudeTagBundleCredentialHeader>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialHeader)
            .isEqualTo(betaClaudeTagBundleCredentialHeader)
    }
}
