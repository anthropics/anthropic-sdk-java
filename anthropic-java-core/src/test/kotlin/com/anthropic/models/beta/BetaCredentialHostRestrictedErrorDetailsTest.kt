package com.anthropic.models.beta

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCredentialHostRestrictedErrorDetailsTest {

    @Test
    fun create() {
        val betaCredentialHostRestrictedErrorDetails =
            BetaCredentialHostRestrictedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCredentialHostRestrictedErrorDetails =
            BetaCredentialHostRestrictedErrorDetails.builder().build()

        val roundtrippedBetaCredentialHostRestrictedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCredentialHostRestrictedErrorDetails),
                jacksonTypeRef<BetaCredentialHostRestrictedErrorDetails>(),
            )

        assertThat(roundtrippedBetaCredentialHostRestrictedErrorDetails)
            .isEqualTo(betaCredentialHostRestrictedErrorDetails)
    }
}
