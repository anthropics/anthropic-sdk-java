package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpNotInAllowedRangeErrorDetailsTest {

    @Test
    fun create() {
        val betaIpNotInAllowedRangeErrorDetails =
            BetaIpNotInAllowedRangeErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpNotInAllowedRangeErrorDetails =
            BetaIpNotInAllowedRangeErrorDetails.builder().build()

        val roundtrippedBetaIpNotInAllowedRangeErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpNotInAllowedRangeErrorDetails),
                jacksonTypeRef<BetaIpNotInAllowedRangeErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpNotInAllowedRangeErrorDetails)
            .isEqualTo(betaIpNotInAllowedRangeErrorDetails)
    }
}
