package com.anthropic.models.organization.plugins

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class PluginShareTargetTest {

    @Test
    fun ofOrganization() {
        val organization = PluginTargetOrganization.builder().build()

        val pluginShareTarget = PluginShareTarget.ofOrganization(organization)

        assertThat(presentVariants(pluginShareTarget))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginShareTarget =
            PluginShareTarget.ofOrganization(PluginTargetOrganization.builder().build())

        val roundtrippedPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginShareTarget),
                jacksonTypeRef<PluginShareTarget>(),
            )

        assertThat(roundtrippedPluginShareTarget).isEqualTo(pluginShareTarget)
    }

    @Test
    fun ofRbacGroup() {
        val rbacGroup = PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        val pluginShareTarget = PluginShareTarget.ofRbacGroup(rbacGroup)

        assertThat(presentVariants(pluginShareTarget))
            .isEqualTo(mapOf("rbacGroup" to Optional.of(rbacGroup)))
    }

    @Test
    fun ofRbacGroupRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginShareTarget =
            PluginShareTarget.ofRbacGroup(
                PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
            )

        val roundtrippedPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginShareTarget),
                jacksonTypeRef<PluginShareTarget>(),
            )

        assertThat(roundtrippedPluginShareTarget).isEqualTo(pluginShareTarget)
    }

    @Test
    fun ofOrganizationMember() {
        val organizationMember = PluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val pluginShareTarget = PluginShareTarget.ofOrganizationMember(organizationMember)

        assertThat(presentVariants(pluginShareTarget))
            .isEqualTo(mapOf("organizationMember" to Optional.of(organizationMember)))
    }

    @Test
    fun ofOrganizationMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginShareTarget =
            PluginShareTarget.ofOrganizationMember(
                PluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")
            )

        val roundtrippedPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginShareTarget),
                jacksonTypeRef<PluginShareTarget>(),
            )

        assertThat(roundtrippedPluginShareTarget).isEqualTo(pluginShareTarget)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val pluginShareTarget =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<PluginShareTarget>())

        val e = assertThrows<AnthropicInvalidDataException> { pluginShareTarget.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(pluginShareTarget: PluginShareTarget): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to pluginShareTarget.organization(),
                "rbacGroup" to pluginShareTarget.rbacGroup(),
                "organizationMember" to pluginShareTarget.organizationMember(),
            )
            .filterValues { it.isPresent }
}
