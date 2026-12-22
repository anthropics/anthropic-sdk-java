package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialGcpIapAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialGcpIapAuth =
            BetaClaudeTagBundleCredentialGcpIapAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialGcpIapAuth =
            BetaClaudeTagBundleCredentialGcpIapAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialGcpIapAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialGcpIapAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialGcpIapAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialGcpIapAuth)
            .isEqualTo(betaClaudeTagBundleCredentialGcpIapAuth)
    }
}
