package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialHostInUseErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialHostInUseErrorDetails =
            BetaCredentialHostInUseErrorDetails.of("credential_id")

        assertThat(betaCredentialHostInUseErrorDetails.credentialId()).isEqualTo("credential_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialHostInUseErrorDetails =
            BetaCredentialHostInUseErrorDetails.of("credential_id")

        val roundtrippedBetaCredentialHostInUseErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialHostInUseErrorDetails),
                jacksonTypeRef<BetaCredentialHostInUseErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialHostInUseErrorDetails)
            .isEqualTo(betaCredentialHostInUseErrorDetails)
    }
}
