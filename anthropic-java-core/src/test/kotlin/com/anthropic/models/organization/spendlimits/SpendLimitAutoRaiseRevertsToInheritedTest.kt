package com.anthropic.models.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitAutoRaiseRevertsToInheritedTest {

    @Test
    fun create() {
        val spendLimitAutoRaiseRevertsToInherited =
            SpendLimitAutoRaiseRevertsToInherited.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitAutoRaiseRevertsToInherited =
            SpendLimitAutoRaiseRevertsToInherited.builder().build()

        val roundtrippedSpendLimitAutoRaiseRevertsToInherited =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitAutoRaiseRevertsToInherited),
                jacksonTypeRef<SpendLimitAutoRaiseRevertsToInherited>(),
            )

        assertThat(roundtrippedSpendLimitAutoRaiseRevertsToInherited)
            .isEqualTo(spendLimitAutoRaiseRevertsToInherited)
    }
}
