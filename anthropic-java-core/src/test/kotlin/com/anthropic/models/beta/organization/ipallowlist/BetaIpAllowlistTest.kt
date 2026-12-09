package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistTest {

    @Test
    fun create() {
        val betaIpAllowlist =
            BetaIpAllowlist.builder()
                .enabledEnforcement(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        assertThat(betaIpAllowlist.enforcement())
            .isEqualTo(
                BetaIpAllowlistEnforcement.ofEnabled(
                    BetaIpAllowlistEnforcementEnabled.builder()
                        .adminAccess(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                        .build()
                )
            )
        assertThat(betaIpAllowlist.ipRanges()).containsExactly("192.0.2.0/24", "2001:db8::/48")
        assertThat(betaIpAllowlist.ipRangesVersion())
            .isEqualTo("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlist =
            BetaIpAllowlist.builder()
                .enabledEnforcement(BetaIpAllowlistAdminAccessAnyAddress.builder().build())
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        val roundtrippedBetaIpAllowlist =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlist),
                jacksonTypeRef<BetaIpAllowlist>(),
            )

        assertThat(roundtrippedBetaIpAllowlist).isEqualTo(betaIpAllowlist)
    }
}
