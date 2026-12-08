package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorPreviouslyRemovedErrorDetailsTest {

    @Test
    fun create() {
        val betaConnectorPreviouslyRemovedErrorDetails =
            BetaConnectorPreviouslyRemovedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorPreviouslyRemovedErrorDetails =
            BetaConnectorPreviouslyRemovedErrorDetails.builder().build()

        val roundtrippedBetaConnectorPreviouslyRemovedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorPreviouslyRemovedErrorDetails),
                jacksonTypeRef<BetaConnectorPreviouslyRemovedErrorDetails>(),
            )

        assertThat(roundtrippedBetaConnectorPreviouslyRemovedErrorDetails)
            .isEqualTo(betaConnectorPreviouslyRemovedErrorDetails)
    }
}
