package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainAllowTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomainAllow = BetaClaudeTagBundleDomainAllow.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainAllow = BetaClaudeTagBundleDomainAllow.builder().build()

        val roundtrippedBetaClaudeTagBundleDomainAllow =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainAllow),
                jacksonTypeRef<BetaClaudeTagBundleDomainAllow>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainAllow)
            .isEqualTo(betaClaudeTagBundleDomainAllow)
    }
}
