package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaMaxTokensStopDetailsTest {

    @Test
    fun create() {
        val betaMaxTokensStopDetails =
            BetaMaxTokensStopDetails.builder().availableResumption("token").build()

        assertThat(betaMaxTokensStopDetails.resumption())
            .isEqualTo(BetaStopDetailsResumption.ofAvailable("token"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaMaxTokensStopDetails =
            BetaMaxTokensStopDetails.builder().availableResumption("token").build()

        val roundtrippedBetaMaxTokensStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMaxTokensStopDetails),
                jacksonTypeRef<BetaMaxTokensStopDetails>(),
            )

        assertThat(roundtrippedBetaMaxTokensStopDetails).isEqualTo(betaMaxTokensStopDetails)
    }
}
