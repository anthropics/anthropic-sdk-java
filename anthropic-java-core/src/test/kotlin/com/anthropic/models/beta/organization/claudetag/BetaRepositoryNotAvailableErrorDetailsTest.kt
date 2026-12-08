package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRepositoryNotAvailableErrorDetailsTest {

    @Test
    fun create() {
        val betaRepositoryNotAvailableErrorDetails =
            BetaRepositoryNotAvailableErrorDetails.builder().addRepository("string").build()

        assertThat(betaRepositoryNotAvailableErrorDetails.repositories()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRepositoryNotAvailableErrorDetails =
            BetaRepositoryNotAvailableErrorDetails.builder().addRepository("string").build()

        val roundtrippedBetaRepositoryNotAvailableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRepositoryNotAvailableErrorDetails),
                jacksonTypeRef<BetaRepositoryNotAvailableErrorDetails>(),
            )

        assertThat(roundtrippedBetaRepositoryNotAvailableErrorDetails)
            .isEqualTo(betaRepositoryNotAvailableErrorDetails)
    }
}
