package com.anthropic.models.beta.organization.ipallowlist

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

internal class BetaIpAllowlistEnforcementTest {

    @Test
    fun ofEnabled() {
        val enabled =
            BetaIpAllowlistEnforcementEnabled.builder()
                .adminAccess(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                .build()

        val betaIpAllowlistEnforcement = BetaIpAllowlistEnforcement.ofEnabled(enabled)

        assertThat(presentVariants(betaIpAllowlistEnforcement))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistEnforcement =
            BetaIpAllowlistEnforcement.ofEnabled(
                BetaIpAllowlistEnforcementEnabled.builder()
                    .adminAccess(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                    .build()
            )

        val roundtrippedBetaIpAllowlistEnforcement =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistEnforcement),
                jacksonTypeRef<BetaIpAllowlistEnforcement>(),
            )

        assertThat(roundtrippedBetaIpAllowlistEnforcement).isEqualTo(betaIpAllowlistEnforcement)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaIpAllowlistEnforcementDisabled.builder().build()

        val betaIpAllowlistEnforcement = BetaIpAllowlistEnforcement.ofDisabled(disabled)

        assertThat(presentVariants(betaIpAllowlistEnforcement))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistEnforcement =
            BetaIpAllowlistEnforcement.ofDisabled(
                BetaIpAllowlistEnforcementDisabled.builder().build()
            )

        val roundtrippedBetaIpAllowlistEnforcement =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistEnforcement),
                jacksonTypeRef<BetaIpAllowlistEnforcement>(),
            )

        assertThat(roundtrippedBetaIpAllowlistEnforcement).isEqualTo(betaIpAllowlistEnforcement)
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
        val betaIpAllowlistEnforcement =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaIpAllowlistEnforcement>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaIpAllowlistEnforcement.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaIpAllowlistEnforcement: BetaIpAllowlistEnforcement
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaIpAllowlistEnforcement.enabled(),
                "disabled" to betaIpAllowlistEnforcement.disabled(),
            )
            .filterValues { it.isPresent }
}
