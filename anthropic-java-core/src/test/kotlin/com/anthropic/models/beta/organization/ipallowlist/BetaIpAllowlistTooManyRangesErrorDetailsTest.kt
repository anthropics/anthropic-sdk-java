package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistTooManyRangesErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistTooManyRangesErrorDetails =
            BetaIpAllowlistTooManyRangesErrorDetails.of(0L)

        assertThat(betaIpAllowlistTooManyRangesErrorDetails.maxRanges()).isEqualTo(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistTooManyRangesErrorDetails =
            BetaIpAllowlistTooManyRangesErrorDetails.of(0L)

        val roundtrippedBetaIpAllowlistTooManyRangesErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistTooManyRangesErrorDetails),
                jacksonTypeRef<BetaIpAllowlistTooManyRangesErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistTooManyRangesErrorDetails)
            .isEqualTo(betaIpAllowlistTooManyRangesErrorDetails)
    }
}
