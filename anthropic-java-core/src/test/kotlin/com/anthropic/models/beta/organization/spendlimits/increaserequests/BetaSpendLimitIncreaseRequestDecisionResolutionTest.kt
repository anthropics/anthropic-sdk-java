package com.anthropic.models.beta.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendLimitIncreaseRequestDecisionResolutionTest {

    @Test
    fun create() {
        val betaSpendLimitIncreaseRequestDecisionResolution =
            BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitIncreaseRequestDecisionResolution =
            BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()

        val roundtrippedBetaSpendLimitIncreaseRequestDecisionResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitIncreaseRequestDecisionResolution),
                jacksonTypeRef<BetaSpendLimitIncreaseRequestDecisionResolution>(),
            )

        assertThat(roundtrippedBetaSpendLimitIncreaseRequestDecisionResolution)
            .isEqualTo(betaSpendLimitIncreaseRequestDecisionResolution)
    }
}
