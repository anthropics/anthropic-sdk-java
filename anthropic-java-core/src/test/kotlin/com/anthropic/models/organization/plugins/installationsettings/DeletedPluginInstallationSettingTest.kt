package com.anthropic.models.organization.plugins.installationsettings

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginInstallationTarget
import com.anthropic.models.organization.plugins.PluginTargetOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedPluginInstallationSettingTest {

    @Test
    fun create() {
        val deletedPluginInstallationSetting =
            DeletedPluginInstallationSetting.builder()
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .build()

        assertThat(deletedPluginInstallationSetting.pluginId())
            .isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(deletedPluginInstallationSetting.target())
            .isEqualTo(
                PluginInstallationTarget.ofOrganization(PluginTargetOrganization.builder().build())
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedPluginInstallationSetting =
            DeletedPluginInstallationSetting.builder()
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(PluginTargetOrganization.builder().build())
                .build()

        val roundtrippedDeletedPluginInstallationSetting =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedPluginInstallationSetting),
                jacksonTypeRef<DeletedPluginInstallationSetting>(),
            )

        assertThat(roundtrippedDeletedPluginInstallationSetting)
            .isEqualTo(deletedPluginInstallationSetting)
    }
}
