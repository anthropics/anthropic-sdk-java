package com.anthropic.models.beta.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendLimitIncreaseRequestAutoApprovalResolutionTest {

    @Test
    fun create() {
        val betaSpendLimitIncreaseRequestAutoApprovalResolution =
            BetaSpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        assertThat(betaSpendLimitIncreaseRequestAutoApprovalResolution.amount()).isEqualTo("50000")
        assertThat(betaSpendLimitIncreaseRequestAutoApprovalResolution.currency()).isEqualTo("USD")
        assertThat(betaSpendLimitIncreaseRequestAutoApprovalResolution.increaseAmount())
            .isEqualTo("5000")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitIncreaseRequestAutoApprovalResolution =
            BetaSpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        val roundtrippedBetaSpendLimitIncreaseRequestAutoApprovalResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitIncreaseRequestAutoApprovalResolution),
                jacksonTypeRef<BetaSpendLimitIncreaseRequestAutoApprovalResolution>(),
            )

        assertThat(roundtrippedBetaSpendLimitIncreaseRequestAutoApprovalResolution)
            .isEqualTo(betaSpendLimitIncreaseRequestAutoApprovalResolution)
    }
}
