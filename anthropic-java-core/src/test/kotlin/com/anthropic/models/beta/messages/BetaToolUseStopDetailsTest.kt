package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaToolUseStopDetailsTest {

    @Test
    fun create() {
        val betaToolUseStopDetails = BetaToolUseStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolUseStopDetails = BetaToolUseStopDetails.builder().build()

        val roundtrippedBetaToolUseStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolUseStopDetails),
                jacksonTypeRef<BetaToolUseStopDetails>(),
            )

        assertThat(roundtrippedBetaToolUseStopDetails).isEqualTo(betaToolUseStopDetails)
    }
}
