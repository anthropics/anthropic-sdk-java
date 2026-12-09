package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIpAllowlistVersionMismatchErrorDetailsTest {

    @Test
    fun create() {
        val betaIpAllowlistVersionMismatchErrorDetails =
            BetaIpAllowlistVersionMismatchErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIpAllowlistVersionMismatchErrorDetails =
            BetaIpAllowlistVersionMismatchErrorDetails.builder().build()

        val roundtrippedBetaIpAllowlistVersionMismatchErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIpAllowlistVersionMismatchErrorDetails),
                jacksonTypeRef<BetaIpAllowlistVersionMismatchErrorDetails>(),
            )

        assertThat(roundtrippedBetaIpAllowlistVersionMismatchErrorDetails)
            .isEqualTo(betaIpAllowlistVersionMismatchErrorDetails)
    }
}
