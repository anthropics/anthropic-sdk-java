package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginComponentTest {

    @Test
    fun create() {
        val pluginComponent =
            PluginComponent.builder()
                .description("description")
                .name("review-pr")
                .type(PluginComponent.Type.SKILL)
                .build()

        assertThat(pluginComponent.description()).contains("description")
        assertThat(pluginComponent.name()).isEqualTo("review-pr")
        assertThat(pluginComponent.type()).isEqualTo(PluginComponent.Type.SKILL)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginComponent =
            PluginComponent.builder()
                .description("description")
                .name("review-pr")
                .type(PluginComponent.Type.SKILL)
                .build()

        val roundtrippedPluginComponent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginComponent),
                jacksonTypeRef<PluginComponent>(),
            )

        assertThat(roundtrippedPluginComponent).isEqualTo(pluginComponent)
    }
}
