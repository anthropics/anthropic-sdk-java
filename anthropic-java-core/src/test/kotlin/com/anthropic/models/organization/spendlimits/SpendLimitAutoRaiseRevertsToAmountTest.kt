package com.anthropic.models.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitAutoRaiseRevertsToAmountTest {

    @Test
    fun create() {
        val spendLimitAutoRaiseRevertsToAmount = SpendLimitAutoRaiseRevertsToAmount.of("50000")

        assertThat(spendLimitAutoRaiseRevertsToAmount.amount()).isEqualTo("50000")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitAutoRaiseRevertsToAmount = SpendLimitAutoRaiseRevertsToAmount.of("50000")

        val roundtrippedSpendLimitAutoRaiseRevertsToAmount =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitAutoRaiseRevertsToAmount),
                jacksonTypeRef<SpendLimitAutoRaiseRevertsToAmount>(),
            )

        assertThat(roundtrippedSpendLimitAutoRaiseRevertsToAmount)
            .isEqualTo(spendLimitAutoRaiseRevertsToAmount)
    }
}
