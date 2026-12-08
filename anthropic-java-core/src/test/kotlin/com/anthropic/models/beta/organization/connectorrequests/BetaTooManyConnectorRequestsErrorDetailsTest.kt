package com.anthropic.models.beta.organization.connectorrequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTooManyConnectorRequestsErrorDetailsTest {

    @Test
    fun create() {
        val betaTooManyConnectorRequestsErrorDetails =
            BetaTooManyConnectorRequestsErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTooManyConnectorRequestsErrorDetails =
            BetaTooManyConnectorRequestsErrorDetails.builder().build()

        val roundtrippedBetaTooManyConnectorRequestsErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTooManyConnectorRequestsErrorDetails),
                jacksonTypeRef<BetaTooManyConnectorRequestsErrorDetails>(),
            )

        assertThat(roundtrippedBetaTooManyConnectorRequestsErrorDetails)
            .isEqualTo(betaTooManyConnectorRequestsErrorDetails)
    }
}
