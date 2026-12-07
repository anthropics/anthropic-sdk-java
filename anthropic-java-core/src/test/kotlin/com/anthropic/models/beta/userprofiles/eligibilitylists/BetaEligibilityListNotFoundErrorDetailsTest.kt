package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaEligibilityListNotFoundErrorDetailsTest {

    @Test
    fun create() {
        val betaEligibilityListNotFoundErrorDetails =
            BetaEligibilityListNotFoundErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaEligibilityListNotFoundErrorDetails =
            BetaEligibilityListNotFoundErrorDetails.builder().build()

        val roundtrippedBetaEligibilityListNotFoundErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaEligibilityListNotFoundErrorDetails),
                jacksonTypeRef<BetaEligibilityListNotFoundErrorDetails>(),
            )

        assertThat(roundtrippedBetaEligibilityListNotFoundErrorDetails)
            .isEqualTo(betaEligibilityListNotFoundErrorDetails)
    }
}
