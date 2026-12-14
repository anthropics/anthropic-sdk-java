package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRepositoryWritableErrorDetailsTest {

    @Test
    fun create() {
        val betaRepositoryWritableErrorDetails =
            BetaRepositoryWritableErrorDetails.builder().addRepository("string").build()

        assertThat(betaRepositoryWritableErrorDetails.repositories()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRepositoryWritableErrorDetails =
            BetaRepositoryWritableErrorDetails.builder().addRepository("string").build()

        val roundtrippedBetaRepositoryWritableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRepositoryWritableErrorDetails),
                jacksonTypeRef<BetaRepositoryWritableErrorDetails>(),
            )

        assertThat(roundtrippedBetaRepositoryWritableErrorDetails)
            .isEqualTo(betaRepositoryWritableErrorDetails)
    }
}
