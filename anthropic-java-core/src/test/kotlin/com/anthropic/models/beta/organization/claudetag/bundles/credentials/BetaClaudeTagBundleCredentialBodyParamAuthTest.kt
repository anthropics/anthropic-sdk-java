package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialBodyParamAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialBodyParamAuth =
            BetaClaudeTagBundleCredentialBodyParamAuth.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialBodyParamAuth =
            BetaClaudeTagBundleCredentialBodyParamAuth.builder().build()

        val roundtrippedBetaClaudeTagBundleCredentialBodyParamAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialBodyParamAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialBodyParamAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialBodyParamAuth)
            .isEqualTo(betaClaudeTagBundleCredentialBodyParamAuth)
    }
}
