package com.anthropic.models.beta.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendLimitAutoRaiseTest {

    @Test
    fun create() {
        val betaSpendLimitAutoRaise =
            BetaSpendLimitAutoRaise.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .amountRevertsTo("50000")
                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                .build()

        assertThat(betaSpendLimitAutoRaise.expiresAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaSpendLimitAutoRaise.revertsTo())
            .isEqualTo(BetaSpendLimitAutoRaiseRevertsTo.ofAmount("50000"))
        assertThat(betaSpendLimitAutoRaise.spendLimitIncreaseRequestId())
            .isEqualTo("spend_limit_increase_request_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendLimitAutoRaise =
            BetaSpendLimitAutoRaise.builder()
                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .amountRevertsTo("50000")
                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                .build()

        val roundtrippedBetaSpendLimitAutoRaise =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendLimitAutoRaise),
                jacksonTypeRef<BetaSpendLimitAutoRaise>(),
            )

        assertThat(roundtrippedBetaSpendLimitAutoRaise).isEqualTo(betaSpendLimitAutoRaise)
    }
}
