package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialReadOnlyErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialReadOnlyErrorDetails =
            BetaCredentialReadOnlyErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialReadOnlyErrorDetails =
            BetaCredentialReadOnlyErrorDetails.builder().build()

        val roundtrippedBetaCredentialReadOnlyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialReadOnlyErrorDetails),
                jacksonTypeRef<BetaCredentialReadOnlyErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialReadOnlyErrorDetails)
            .isEqualTo(betaCredentialReadOnlyErrorDetails)
    }
}
