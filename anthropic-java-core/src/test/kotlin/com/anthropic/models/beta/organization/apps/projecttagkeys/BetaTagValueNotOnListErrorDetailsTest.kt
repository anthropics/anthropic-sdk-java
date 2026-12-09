package com.anthropic.models.beta.organization.apps.projecttagkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTagValueNotOnListErrorDetailsTest {

    @Test
    fun create() {
        val betaTagValueNotOnListErrorDetails = BetaTagValueNotOnListErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTagValueNotOnListErrorDetails = BetaTagValueNotOnListErrorDetails.builder().build()

        val roundtrippedBetaTagValueNotOnListErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTagValueNotOnListErrorDetails),
                jacksonTypeRef<BetaTagValueNotOnListErrorDetails>(),
            )

        assertThat(roundtrippedBetaTagValueNotOnListErrorDetails)
            .isEqualTo(betaTagValueNotOnListErrorDetails)
    }
}
