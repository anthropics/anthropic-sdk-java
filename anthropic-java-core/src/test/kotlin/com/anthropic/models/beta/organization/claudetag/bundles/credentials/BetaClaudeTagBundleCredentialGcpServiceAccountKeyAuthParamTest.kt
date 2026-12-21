package com.anthropic.models.beta.organization.claudetag.bundles.credentials

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.key())
            .isEqualTo("key")
        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.scope())
            .isEqualTo("scope")
        assertThat(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.subject())
            .contains("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam =
            BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam.builder()
                .key("key")
                .scope("scope")
                .subject("subject")
                .build()

        val roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam
                ),
                jacksonTypeRef<BetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam)
            .isEqualTo(betaClaudeTagBundleCredentialGcpServiceAccountKeyAuthParam)
    }
}
