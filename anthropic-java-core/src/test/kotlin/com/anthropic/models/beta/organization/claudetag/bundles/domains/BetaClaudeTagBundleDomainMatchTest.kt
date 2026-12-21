package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainMatchTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomainMatch =
            BetaClaudeTagBundleDomainMatch.builder()
                .condition("condition")
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        assertThat(betaClaudeTagBundleDomainMatch.condition()).contains("condition")
        assertThat(betaClaudeTagBundleDomainMatch.hosts()).containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatch.methods().getOrNull())
            .containsExactly(BetaClaudeTagBundleDomainMethod.GET)
        assertThat(betaClaudeTagBundleDomainMatch.pathPatterns().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatch.ports().getOrNull()).containsExactly(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainMatch =
            BetaClaudeTagBundleDomainMatch.builder()
                .condition("condition")
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        val roundtrippedBetaClaudeTagBundleDomainMatch =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainMatch),
                jacksonTypeRef<BetaClaudeTagBundleDomainMatch>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainMatch)
            .isEqualTo(betaClaudeTagBundleDomainMatch)
    }
}
