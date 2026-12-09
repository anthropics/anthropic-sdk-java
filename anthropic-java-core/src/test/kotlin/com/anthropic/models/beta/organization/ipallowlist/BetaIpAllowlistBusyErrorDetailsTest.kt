package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistBusyErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistBusyErrorDetails = BetaIpAllowlistBusyErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistBusyErrorDetails = BetaIpAllowlistBusyErrorDetails.builder().build()

        val roundtrippedBetaIpAllowlistBusyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistBusyErrorDetails),
                jacksonTypeRef<BetaIpAllowlistBusyErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistBusyErrorDetails)
            .isEqualTo(betaIpAllowlistBusyErrorDetails)
    }
}
