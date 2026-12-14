package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginTargetOrganizationMemberTest {

    @Test
    fun create() {
        val pluginTargetOrganizationMember =
            PluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        assertThat(pluginTargetOrganizationMember.userId())
            .isEqualTo("user_01WxYzAbCdEfGhJkMnPqRsTu")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginTargetOrganizationMember =
            PluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val roundtrippedPluginTargetOrganizationMember =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginTargetOrganizationMember),
                jacksonTypeRef<PluginTargetOrganizationMember>(),
            )

        assertThat(roundtrippedPluginTargetOrganizationMember)
            .isEqualTo(pluginTargetOrganizationMember)
    }
}
