package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialAuthRequiredErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialAuthRequiredErrorDetails =
            BetaCredentialAuthRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialAuthRequiredErrorDetails =
            BetaCredentialAuthRequiredErrorDetails.builder().build()

        val roundtrippedBetaCredentialAuthRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialAuthRequiredErrorDetails),
                jacksonTypeRef<BetaCredentialAuthRequiredErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialAuthRequiredErrorDetails)
            .isEqualTo(betaCredentialAuthRequiredErrorDetails)
    }
}
