package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRepositoryReadOnlyErrorDetailsTest {

    @Test
    fun create() {
        val betaRepositoryReadOnlyErrorDetails =
            BetaRepositoryReadOnlyErrorDetails.builder().addRepository("string").build()

        assertThat(betaRepositoryReadOnlyErrorDetails.repositories()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRepositoryReadOnlyErrorDetails =
            BetaRepositoryReadOnlyErrorDetails.builder().addRepository("string").build()

        val roundtrippedBetaRepositoryReadOnlyErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRepositoryReadOnlyErrorDetails),
                jacksonTypeRef<BetaRepositoryReadOnlyErrorDetails>(),
            )

        assertThat(roundtrippedBetaRepositoryReadOnlyErrorDetails)
            .isEqualTo(betaRepositoryReadOnlyErrorDetails)
    }
}
