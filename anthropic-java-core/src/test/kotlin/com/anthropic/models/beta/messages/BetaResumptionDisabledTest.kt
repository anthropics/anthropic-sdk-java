package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionDisabledTest {

    @Test
    fun create() {
        val betaResumptionDisabled = BetaResumptionDisabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionDisabled = BetaResumptionDisabled.builder().build()

        val roundtrippedBetaResumptionDisabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionDisabled),
                jacksonTypeRef<BetaResumptionDisabled>(),
            )

        assertThat(roundtrippedBetaResumptionDisabled).isEqualTo(betaResumptionDisabled)
    }
}
