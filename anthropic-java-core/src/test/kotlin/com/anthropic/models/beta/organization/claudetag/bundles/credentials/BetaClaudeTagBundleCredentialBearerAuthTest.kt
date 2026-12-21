package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialBearerAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialBearerAuth =
            BetaClaudeTagBundleCredentialBearerAuth.builder()
                .addHeader(BetaClaudeTagBundleCredentialHeader.of("name"))
                .build()

        assertThat(betaClaudeTagBundleCredentialBearerAuth.headers())
            .containsExactly(BetaClaudeTagBundleCredentialHeader.of("name"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialBearerAuth =
            BetaClaudeTagBundleCredentialBearerAuth.builder()
                .addHeader(BetaClaudeTagBundleCredentialHeader.of("name"))
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialBearerAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleCredentialBearerAuth),
                jacksonTypeRef<BetaClaudeTagBundleCredentialBearerAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialBearerAuth)
            .isEqualTo(betaClaudeTagBundleCredentialBearerAuth)
    }
}
