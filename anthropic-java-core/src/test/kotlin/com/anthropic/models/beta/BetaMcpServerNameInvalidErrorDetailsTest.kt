package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaMcpServerNameInvalidErrorDetailsTest {

    @Test
    fun create() {
        val betaMcpServerNameInvalidErrorDetails =
            BetaMcpServerNameInvalidErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpServerNameInvalidErrorDetails =
            BetaMcpServerNameInvalidErrorDetails.builder().build()

        val roundtrippedBetaMcpServerNameInvalidErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpServerNameInvalidErrorDetails),
                jacksonTypeRef<BetaMcpServerNameInvalidErrorDetails>(),
            )

        assertThat(roundtrippedBetaMcpServerNameInvalidErrorDetails)
            .isEqualTo(betaMcpServerNameInvalidErrorDetails)
    }
}
