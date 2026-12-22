package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDomainLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val betaDomainLimitExceededErrorDetails =
            BetaDomainLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDomainLimitExceededErrorDetails =
            BetaDomainLimitExceededErrorDetails.builder().build()

        val roundtrippedBetaDomainLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDomainLimitExceededErrorDetails),
                jacksonTypeRef<BetaDomainLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedBetaDomainLimitExceededErrorDetails)
            .isEqualTo(betaDomainLimitExceededErrorDetails)
    }
}
