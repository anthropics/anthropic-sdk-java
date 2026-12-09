package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistEnforcementEnabledTest {

    @Test
    fun create() {
        val betaIpAllowlistEnforcementEnabled =
            BetaIpAllowlistEnforcementEnabled.builder()
                .adminAccess(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                .build()

        assertThat(betaIpAllowlistEnforcementEnabled.adminAccess())
            .isEqualTo(
                BetaIpAllowlistAdminAccess.ofAnyAddress(
                    BetaIpAllowlistAdminAccessAnyAddress.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistEnforcementEnabled =
            BetaIpAllowlistEnforcementEnabled.builder()
                .adminAccess(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                .build()

        val roundtrippedBetaIpAllowlistEnforcementEnabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistEnforcementEnabled),
                jacksonTypeRef<BetaIpAllowlistEnforcementEnabled>(),
            )

        assertThat(roundtrippedBetaIpAllowlistEnforcementEnabled)
            .isEqualTo(betaIpAllowlistEnforcementEnabled)
    }
}
