package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRemoteSessionsNotEnabledErrorDetailsTest {

    @Test
    fun create() {
        val betaRemoteSessionsNotEnabledErrorDetails =
            BetaRemoteSessionsNotEnabledErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRemoteSessionsNotEnabledErrorDetails =
            BetaRemoteSessionsNotEnabledErrorDetails.builder().build()

        val roundtrippedBetaRemoteSessionsNotEnabledErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRemoteSessionsNotEnabledErrorDetails),
                jacksonTypeRef<BetaRemoteSessionsNotEnabledErrorDetails>(),
            )

        assertThat(roundtrippedBetaRemoteSessionsNotEnabledErrorDetails)
            .isEqualTo(betaRemoteSessionsNotEnabledErrorDetails)
    }
}
