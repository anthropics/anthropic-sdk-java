package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaServerTimeoutStopDetailsTest {

    @Test
    fun create() {
        val betaServerTimeoutStopDetails =
            BetaServerTimeoutStopDetails.builder().availableResumption("token").build()

        assertThat(betaServerTimeoutStopDetails.resumption())
            .isEqualTo(BetaStopDetailsResumption.ofAvailable("token"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaServerTimeoutStopDetails =
            BetaServerTimeoutStopDetails.builder().availableResumption("token").build()

        val roundtrippedBetaServerTimeoutStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaServerTimeoutStopDetails),
                jacksonTypeRef<BetaServerTimeoutStopDetails>(),
            )

        assertThat(roundtrippedBetaServerTimeoutStopDetails).isEqualTo(betaServerTimeoutStopDetails)
    }
}
