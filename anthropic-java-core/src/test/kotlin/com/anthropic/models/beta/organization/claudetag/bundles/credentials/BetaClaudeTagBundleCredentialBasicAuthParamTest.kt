package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialBasicAuthParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialBasicAuthParam =
            BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                .password("password")
                .username("username")
                .build()

        assertThat(betaClaudeTagBundleCredentialBasicAuthParam.password()).isEqualTo("password")
        assertThat(betaClaudeTagBundleCredentialBasicAuthParam.username()).isEqualTo("username")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialBasicAuthParam =
            BetaClaudeTagBundleCredentialBasicAuthParam.builder()
                .password("password")
                .username("username")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialBasicAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialBasicAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialBasicAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialBasicAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialBasicAuthParam)
    }
}
