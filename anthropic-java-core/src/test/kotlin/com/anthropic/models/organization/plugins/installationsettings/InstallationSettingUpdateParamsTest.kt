package com.anthropic.models.organization.plugins.installationsettings

import com.anthropic.models.organization.plugins.PluginInstallationPreference
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InstallationSettingUpdateParamsTest {

    @Test
    fun create() {
        InstallationSettingUpdateParams.builder()
            .pluginId("plugin_id")
            .target("target")
            .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        assertThat(params._pathParam(1)).isEqualTo("target")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            InstallationSettingUpdateParams.builder()
                .pluginId("plugin_id")
                .target("target")
                .installationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.installationPreference())
            .isEqualTo(PluginInstallationPreference.AUTO_INSTALL)
    }
}
