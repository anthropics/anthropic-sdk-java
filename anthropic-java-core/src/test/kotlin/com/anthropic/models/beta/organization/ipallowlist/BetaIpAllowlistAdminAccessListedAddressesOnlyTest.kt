package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistAdminAccessListedAddressesOnlyTest {

    @Test
    fun create() {
        val betaIpAllowlistAdminAccessListedAddressesOnly =
            BetaIpAllowlistAdminAccessListedAddressesOnly.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistAdminAccessListedAddressesOnly =
            BetaIpAllowlistAdminAccessListedAddressesOnly.builder().build()

        val roundtrippedBetaIpAllowlistAdminAccessListedAddressesOnly =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistAdminAccessListedAddressesOnly),
                jacksonTypeRef<BetaIpAllowlistAdminAccessListedAddressesOnly>(),
            )

        assertThat(roundtrippedBetaIpAllowlistAdminAccessListedAddressesOnly)
            .isEqualTo(betaIpAllowlistAdminAccessListedAddressesOnly)
    }
}
