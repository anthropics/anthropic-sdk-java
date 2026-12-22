package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialHostNotAllowedErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialHostNotAllowedErrorDetails =
            BetaCredentialHostNotAllowedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialHostNotAllowedErrorDetails =
            BetaCredentialHostNotAllowedErrorDetails.builder().build()

        val roundtrippedBetaCredentialHostNotAllowedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialHostNotAllowedErrorDetails),
                jacksonTypeRef<BetaCredentialHostNotAllowedErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialHostNotAllowedErrorDetails)
            .isEqualTo(betaCredentialHostNotAllowedErrorDetails)
    }
}
