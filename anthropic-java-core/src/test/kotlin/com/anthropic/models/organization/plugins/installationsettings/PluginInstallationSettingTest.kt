package com.anthropic.models.organization.plugins.installationsettings

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import com.anthropic.models.organization.plugins.PluginInstallationTarget
import com.anthropic.models.organization.plugins.PluginTargetOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginInstallationSettingTest {

    @Test
    fun create() {
        val pluginInstallationSetting =
            PluginInstallationSetting.builder()
                .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .build()

        assertThat(pluginInstallationSetting.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(pluginInstallationSetting.installationPreference())
            .isEqualTo(PluginInstallationPreference.AUTO_INSTALL)
        assertThat(pluginInstallationSetting.pluginId())
            .isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(pluginInstallationSetting.target())
            .isEqualTo(
                PluginInstallationTarget.ofOrganization(PluginTargetOrganization.builder().build())
            )
        assertThat(pluginInstallationSetting.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginInstallationSetting =
            PluginInstallationSetting.builder()
                .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .updatedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .build()

        val roundtrippedPluginInstallationSetting =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginInstallationSetting),
                jacksonTypeRef<PluginInstallationSetting>(),
            )

        assertThat(roundtrippedPluginInstallationSetting).isEqualTo(pluginInstallationSetting)
    }
}
