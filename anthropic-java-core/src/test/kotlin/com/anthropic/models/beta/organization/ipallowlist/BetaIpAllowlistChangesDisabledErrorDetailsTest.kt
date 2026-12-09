package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistChangesDisabledErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistChangesDisabledErrorDetails =
            BetaIpAllowlistChangesDisabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistChangesDisabledErrorDetails =
            BetaIpAllowlistChangesDisabledErrorDetails.builder().build()

        val roundtrippedBetaIpAllowlistChangesDisabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistChangesDisabledErrorDetails),
                jacksonTypeRef<BetaIpAllowlistChangesDisabledErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistChangesDisabledErrorDetails)
            .isEqualTo(betaIpAllowlistChangesDisabledErrorDetails)
    }
}
