package com.anthropic.models.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitIncreaseRequestDecisionResolutionTest {

    @Test
    fun create() {
        val spendLimitIncreaseRequestDecisionResolution =
            SpendLimitIncreaseRequestDecisionResolution.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitIncreaseRequestDecisionResolution =
            SpendLimitIncreaseRequestDecisionResolution.builder().build()

        val roundtrippedSpendLimitIncreaseRequestDecisionResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitIncreaseRequestDecisionResolution),
                jacksonTypeRef<SpendLimitIncreaseRequestDecisionResolution>(),
            )

        assertThat(roundtrippedSpendLimitIncreaseRequestDecisionResolution)
            .isEqualTo(spendLimitIncreaseRequestDecisionResolution)
    }
}
