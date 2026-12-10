package com.anthropic.models.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitAutoRaiseTest {

    @Test
    fun create() {
        val spendLimitAutoRaise =
            SpendLimitAutoRaise.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .amountRevertsTo("50000")
                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                .build()

        assertThat(spendLimitAutoRaise.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(spendLimitAutoRaise.revertsTo())
            .isEqualTo(SpendLimitAutoRaiseRevertsTo.ofAmount("50000"))
        assertThat(spendLimitAutoRaise.spendLimitIncreaseRequestId())
            .isEqualTo("spend_limit_increase_request_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitAutoRaise =
            SpendLimitAutoRaise.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .amountRevertsTo("50000")
                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                .build()

        val roundtrippedSpendLimitAutoRaise =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitAutoRaise),
                jacksonTypeRef<SpendLimitAutoRaise>(),
            )

        assertThat(roundtrippedSpendLimitAutoRaise).isEqualTo(spendLimitAutoRaise)
    }
}
