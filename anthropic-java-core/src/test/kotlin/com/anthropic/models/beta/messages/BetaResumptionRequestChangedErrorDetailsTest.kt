package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionRequestChangedErrorDetailsTest {

    @Test
    fun create() {
        val betaResumptionRequestChangedErrorDetails =
            BetaResumptionRequestChangedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionRequestChangedErrorDetails =
            BetaResumptionRequestChangedErrorDetails.builder().build()

        val roundtrippedBetaResumptionRequestChangedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionRequestChangedErrorDetails),
                jacksonTypeRef<BetaResumptionRequestChangedErrorDetails>(),
            )

        assertThat(roundtrippedBetaResumptionRequestChangedErrorDetails)
            .isEqualTo(betaResumptionRequestChangedErrorDetails)
    }
}
