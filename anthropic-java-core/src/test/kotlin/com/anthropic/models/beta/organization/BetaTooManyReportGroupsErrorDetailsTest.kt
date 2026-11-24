package com.anthropic.models.beta.organization

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTooManyReportGroupsErrorDetailsTest {

    @Test
    fun create() {
        val betaTooManyReportGroupsErrorDetails =
            BetaTooManyReportGroupsErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTooManyReportGroupsErrorDetails =
            BetaTooManyReportGroupsErrorDetails.builder().build()

        val roundtrippedBetaTooManyReportGroupsErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTooManyReportGroupsErrorDetails),
                jacksonTypeRef<BetaTooManyReportGroupsErrorDetails>(),
            )

        assertThat(roundtrippedBetaTooManyReportGroupsErrorDetails)
            .isEqualTo(betaTooManyReportGroupsErrorDetails)
    }
}
