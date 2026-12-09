package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTooManyConnectorsErrorDetailsTest {

    @Test
    fun create() {
        val betaTooManyConnectorsErrorDetails = BetaTooManyConnectorsErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTooManyConnectorsErrorDetails = BetaTooManyConnectorsErrorDetails.builder().build()

        val roundtrippedBetaTooManyConnectorsErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTooManyConnectorsErrorDetails),
                jacksonTypeRef<BetaTooManyConnectorsErrorDetails>(),
            )

        assertThat(roundtrippedBetaTooManyConnectorsErrorDetails)
            .isEqualTo(betaTooManyConnectorsErrorDetails)
    }
}
