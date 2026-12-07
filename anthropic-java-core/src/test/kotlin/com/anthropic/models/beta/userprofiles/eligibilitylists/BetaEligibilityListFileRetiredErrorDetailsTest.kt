package com.anthropic.models.beta.userprofiles.eligibilitylists

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaEligibilityListFileRetiredErrorDetailsTest {

    @Test
    fun create() {
        val betaEligibilityListFileRetiredErrorDetails =
            BetaEligibilityListFileRetiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaEligibilityListFileRetiredErrorDetails =
            BetaEligibilityListFileRetiredErrorDetails.builder().build()

        val roundtrippedBetaEligibilityListFileRetiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaEligibilityListFileRetiredErrorDetails),
                jacksonTypeRef<BetaEligibilityListFileRetiredErrorDetails>(),
            )

        assertThat(roundtrippedBetaEligibilityListFileRetiredErrorDetails)
            .isEqualTo(betaEligibilityListFileRetiredErrorDetails)
    }
}
