package com.anthropic.models.beta.organization.spendlimits

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaSpendSummaryTest {

    @Test
    fun create() {
        val betaSpendSummary =
            BetaSpendSummary.builder()
                .actor(
                    BetaSpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .amount("50000")
                .autoRaise(
                    BetaSpendLimitAutoRaise.builder()
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .amountRevertsTo("50000")
                        .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                        .build()
                )
                .currency("USD")
                .period(BetaSpendLimitPeriod.DAILY)
                .periodToDateSpend("12050.5")
                .userScope("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .userSource("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .spendLimitId("spend_limit_id")
                .build()

        assertThat(betaSpendSummary.actor())
            .isEqualTo(
                BetaSpendSummary.Actor.ofUser(
                    BetaSpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(betaSpendSummary.amount()).contains("50000")
        assertThat(betaSpendSummary.autoRaise())
            .contains(
                BetaSpendLimitAutoRaise.builder()
                    .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .amountRevertsTo("50000")
                    .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                    .build()
            )
        assertThat(betaSpendSummary.currency()).isEqualTo("USD")
        assertThat(betaSpendSummary.period()).isEqualTo(BetaSpendLimitPeriod.DAILY)
        assertThat(betaSpendSummary.periodToDateSpend()).isEqualTo("12050.5")
        assertThat(betaSpendSummary.scope())
            .isEqualTo(BetaSpendSummary.Scope.ofUser("user_01WxYzAbCdEfGhJkMnPqRsTu"))
        assertThat(betaSpendSummary.source())
            .isEqualTo(BetaSpendSummary.Source.ofUser("user_01WxYzAbCdEfGhJkMnPqRsTu"))
        assertThat(betaSpendSummary.spendLimitId()).isEqualTo("spend_limit_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaSpendSummary =
            BetaSpendSummary.builder()
                .actor(
                    BetaSpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .amount("50000")
                .autoRaise(
                    BetaSpendLimitAutoRaise.builder()
                        .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .amountRevertsTo("50000")
                        .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                        .build()
                )
                .currency("USD")
                .period(BetaSpendLimitPeriod.DAILY)
                .periodToDateSpend("12050.5")
                .userScope("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .userSource("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .spendLimitId("spend_limit_id")
                .build()

        val roundtrippedBetaSpendSummary =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaSpendSummary),
                jacksonTypeRef<BetaSpendSummary>(),
            )

        assertThat(roundtrippedBetaSpendSummary).isEqualTo(betaSpendSummary)
    }
}
