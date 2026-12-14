package com.anthropic.models.organization.plugins.shares

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginShareTarget
import com.anthropic.models.organization.plugins.PluginTargetOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginShareTest {

    @Test
    fun create() {
        val pluginShare =
            PluginShare.builder()
                .grantedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .build()

        assertThat(pluginShare.grantedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(pluginShare.pluginId()).isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(pluginShare.target())
            .isEqualTo(PluginShareTarget.ofOrganization(PluginTargetOrganization.builder().build()))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginShare =
            PluginShare.builder()
                .grantedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .build()

        val roundtrippedPluginShare =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginShare),
                jacksonTypeRef<PluginShare>(),
            )

        assertThat(roundtrippedPluginShare).isEqualTo(pluginShare)
    }
}
