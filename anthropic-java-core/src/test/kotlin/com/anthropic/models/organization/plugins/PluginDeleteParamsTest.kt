package com.anthropic.models.organization.plugins

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginDeleteParamsTest {

    @Test
    fun create() {
        PluginDeleteParams.builder().pluginId("plugin_id").build()
    }

    @Test
    fun pathParams() {
        val params = PluginDeleteParams.builder().pluginId("plugin_id").build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
