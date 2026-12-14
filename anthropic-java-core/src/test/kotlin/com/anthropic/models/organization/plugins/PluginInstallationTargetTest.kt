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

internal class PluginInstallationTargetTest {

    @Test
    fun ofOrganization() {
        val organization = PluginTargetOrganization.builder().build()

        val pluginInstallationTarget = PluginInstallationTarget.ofOrganization(organization)

        assertThat(presentVariants(pluginInstallationTarget))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginInstallationTarget =
            PluginInstallationTarget.ofOrganization(PluginTargetOrganization.builder().build())

        val roundtrippedPluginInstallationTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginInstallationTarget),
                jacksonTypeRef<PluginInstallationTarget>(),
            )

        assertThat(roundtrippedPluginInstallationTarget).isEqualTo(pluginInstallationTarget)
    }

    @Test
    fun ofRbacGroup() {
        val rbacGroup = PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        val pluginInstallationTarget = PluginInstallationTarget.ofRbacGroup(rbacGroup)

        assertThat(presentVariants(pluginInstallationTarget))
            .isEqualTo(mapOf("rbacGroup" to Optional.of(rbacGroup)))
    }

    @Test
    fun ofRbacGroupRoundtrip() {
        val jsonMapper = jsonMapper()
        val pluginInstallationTarget =
            PluginInstallationTarget.ofRbacGroup(
                PluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
            )

        val roundtrippedPluginInstallationTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginInstallationTarget),
                jacksonTypeRef<PluginInstallationTarget>(),
            )

        assertThat(roundtrippedPluginInstallationTarget).isEqualTo(pluginInstallationTarget)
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
        val pluginInstallationTarget =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<PluginInstallationTarget>())

        val e = assertThrows<AnthropicInvalidDataException> { pluginInstallationTarget.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        pluginInstallationTarget: PluginInstallationTarget
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to pluginInstallationTarget.organization(),
                "rbacGroup" to pluginInstallationTarget.rbacGroup(),
            )
            .filterValues { it.isPresent }
}
