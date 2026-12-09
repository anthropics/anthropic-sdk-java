package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaUnknownTagKeyErrorDetailsTest {

    @Test
    fun create() {
        val betaUnknownTagKeyErrorDetails = BetaUnknownTagKeyErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaUnknownTagKeyErrorDetails = BetaUnknownTagKeyErrorDetails.builder().build()

        val roundtrippedBetaUnknownTagKeyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaUnknownTagKeyErrorDetails),
                jacksonTypeRef<BetaUnknownTagKeyErrorDetails>(),
            )

        assertThat(roundtrippedBetaUnknownTagKeyErrorDetails)
            .isEqualTo(betaUnknownTagKeyErrorDetails)
    }
}
