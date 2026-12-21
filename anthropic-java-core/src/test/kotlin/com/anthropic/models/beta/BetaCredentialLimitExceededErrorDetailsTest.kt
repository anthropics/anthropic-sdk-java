package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialLimitExceededErrorDetails =
            BetaCredentialLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialLimitExceededErrorDetails =
            BetaCredentialLimitExceededErrorDetails.builder().build()

        val roundtrippedBetaCredentialLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialLimitExceededErrorDetails),
                jacksonTypeRef<BetaCredentialLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialLimitExceededErrorDetails)
            .isEqualTo(betaCredentialLimitExceededErrorDetails)
    }
}
