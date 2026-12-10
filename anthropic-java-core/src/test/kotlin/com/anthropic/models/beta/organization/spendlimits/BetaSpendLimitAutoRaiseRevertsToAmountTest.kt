package com.anthropic.models.beta.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendLimitAutoRaiseRevertsToAmountTest {

    @Test
    fun create() {
        val betaSpendLimitAutoRaiseRevertsToAmount =
            BetaSpendLimitAutoRaiseRevertsToAmount.of("50000")

        assertThat(betaSpendLimitAutoRaiseRevertsToAmount.amount()).isEqualTo("50000")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitAutoRaiseRevertsToAmount =
            BetaSpendLimitAutoRaiseRevertsToAmount.of("50000")

        val roundtrippedBetaSpendLimitAutoRaiseRevertsToAmount =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitAutoRaiseRevertsToAmount),
                jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsToAmount>(),
            )

        assertThat(roundtrippedBetaSpendLimitAutoRaiseRevertsToAmount)
            .isEqualTo(betaSpendLimitAutoRaiseRevertsToAmount)
    }
}
