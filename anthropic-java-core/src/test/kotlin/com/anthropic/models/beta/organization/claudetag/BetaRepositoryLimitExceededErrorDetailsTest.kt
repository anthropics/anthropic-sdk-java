package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaRepositoryLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val betaRepositoryLimitExceededErrorDetails =
            BetaRepositoryLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaRepositoryLimitExceededErrorDetails =
            BetaRepositoryLimitExceededErrorDetails.builder().build()

        val roundtrippedBetaRepositoryLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaRepositoryLimitExceededErrorDetails),
                jacksonTypeRef<BetaRepositoryLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedBetaRepositoryLimitExceededErrorDetails)
            .isEqualTo(betaRepositoryLimitExceededErrorDetails)
    }
}
