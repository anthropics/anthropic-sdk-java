package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginTargetOrganizationTest {

    @Test
    fun create() {
        val pluginTargetOrganization = PluginTargetOrganization.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginTargetOrganization = PluginTargetOrganization.builder().build()

        val roundtrippedPluginTargetOrganization =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginTargetOrganization),
                jacksonTypeRef<PluginTargetOrganization>(),
            )

        assertThat(roundtrippedPluginTargetOrganization).isEqualTo(pluginTargetOrganization)
    }
}
