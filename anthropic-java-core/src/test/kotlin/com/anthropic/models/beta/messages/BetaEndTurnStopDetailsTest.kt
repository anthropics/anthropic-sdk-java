package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaEndTurnStopDetailsTest {

    @Test
    fun create() {
        val betaEndTurnStopDetails = BetaEndTurnStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaEndTurnStopDetails = BetaEndTurnStopDetails.builder().build()

        val roundtrippedBetaEndTurnStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaEndTurnStopDetails),
                jacksonTypeRef<BetaEndTurnStopDetails>(),
            )

        assertThat(roundtrippedBetaEndTurnStopDetails).isEqualTo(betaEndTurnStopDetails)
    }
}
