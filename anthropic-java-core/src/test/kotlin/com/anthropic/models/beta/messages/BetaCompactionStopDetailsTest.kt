package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCompactionStopDetailsTest {

    @Test
    fun create() {
        val betaCompactionStopDetails = BetaCompactionStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCompactionStopDetails = BetaCompactionStopDetails.builder().build()

        val roundtrippedBetaCompactionStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCompactionStopDetails),
                jacksonTypeRef<BetaCompactionStopDetails>(),
            )

        assertThat(roundtrippedBetaCompactionStopDetails).isEqualTo(betaCompactionStopDetails)
    }
}
