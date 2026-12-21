package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaResumptionEnabledTest {

    @Test
    fun create() {
        val betaResumptionEnabled = BetaResumptionEnabled.builder().token("token").build()

        assertThat(betaResumptionEnabled.token()).contains("token")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaResumptionEnabled = BetaResumptionEnabled.builder().token("token").build()

        val roundtrippedBetaResumptionEnabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaResumptionEnabled),
                jacksonTypeRef<BetaResumptionEnabled>(),
            )

        assertThat(roundtrippedBetaResumptionEnabled).isEqualTo(betaResumptionEnabled)
    }
}
