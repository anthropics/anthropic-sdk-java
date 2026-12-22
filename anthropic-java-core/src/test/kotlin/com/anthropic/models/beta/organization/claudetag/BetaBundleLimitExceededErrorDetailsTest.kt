package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaBundleLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val betaBundleLimitExceededErrorDetails =
            BetaBundleLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaBundleLimitExceededErrorDetails =
            BetaBundleLimitExceededErrorDetails.builder().build()

        val roundtrippedBetaBundleLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaBundleLimitExceededErrorDetails),
                jacksonTypeRef<BetaBundleLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedBetaBundleLimitExceededErrorDetails)
            .isEqualTo(betaBundleLimitExceededErrorDetails)
    }
}
