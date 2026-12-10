package com.anthropic.models.beta.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendLimitAutoRaiseRevertsToInheritedTest {

    @Test
    fun create() {
        val betaSpendLimitAutoRaiseRevertsToInherited =
            BetaSpendLimitAutoRaiseRevertsToInherited.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitAutoRaiseRevertsToInherited =
            BetaSpendLimitAutoRaiseRevertsToInherited.builder().build()

        val roundtrippedBetaSpendLimitAutoRaiseRevertsToInherited =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitAutoRaiseRevertsToInherited),
                jacksonTypeRef<BetaSpendLimitAutoRaiseRevertsToInherited>(),
            )

        assertThat(roundtrippedBetaSpendLimitAutoRaiseRevertsToInherited)
            .isEqualTo(betaSpendLimitAutoRaiseRevertsToInherited)
    }
}
