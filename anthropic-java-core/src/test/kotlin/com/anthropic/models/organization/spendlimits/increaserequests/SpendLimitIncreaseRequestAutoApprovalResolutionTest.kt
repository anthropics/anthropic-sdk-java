package com.anthropic.models.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitIncreaseRequestAutoApprovalResolutionTest {

    @Test
    fun create() {
        val spendLimitIncreaseRequestAutoApprovalResolution =
            SpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        assertThat(spendLimitIncreaseRequestAutoApprovalResolution.amount()).isEqualTo("50000")
        assertThat(spendLimitIncreaseRequestAutoApprovalResolution.currency()).isEqualTo("USD")
        assertThat(spendLimitIncreaseRequestAutoApprovalResolution.increaseAmount())
            .isEqualTo("5000")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitIncreaseRequestAutoApprovalResolution =
            SpendLimitIncreaseRequestAutoApprovalResolution.builder()
                .amount("50000")
                .currency("USD")
                .increaseAmount("5000")
                .build()

        val roundtrippedSpendLimitIncreaseRequestAutoApprovalResolution =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitIncreaseRequestAutoApprovalResolution),
                jacksonTypeRef<SpendLimitIncreaseRequestAutoApprovalResolution>(),
            )

        assertThat(roundtrippedSpendLimitIncreaseRequestAutoApprovalResolution)
            .isEqualTo(spendLimitIncreaseRequestAutoApprovalResolution)
    }
}
