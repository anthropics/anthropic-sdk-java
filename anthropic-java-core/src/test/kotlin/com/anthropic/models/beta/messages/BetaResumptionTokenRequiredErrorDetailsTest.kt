package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionTokenRequiredErrorDetailsTest {

    @Test
    fun create() {
        val betaResumptionTokenRequiredErrorDetails =
            BetaResumptionTokenRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionTokenRequiredErrorDetails =
            BetaResumptionTokenRequiredErrorDetails.builder().build()

        val roundtrippedBetaResumptionTokenRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionTokenRequiredErrorDetails),
                jacksonTypeRef<BetaResumptionTokenRequiredErrorDetails>(),
            )

        assertThat(roundtrippedBetaResumptionTokenRequiredErrorDetails)
            .isEqualTo(betaResumptionTokenRequiredErrorDetails)
    }
}
