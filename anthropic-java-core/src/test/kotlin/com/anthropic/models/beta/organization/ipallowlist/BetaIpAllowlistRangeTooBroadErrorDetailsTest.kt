package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistRangeTooBroadErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistRangeTooBroadErrorDetails =
            BetaIpAllowlistRangeTooBroadErrorDetails.builder()
                .ipRange("ip_range")
                .minPrefixLength(0L)
                .build()

        assertThat(betaIpAllowlistRangeTooBroadErrorDetails.ipRange()).isEqualTo("ip_range")
        assertThat(betaIpAllowlistRangeTooBroadErrorDetails.minPrefixLength()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistRangeTooBroadErrorDetails =
            BetaIpAllowlistRangeTooBroadErrorDetails.builder()
                .ipRange("ip_range")
                .minPrefixLength(0L)
                .build()

        val roundtrippedBetaIpAllowlistRangeTooBroadErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistRangeTooBroadErrorDetails),
                jacksonTypeRef<BetaIpAllowlistRangeTooBroadErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistRangeTooBroadErrorDetails)
            .isEqualTo(betaIpAllowlistRangeTooBroadErrorDetails)
    }
}
