package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTagKeyNotListErrorDetailsTest {

    @Test
    fun create() {
        val betaTagKeyNotListErrorDetails = BetaTagKeyNotListErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTagKeyNotListErrorDetails = BetaTagKeyNotListErrorDetails.builder().build()

        val roundtrippedBetaTagKeyNotListErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTagKeyNotListErrorDetails),
                jacksonTypeRef<BetaTagKeyNotListErrorDetails>(),
            )

        assertThat(roundtrippedBetaTagKeyNotListErrorDetails)
            .isEqualTo(betaTagKeyNotListErrorDetails)
    }
}
