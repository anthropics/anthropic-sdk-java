package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionUnavailableTest {

    @Test
    fun create() {
        val betaResumptionUnavailable = BetaResumptionUnavailable.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionUnavailable = BetaResumptionUnavailable.builder().build()

        val roundtrippedBetaResumptionUnavailable =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionUnavailable),
                jacksonTypeRef<BetaResumptionUnavailable>(),
            )

        assertThat(roundtrippedBetaResumptionUnavailable).isEqualTo(betaResumptionUnavailable)
    }
}
