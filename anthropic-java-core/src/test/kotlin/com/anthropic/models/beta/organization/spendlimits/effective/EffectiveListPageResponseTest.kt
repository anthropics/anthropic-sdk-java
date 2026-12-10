package com.anthropic.models.beta.organization.spendlimits.effective

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitAutoRaise
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitPeriod
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitUserActor
import com.anthropic.models.beta.organization.spendlimits.BetaSpendSummary
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class EffectiveListPageResponseTest {

    @Test
    fun create() {
        val effectiveListPageResponse =
            EffectiveListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(effectiveListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(effectiveListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val effectiveListPageResponse =
            EffectiveListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedEffectiveListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(effectiveListPageResponse),
                jacksonTypeRef<EffectiveListPageResponse>(),
            )

        assertThat(roundtrippedEffectiveListPageResponse).isEqualTo(effectiveListPageResponse)
    }
}
