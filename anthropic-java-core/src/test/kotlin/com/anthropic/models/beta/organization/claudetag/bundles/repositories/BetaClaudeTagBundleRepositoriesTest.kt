package com.anthropic.models.beta.organization.claudetag.bundles.repositories

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundleRepositoriesTest {

    @Test
    fun create() {
        val betaClaudeTagBundleRepositories =
            BetaClaudeTagBundleRepositories.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addReadOnlyRepository("acme/docs")
                .addRepository("acme/api")
                .addRepository("acme-labs/*")
                .build()

        assertThat(betaClaudeTagBundleRepositories.bundleId())
            .isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(betaClaudeTagBundleRepositories.readOnlyRepositories())
            .containsExactly("acme/docs")
        assertThat(betaClaudeTagBundleRepositories.repositories())
            .containsExactly("acme/api", "acme-labs/*")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundleRepositories =
            BetaClaudeTagBundleRepositories.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addReadOnlyRepository("acme/docs")
                .addRepository("acme/api")
                .addRepository("acme-labs/*")
                .build()

        val roundtrippedBetaClaudeTagBundleRepositories =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundleRepositories),
                jacksonTypeRef<BetaClaudeTagBundleRepositories>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundleRepositories)
            .isEqualTo(betaClaudeTagBundleRepositories)
    }
}
