package com.anthropic.models.beta.organization

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaReportPageTooLargeErrorDetailsTest {

    @Test
    fun create() {
        val betaReportPageTooLargeErrorDetails =
            BetaReportPageTooLargeErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaReportPageTooLargeErrorDetails =
            BetaReportPageTooLargeErrorDetails.builder().build()

        val roundtrippedBetaReportPageTooLargeErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaReportPageTooLargeErrorDetails),
                jacksonTypeRef<BetaReportPageTooLargeErrorDetails>(),
            )

        assertThat(roundtrippedBetaReportPageTooLargeErrorDetails)
            .isEqualTo(betaReportPageTooLargeErrorDetails)
    }
}
