package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaModelContextWindowExceededStopDetailsTest {

    @Test
    fun create() {
        val betaModelContextWindowExceededStopDetails =
            BetaModelContextWindowExceededStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaModelContextWindowExceededStopDetails =
            BetaModelContextWindowExceededStopDetails.builder().build()

        val roundtrippedBetaModelContextWindowExceededStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaModelContextWindowExceededStopDetails),
                jacksonTypeRef<BetaModelContextWindowExceededStopDetails>(),
            )

        assertThat(roundtrippedBetaModelContextWindowExceededStopDetails)
            .isEqualTo(betaModelContextWindowExceededStopDetails)
    }
}
