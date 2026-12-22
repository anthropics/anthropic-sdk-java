package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialBearerAuthParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialBearerAuthParam =
            BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                .addHeader(
                    BetaClaudeTagBundleCredentialHeaderParam.builder()
                        .name("name")
                        .value("value")
                        .build()
                )
                .build()

        assertThat(betaClaudeTagBundleCredentialBearerAuthParam.headers())
            .containsExactly(
                BetaClaudeTagBundleCredentialHeaderParam.builder()
                    .name("name")
                    .value("value")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialBearerAuthParam =
            BetaClaudeTagBundleCredentialBearerAuthParam.builder()
                .addHeader(
                    BetaClaudeTagBundleCredentialHeaderParam.builder()
                        .name("name")
                        .value("value")
                        .build()
                )
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialBearerAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialBearerAuthParam),
                jacksonTypeRef<BetaClaudeTagBundleCredentialBearerAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialBearerAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialBearerAuthParam)
    }
}
