package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionAvailableTest {

    @Test
    fun create() {
        val betaResumptionAvailable = BetaResumptionAvailable.of("token")

        assertThat(betaResumptionAvailable.token()).isEqualTo("token")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionAvailable = BetaResumptionAvailable.of("token")

        val roundtrippedBetaResumptionAvailable =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionAvailable),
                jacksonTypeRef<BetaResumptionAvailable>(),
            )

        assertThat(roundtrippedBetaResumptionAvailable).isEqualTo(betaResumptionAvailable)
    }
}
