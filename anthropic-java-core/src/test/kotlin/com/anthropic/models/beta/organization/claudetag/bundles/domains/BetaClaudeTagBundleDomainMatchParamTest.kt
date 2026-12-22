package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainMatchParamTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomainMatchParam =
            BetaClaudeTagBundleDomainMatchParam.builder()
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        assertThat(betaClaudeTagBundleDomainMatchParam.hosts()).containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchParam.methods().getOrNull())
            .containsExactly(BetaClaudeTagBundleDomainMethod.GET)
        assertThat(betaClaudeTagBundleDomainMatchParam.pathPatterns().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchParam.ports().getOrNull()).containsExactly(0)
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaClaudeTagBundleDomainMatchParam =
            BetaClaudeTagBundleDomainMatchParam.builder().addHost("string").build()

        val betaClaudeTagBundleDomainMatchParam =
            baseBetaClaudeTagBundleDomainMatchParam
                .toBuilder()
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        assertThat(betaClaudeTagBundleDomainMatchParam.methods().getOrNull())
            .containsExactly(BetaClaudeTagBundleDomainMethod.GET)
        assertThat(betaClaudeTagBundleDomainMatchParam.pathPatterns().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchParam.ports().getOrNull()).containsExactly(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainMatchParam =
            BetaClaudeTagBundleDomainMatchParam.builder()
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        val roundtrippedBetaClaudeTagBundleDomainMatchParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainMatchParam),
                jacksonTypeRef<BetaClaudeTagBundleDomainMatchParam>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainMatchParam)
            .isEqualTo(betaClaudeTagBundleDomainMatchParam)
    }
}
