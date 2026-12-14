package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginNameTakenErrorDetailsTest {

    @Test
    fun create() {
        val pluginNameTakenErrorDetails =
            PluginNameTakenErrorDetails.builder().pluginId("plugin_id").build()

        assertThat(pluginNameTakenErrorDetails.pluginId()).contains("plugin_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginNameTakenErrorDetails =
            PluginNameTakenErrorDetails.builder().pluginId("plugin_id").build()

        val roundtrippedPluginNameTakenErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginNameTakenErrorDetails),
                jacksonTypeRef<PluginNameTakenErrorDetails>(),
            )

        assertThat(roundtrippedPluginNameTakenErrorDetails).isEqualTo(pluginNameTakenErrorDetails)
    }
}
