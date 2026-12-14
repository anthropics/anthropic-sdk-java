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

internal class BetaPluginShareTargetTest {

    @Test
    fun ofOrganization() {
        val organization = BetaPluginTargetOrganization.builder().build()

        val betaPluginShareTarget = BetaPluginShareTarget.ofOrganization(organization)

        assertThat(presentVariants(betaPluginShareTarget))
            .isEqualTo(mapOf("organization" to Optional.of(organization)))
    }

    @Test
    fun ofOrganizationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginShareTarget =
            BetaPluginShareTarget.ofOrganization(BetaPluginTargetOrganization.builder().build())

        val roundtrippedBetaPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginShareTarget),
                jacksonTypeRef<BetaPluginShareTarget>(),
            )

        assertThat(roundtrippedBetaPluginShareTarget).isEqualTo(betaPluginShareTarget)
    }

    @Test
    fun ofRbacGroup() {
        val rbacGroup = BetaPluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")

        val betaPluginShareTarget = BetaPluginShareTarget.ofRbacGroup(rbacGroup)

        assertThat(presentVariants(betaPluginShareTarget))
            .isEqualTo(mapOf("rbacGroup" to Optional.of(rbacGroup)))
    }

    @Test
    fun ofRbacGroupRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginShareTarget =
            BetaPluginShareTarget.ofRbacGroup(
                BetaPluginTargetRbacGroup.of("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
            )

        val roundtrippedBetaPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginShareTarget),
                jacksonTypeRef<BetaPluginShareTarget>(),
            )

        assertThat(roundtrippedBetaPluginShareTarget).isEqualTo(betaPluginShareTarget)
    }

    @Test
    fun ofOrganizationMember() {
        val organizationMember =
            BetaPluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")

        val betaPluginShareTarget = BetaPluginShareTarget.ofOrganizationMember(organizationMember)

        assertThat(presentVariants(betaPluginShareTarget))
            .isEqualTo(mapOf("organizationMember" to Optional.of(organizationMember)))
    }

    @Test
    fun ofOrganizationMemberRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginShareTarget =
            BetaPluginShareTarget.ofOrganizationMember(
                BetaPluginTargetOrganizationMember.of("user_01WxYzAbCdEfGhJkMnPqRsTu")
            )

        val roundtrippedBetaPluginShareTarget =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginShareTarget),
                jacksonTypeRef<BetaPluginShareTarget>(),
            )

        assertThat(roundtrippedBetaPluginShareTarget).isEqualTo(betaPluginShareTarget)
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
        val betaPluginShareTarget =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaPluginShareTarget>())

        val e = assertThrows<AnthropicInvalidDataException> { betaPluginShareTarget.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaPluginShareTarget: BetaPluginShareTarget
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "organization" to betaPluginShareTarget.organization(),
                "rbacGroup" to betaPluginShareTarget.rbacGroup(),
                "organizationMember" to betaPluginShareTarget.organizationMember(),
            )
            .filterValues { it.isPresent }
}
