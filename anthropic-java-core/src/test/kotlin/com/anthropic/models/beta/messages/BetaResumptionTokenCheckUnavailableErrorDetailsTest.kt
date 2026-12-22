package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionTokenCheckUnavailableErrorDetailsTest {

    @Test
    fun create() {
        val betaResumptionTokenCheckUnavailableErrorDetails =
            BetaResumptionTokenCheckUnavailableErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionTokenCheckUnavailableErrorDetails =
            BetaResumptionTokenCheckUnavailableErrorDetails.builder().build()

        val roundtrippedBetaResumptionTokenCheckUnavailableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionTokenCheckUnavailableErrorDetails),
                jacksonTypeRef<BetaResumptionTokenCheckUnavailableErrorDetails>(),
            )

        assertThat(roundtrippedBetaResumptionTokenCheckUnavailableErrorDetails)
            .isEqualTo(betaResumptionTokenCheckUnavailableErrorDetails)
    }
}
