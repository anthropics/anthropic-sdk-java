package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdateTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.key())
            .contains("key")
        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.scope())
            .contains("scope")
        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.subject())
            .contains("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate)
            .isEqualTo(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthUpdate)
    }
}
