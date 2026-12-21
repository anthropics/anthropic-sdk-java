package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionTokenUnusableErrorDetailsTest {

    @Test
    fun create() {
        val betaResumptionTokenUnusableErrorDetails =
            BetaResumptionTokenUnusableErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionTokenUnusableErrorDetails =
            BetaResumptionTokenUnusableErrorDetails.builder().build()

        val roundtrippedBetaResumptionTokenUnusableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionTokenUnusableErrorDetails),
                jacksonTypeRef<BetaResumptionTokenUnusableErrorDetails>(),
            )

        assertThat(roundtrippedBetaResumptionTokenUnusableErrorDetails)
            .isEqualTo(betaResumptionTokenUnusableErrorDetails)
    }
}
