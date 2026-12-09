package com.anthropic.models.beta.organization

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaInvalidTagValueErrorDetailsTest {

    @Test
    fun create() {
        val betaInvalidTagValueErrorDetails = BetaInvalidTagValueErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaInvalidTagValueErrorDetails = BetaInvalidTagValueErrorDetails.builder().build()

        val roundtrippedBetaInvalidTagValueErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaInvalidTagValueErrorDetails),
                jacksonTypeRef<BetaInvalidTagValueErrorDetails>(),
            )

        assertThat(roundtrippedBetaInvalidTagValueErrorDetails)
            .isEqualTo(betaInvalidTagValueErrorDetails)
    }
}
