package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.builder()
                .scope("scope")
                .subject("subject")
                .build()

        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.scope()).isEqualTo("scope")
        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.subject())
            .contains("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth.builder()
                .scope("scope")
                .subject("subject")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuth)
            .isEqualTo(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuth)
    }
}
