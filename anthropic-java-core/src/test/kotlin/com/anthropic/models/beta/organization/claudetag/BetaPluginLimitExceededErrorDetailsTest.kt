package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaPluginLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val betaPluginLimitExceededErrorDetails =
            BetaPluginLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginLimitExceededErrorDetails =
            BetaPluginLimitExceededErrorDetails.builder().build()

        val roundtrippedBetaPluginLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginLimitExceededErrorDetails),
                jacksonTypeRef<BetaPluginLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedBetaPluginLimitExceededErrorDetails)
            .isEqualTo(betaPluginLimitExceededErrorDetails)
    }
}
