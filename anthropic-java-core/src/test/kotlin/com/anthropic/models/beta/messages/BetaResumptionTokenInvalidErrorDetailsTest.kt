package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionTokenInvalidErrorDetailsTest {

    @Test
    fun create() {
        val betaResumptionTokenInvalidErrorDetails =
            BetaResumptionTokenInvalidErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionTokenInvalidErrorDetails =
            BetaResumptionTokenInvalidErrorDetails.builder().build()

        val roundtrippedBetaResumptionTokenInvalidErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionTokenInvalidErrorDetails),
                jacksonTypeRef<BetaResumptionTokenInvalidErrorDetails>(),
            )

        assertThat(roundtrippedBetaResumptionTokenInvalidErrorDetails)
            .isEqualTo(betaResumptionTokenInvalidErrorDetails)
    }
}
