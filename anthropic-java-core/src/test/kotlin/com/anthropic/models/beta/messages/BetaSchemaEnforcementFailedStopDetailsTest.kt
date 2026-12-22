package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSchemaEnforcementFailedStopDetailsTest {

    @Test
    fun create() {
        val betaSchemaEnforcementFailedStopDetails =
            BetaSchemaEnforcementFailedStopDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSchemaEnforcementFailedStopDetails =
            BetaSchemaEnforcementFailedStopDetails.builder().build()

        val roundtrippedBetaSchemaEnforcementFailedStopDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSchemaEnforcementFailedStopDetails),
                jacksonTypeRef<BetaSchemaEnforcementFailedStopDetails>(),
            )

        assertThat(roundtrippedBetaSchemaEnforcementFailedStopDetails)
            .isEqualTo(betaSchemaEnforcementFailedStopDetails)
    }
}
