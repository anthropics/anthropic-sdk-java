package com.anthropic.models.beta.organization.claudetag.bundles.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaClaudeTagBundlePluginsTest {

    @Test
    fun create() {
        val betaClaudeTagBundlePlugins =
            BetaClaudeTagBundlePlugins.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        assertThat(betaClaudeTagBundlePlugins.bundleId()).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        assertThat(betaClaudeTagBundlePlugins.pluginIds())
            .containsExactly("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaClaudeTagBundlePlugins =
            BetaClaudeTagBundlePlugins.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        val roundtrippedBetaClaudeTagBundlePlugins =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaClaudeTagBundlePlugins),
                jacksonTypeRef<BetaClaudeTagBundlePlugins>(),
            )

        assertThat(roundtrippedBetaClaudeTagBundlePlugins).isEqualTo(betaClaudeTagBundlePlugins)
    }
}
