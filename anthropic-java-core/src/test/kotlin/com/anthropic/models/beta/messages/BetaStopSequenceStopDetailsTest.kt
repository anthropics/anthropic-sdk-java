package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaStopSequenceStopDetailsTest {

    @Test
    fun create() {
        val betaStopSequenceStopDetails = BetaStopSequenceStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaStopSequenceStopDetails = BetaStopSequenceStopDetails.builder().build()

        val roundtrippedBetaStopSequenceStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaStopSequenceStopDetails),
                jacksonTypeRef<BetaStopSequenceStopDetails>(),
            )

        assertThat(roundtrippedBetaStopSequenceStopDetails).isEqualTo(betaStopSequenceStopDetails)
    }
}
