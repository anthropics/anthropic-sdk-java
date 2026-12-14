package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginUserActorTest {

    @Test
    fun create() {
        val pluginUserActor =
            PluginUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        assertThat(pluginUserActor.emailAddress()).contains("user@example.com")
        assertThat(pluginUserActor.userId()).isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginUserActor =
            PluginUserActor.builder()
                .emailAddress("user@example.com")
                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .build()

        val roundtrippedPluginUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginUserActor),
                jacksonTypeRef<PluginUserActor>(),
            )

        assertThat(roundtrippedPluginUserActor).isEqualTo(pluginUserActor)
    }
}
