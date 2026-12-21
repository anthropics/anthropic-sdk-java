package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagDeletedBundleDomainTest {

    @Test
    fun create() {
        val betaClaudeTagDeletedBundleDomain =
            BetaClaudeTagDeletedBundleDomain.of("bundle_domain_id")

        assertThat(betaClaudeTagDeletedBundleDomain.bundleDomainId()).isEqualTo("bundle_domain_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagDeletedBundleDomain =
            BetaClaudeTagDeletedBundleDomain.of("bundle_domain_id")

        val roundtrippedBetaClaudeTagDeletedBundleDomain =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagDeletedBundleDomain),
                jacksonTypeRef<BetaClaudeTagDeletedBundleDomain>(),
            )

        assertThat(roundtrippedBetaClaudeTagDeletedBundleDomain)
            .isEqualTo(betaClaudeTagDeletedBundleDomain)
    }
}
