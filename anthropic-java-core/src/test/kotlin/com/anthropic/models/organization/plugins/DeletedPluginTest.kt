package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedPluginTest {

    @Test
    fun create() {
        val deletedPlugin =
            DeletedPlugin.builder()
                .id("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        assertThat(deletedPlugin.id()).isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(deletedPlugin.pluginId()).isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedPlugin =
            DeletedPlugin.builder()
                .id("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        val roundtrippedDeletedPlugin =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedPlugin),
                jacksonTypeRef<DeletedPlugin>(),
            )

        assertThat(roundtrippedDeletedPlugin).isEqualTo(deletedPlugin)
    }
}
