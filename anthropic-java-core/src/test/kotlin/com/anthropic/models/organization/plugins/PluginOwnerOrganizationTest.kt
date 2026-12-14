package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginOwnerOrganizationTest {

    @Test
    fun create() {
        val pluginOwnerOrganization = PluginOwnerOrganization.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginOwnerOrganization = PluginOwnerOrganization.builder().build()

        val roundtrippedPluginOwnerOrganization =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginOwnerOrganization),
                jacksonTypeRef<PluginOwnerOrganization>(),
            )

        assertThat(roundtrippedPluginOwnerOrganization).isEqualTo(pluginOwnerOrganization)
    }
}
