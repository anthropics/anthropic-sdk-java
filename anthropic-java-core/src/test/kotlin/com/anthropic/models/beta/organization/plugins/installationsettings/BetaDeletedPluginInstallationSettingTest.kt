package com.anthropic.models.beta.organization.plugins.installationsettings

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationTarget
import com.anthropic.models.beta.organization.plugins.BetaPluginTargetOrganization
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedPluginInstallationSettingTest {

    @Test
    fun create() {
        val betaDeletedPluginInstallationSetting =
            BetaDeletedPluginInstallationSetting.builder()
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(BetaPluginTargetOrganization.builder().build())
                .build()

        assertThat(betaDeletedPluginInstallationSetting.pluginId())
            .isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(betaDeletedPluginInstallationSetting.target())
            .isEqualTo(
                BetaPluginInstallationTarget.ofOrganization(
                    BetaPluginTargetOrganization.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedPluginInstallationSetting =
            BetaDeletedPluginInstallationSetting.builder()
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .target(BetaPluginTargetOrganization.builder().build())
                .build()

        val roundtrippedBetaDeletedPluginInstallationSetting =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedPluginInstallationSetting),
                jacksonTypeRef<BetaDeletedPluginInstallationSetting>(),
            )

        assertThat(roundtrippedBetaDeletedPluginInstallationSetting)
            .isEqualTo(betaDeletedPluginInstallationSetting)
    }
}
