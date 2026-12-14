package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginTargetRbacGroupTest {

    @Test
    fun create() {
        val pluginTargetRbacGroup = PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        assertThat(pluginTargetRbacGroup.rbacGroupId())
            .isEqualTo("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginTargetRbacGroup = PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        val roundtrippedPluginTargetRbacGroup =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginTargetRbacGroup),
                jacksonTypeRef<PluginTargetRbacGroup>(),
            )

        assertThat(roundtrippedPluginTargetRbacGroup).isEqualTo(pluginTargetRbacGroup)
    }
}
