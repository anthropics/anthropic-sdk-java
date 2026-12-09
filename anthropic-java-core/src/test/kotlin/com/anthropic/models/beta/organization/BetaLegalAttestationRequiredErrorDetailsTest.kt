package com.anthropic.models.beta.organization

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaLegalAttestationRequiredErrorDetailsTest {

    @Test
    fun create() {
        val betaLegalAttestationRequiredErrorDetails =
            BetaLegalAttestationRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaLegalAttestationRequiredErrorDetails =
            BetaLegalAttestationRequiredErrorDetails.builder().build()

        val roundtrippedBetaLegalAttestationRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaLegalAttestationRequiredErrorDetails),
                jacksonTypeRef<BetaLegalAttestationRequiredErrorDetails>(),
            )

        assertThat(roundtrippedBetaLegalAttestationRequiredErrorDetails)
            .isEqualTo(betaLegalAttestationRequiredErrorDetails)
    }
}
