package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorUnavailableErrorDetailsTest {

    @Test
    fun create() {
        val betaConnectorUnavailableErrorDetails =
            BetaConnectorUnavailableErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorUnavailableErrorDetails =
            BetaConnectorUnavailableErrorDetails.builder().build()

        val roundtrippedBetaConnectorUnavailableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorUnavailableErrorDetails),
                jacksonTypeRef<BetaConnectorUnavailableErrorDetails>(),
            )

        assertThat(roundtrippedBetaConnectorUnavailableErrorDetails)
            .isEqualTo(betaConnectorUnavailableErrorDetails)
    }
}
