package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialAlreadyExistsErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialAlreadyExistsErrorDetails =
            BetaCredentialAlreadyExistsErrorDetails.of("credential_id")

        assertThat(betaCredentialAlreadyExistsErrorDetails.credentialId())
            .isEqualTo("credential_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialAlreadyExistsErrorDetails =
            BetaCredentialAlreadyExistsErrorDetails.of("credential_id")

        val roundtrippedBetaCredentialAlreadyExistsErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialAlreadyExistsErrorDetails),
                jacksonTypeRef<BetaCredentialAlreadyExistsErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialAlreadyExistsErrorDetails)
            .isEqualTo(betaCredentialAlreadyExistsErrorDetails)
    }
}
