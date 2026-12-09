package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistCannotRemoveLastRangeErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistCannotRemoveLastRangeErrorDetails =
            BetaIpAllowlistCannotRemoveLastRangeErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistCannotRemoveLastRangeErrorDetails =
            BetaIpAllowlistCannotRemoveLastRangeErrorDetails.builder().build()

        val roundtrippedBetaIpAllowlistCannotRemoveLastRangeErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistCannotRemoveLastRangeErrorDetails),
                jacksonTypeRef<BetaIpAllowlistCannotRemoveLastRangeErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistCannotRemoveLastRangeErrorDetails)
            .isEqualTo(betaIpAllowlistCannotRemoveLastRangeErrorDetails)
    }
}
