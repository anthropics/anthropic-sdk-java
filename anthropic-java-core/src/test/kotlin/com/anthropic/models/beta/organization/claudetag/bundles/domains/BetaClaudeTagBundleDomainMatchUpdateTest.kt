package com.anthropic.models.beta.organization.claudetag.bundles.domains

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleDomainMatchUpdateTest {

    @Test
    fun create() {
        val betaClaudeTagBundleDomainMatchUpdate =
            BetaClaudeTagBundleDomainMatchUpdate.builder()
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        assertThat(betaClaudeTagBundleDomainMatchUpdate.hosts().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchUpdate.methods().getOrNull())
            .containsExactly(BetaClaudeTagBundleDomainMethod.GET)
        assertThat(betaClaudeTagBundleDomainMatchUpdate.pathPatterns().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchUpdate.ports().getOrNull()).containsExactly(0)
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaClaudeTagBundleDomainMatchUpdate =
            BetaClaudeTagBundleDomainMatchUpdate.builder().build()

        val betaClaudeTagBundleDomainMatchUpdate =
            baseBetaClaudeTagBundleDomainMatchUpdate
                .toBuilder()
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        assertThat(betaClaudeTagBundleDomainMatchUpdate.hosts().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchUpdate.methods().getOrNull())
            .containsExactly(BetaClaudeTagBundleDomainMethod.GET)
        assertThat(betaClaudeTagBundleDomainMatchUpdate.pathPatterns().getOrNull())
            .containsExactly("string")
        assertThat(betaClaudeTagBundleDomainMatchUpdate.ports().getOrNull()).containsExactly(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleDomainMatchUpdate =
            BetaClaudeTagBundleDomainMatchUpdate.builder()
                .addHost("string")
                .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                .addPathPattern("string")
                .addPort(0)
                .build()

        val roundtrippedBetaClaudeTagBundleDomainMatchUpdate =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleDomainMatchUpdate),
                jacksonTypeRef<BetaClaudeTagBundleDomainMatchUpdate>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleDomainMatchUpdate)
            .isEqualTo(betaClaudeTagBundleDomainMatchUpdate)
    }
}
