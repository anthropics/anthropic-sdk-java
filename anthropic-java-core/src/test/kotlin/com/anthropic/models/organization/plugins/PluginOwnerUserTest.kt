package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginOwnerUserTest {

    @Test
    fun create() {
        val pluginOwnerUser = PluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        assertThat(pluginOwnerUser.userId()).isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginOwnerUser = PluginOwnerUser.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val roundtrippedPluginOwnerUser =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginOwnerUser),
                jacksonTypeRef<PluginOwnerUser>(),
            )

        assertThat(roundtrippedPluginOwnerUser).isEqualTo(pluginOwnerUser)
    }
}
