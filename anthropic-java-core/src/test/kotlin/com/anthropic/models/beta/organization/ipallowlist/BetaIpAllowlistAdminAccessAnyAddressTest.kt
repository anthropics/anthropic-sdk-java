package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistAdminAccessAnyAddressTest {

    @Test
    fun create() {
        val betaIpAllowlistAdminAccessAnyAddress =
            BetaIpAllowlistAdminAccessAnyAddress.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistAdminAccessAnyAddress =
            BetaIpAllowlistAdminAccessAnyAddress.builder().build()

        val roundtrippedBetaIpAllowlistAdminAccessAnyAddress =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistAdminAccessAnyAddress),
                jacksonTypeRef<BetaIpAllowlistAdminAccessAnyAddress>(),
            )

        assertThat(roundtrippedBetaIpAllowlistAdminAccessAnyAddress)
            .isEqualTo(betaIpAllowlistAdminAccessAnyAddress)
    }
}
