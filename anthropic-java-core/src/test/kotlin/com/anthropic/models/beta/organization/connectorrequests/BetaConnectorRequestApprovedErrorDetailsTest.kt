package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequestApprovedErrorDetailsTest {

    @Test
    fun create() {
        val betaConnectorRequestApprovedErrorDetails =
            BetaConnectorRequestApprovedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestApprovedErrorDetails =
            BetaConnectorRequestApprovedErrorDetails.builder().build()

        val roundtrippedBetaConnectorRequestApprovedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestApprovedErrorDetails),
                jacksonTypeRef<BetaConnectorRequestApprovedErrorDetails>(),
            )

        assertThat(roundtrippedBetaConnectorRequestApprovedErrorDetails)
            .isEqualTo(betaConnectorRequestApprovedErrorDetails)
    }
}
