package com.anthropic.models.beta.organization.plugins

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

internal class BetaPluginInstallationTargetTest {

    @Test
    fun ofOrganization() {
        val organization = BetaPluginTargetOrganization.builder().build()

        val betaPluginInstallationTarget = BetaPluginInstallationTarget.ofOrganization(organization)

        assertThat(presentVariants(betaPluginInstallationTarget))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginInstallationTarget =
            BetaPluginInstallationTarget.ofOrganization(
                BetaPluginTargetOrganization.builder().build()
            )

        val roundtrippedBetaPluginInstallationTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginInstallationTarget),
                jacksonTypeRef<BetaPluginInstallationTarget>(),
            )

        assertThat(roundtrippedBetaPluginInstallationTarget).isEqualTo(betaPluginInstallationTarget)
    }

    @Test
    fun ofRbacGroup() {
        val rbacGroup = BetaPluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        val betaPluginInstallationTarget = BetaPluginInstallationTarget.ofRbacGroup(rbacGroup)

        assertThat(presentVariants(betaPluginInstallationTarget))
            .isEqualTo(mapOf("rbacGroup" to Optional.of(rbacGroup)))
    }

    @Test
    fun ofRbacGroupRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginInstallationTarget =
            BetaPluginInstallationTarget.ofRbacGroup(
                BetaPluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
            )

        val roundtrippedBetaPluginInstallationTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginInstallationTarget),
                jacksonTypeRef<BetaPluginInstallationTarget>(),
            )

        assertThat(roundtrippedBetaPluginInstallationTarget).isEqualTo(betaPluginInstallationTarget)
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
        val betaPluginInstallationTarget =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaPluginInstallationTarget>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaPluginInstallationTarget.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaPluginInstallationTarget: BetaPluginInstallationTarget
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to betaPluginInstallationTarget.organization(),
                "rbacGroup" to betaPluginInstallationTarget.rbacGroup(),
            )
            .filterValues { it.isPresent }
}
