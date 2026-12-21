package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaPauseStopDetailsTest {

    @Test
    fun create() {
        val betaPauseStopDetails =
            BetaPauseStopDetails.builder().availableResumption("token").build()

        assertThat(betaPauseStopDetails.resumption())
            .isEqualTo(BetaStopDetailsResumption.ofAvailable("token"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaPauseStopDetails =
            BetaPauseStopDetails.builder().availableResumption("token").build()

        val roundtrippedBetaPauseStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPauseStopDetails),
                jacksonTypeRef<BetaPauseStopDetails>(),
            )

        assertThat(roundtrippedBetaPauseStopDetails).isEqualTo(betaPauseStopDetails)
    }
}
