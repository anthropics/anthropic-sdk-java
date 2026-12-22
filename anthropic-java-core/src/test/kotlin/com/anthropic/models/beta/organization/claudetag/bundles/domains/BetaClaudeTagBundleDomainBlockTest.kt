package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainBlockTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomainBlock = BetaClaudeTagBundleDomainBlock.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainBlock = BetaClaudeTagBundleDomainBlock.builder().build()

        val roundtrippedBetaClaudeTagBundleDomainBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainBlock),
                jacksonTypeRef<BetaClaudeTagBundleDomainBlock>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainBlock)
            .isEqualTo(betaClaudeTagBundleDomainBlock)
    }
}
