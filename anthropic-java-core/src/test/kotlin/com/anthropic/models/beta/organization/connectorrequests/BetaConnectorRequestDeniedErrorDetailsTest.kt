package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorRequestDeniedErrorDetailsTest {

    @Test
    fun create() {
        val betaConnectorRequestDeniedErrorDetails =
            BetaConnectorRequestDeniedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorRequestDeniedErrorDetails =
            BetaConnectorRequestDeniedErrorDetails.builder().build()

        val roundtrippedBetaConnectorRequestDeniedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorRequestDeniedErrorDetails),
                jacksonTypeRef<BetaConnectorRequestDeniedErrorDetails>(),
            )

        assertThat(roundtrippedBetaConnectorRequestDeniedErrorDetails)
            .isEqualTo(betaConnectorRequestDeniedErrorDetails)
    }
}
