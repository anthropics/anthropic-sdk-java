package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginApiActorTest {

    @Test
    fun create() {
        val pluginApiActor = PluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz")

        assertThat(pluginApiActor.apiKeyId()).isEqualTo("apikey_01BcDeFgHjKmNpQrStUvWxYz")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginApiActor = PluginApiActor.of("apikey_01BcDeFgHjKmNpQrStUvWxYz")

        val roundtrippedPluginApiActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginApiActor),
                jacksonTypeRef<PluginApiActor>(),
            )

        assertThat(roundtrippedPluginApiActor).isEqualTo(pluginApiActor)
    }
}
