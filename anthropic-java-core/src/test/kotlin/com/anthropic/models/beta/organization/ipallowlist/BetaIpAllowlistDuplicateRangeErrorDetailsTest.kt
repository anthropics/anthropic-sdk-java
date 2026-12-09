package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistDuplicateRangeErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistDuplicateRangeErrorDetails =
            BetaIpAllowlistDuplicateRangeErrorDetails.of("ip_range")

        assertThat(betaIpAllowlistDuplicateRangeErrorDetails.ipRange()).isEqualTo("ip_range")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistDuplicateRangeErrorDetails =
            BetaIpAllowlistDuplicateRangeErrorDetails.of("ip_range")

        val roundtrippedBetaIpAllowlistDuplicateRangeErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistDuplicateRangeErrorDetails),
                jacksonTypeRef<BetaIpAllowlistDuplicateRangeErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistDuplicateRangeErrorDetails)
            .isEqualTo(betaIpAllowlistDuplicateRangeErrorDetails)
    }
}
