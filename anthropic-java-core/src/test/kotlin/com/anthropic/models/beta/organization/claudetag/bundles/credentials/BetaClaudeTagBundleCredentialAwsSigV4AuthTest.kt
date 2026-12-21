package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialAwsSigV4AuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialAwsSigV4Auth =
            BetaClaudeTagBundleCredentialAwsSigV4Auth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialAwsSigV4Auth =
            BetaClaudeTagBundleCredentialAwsSigV4Auth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialAwsSigV4Auth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialAwsSigV4Auth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialAwsSigV4Auth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialAwsSigV4Auth)
            .isEqualTo(betaClaudeTagBundleCredentialAwsSigV4Auth)
    }
}
