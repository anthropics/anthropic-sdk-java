package com.anthropic.models.organization.plugins.installationsettings

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InstallationSettingRemoveParamsTest {

    @Test
    fun create() {
        InstallationSettingRemoveParams.builder().pluginId("plugin_id").target("target").build()
    }

    @Test
    fun pathParams() {
        val params =
            InstallationSettingRemoveParams.builder().pluginId("plugin_id").target("target").build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        assertThat(params._pathParam(1)).isEqualTo("target")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }
}
