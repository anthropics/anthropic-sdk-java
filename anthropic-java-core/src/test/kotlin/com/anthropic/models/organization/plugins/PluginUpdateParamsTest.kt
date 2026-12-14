package com.anthropic.models.organization.plugins

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginUpdateParamsTest {

    @Test
    fun create() {
        PluginUpdateParams.builder()
            .pluginId("plugin_id")
            .servedVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PluginUpdateParams.builder()
                .pluginId("plugin_id")
                .servedVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("plugin_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            PluginUpdateParams.builder()
                .pluginId("plugin_id")
                .servedVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                .build()

        val body = params._body()

        assertThat(body.servedVersionId()).isEqualTo("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
    }
}
