package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialHeaderParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialHeaderParam =
            BetaClaudeTagBundleCredentialHeaderParam.builder().name("name").value("value").build()

        assertThat(betaClaudeTagBundleCredentialHeaderParam.name()).isEqualTo("name")
        assertThat(betaClaudeTagBundleCredentialHeaderParam.value()).isEqualTo("value")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialHeaderParam =
            BetaClaudeTagBundleCredentialHeaderParam.builder().name("name").value("value").build()

        val roundtrippedBetaClaudeTagBundleCredentialHeaderParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialHeaderParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialHeaderParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialHeaderParam)
            .isEqualTo(betaClaudeTagBundleCredentialHeaderParam)
    }
}
