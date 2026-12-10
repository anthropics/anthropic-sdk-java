package com.anthropic.models.beta.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitAutoRaise
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitPeriod
import com.anthropic.models.beta.organization.spendlimits.BetaSpendLimitUserActor
import com.anthropic.models.beta.organization.spendlimits.BetaSpendSummary
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IncreaseRequestListPageResponseTest {

    @Test
    fun create() {
        val increaseRequestListPageResponse =
            IncreaseRequestListPageResponse.builder()
                .addData(
                    BetaSpendLimitIncreaseRequest.builder()
                        .id("id")
                        .actor(
                            BetaSpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .period(BetaSpendLimitPeriod.DAILY)
                        .resolution(
                            BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()
                        )
                        .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolvedBy(
                            BetaSpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .spendSummary(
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
                                        .spendLimitIncreaseRequestId(
                                            "spend_limit_increase_request_id"
                                        )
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
                        .status(BetaSpendLimitIncreaseRequestStatus.APPROVED)
                        .build()
                )
                .nextPage("next_page")
                .build()

        assertThat(increaseRequestListPageResponse.data())
            .containsExactly(
                BetaSpendLimitIncreaseRequest.builder()
                    .id("id")
                    .actor(
                        BetaSpendLimitUserActor.builder()
                            .deleted(true)
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                            .build()
                    )
                    .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .period(BetaSpendLimitPeriod.DAILY)
                    .resolution(BetaSpendLimitIncreaseRequestDecisionResolution.builder().build())
                    .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .resolvedBy(
                        BetaSpendLimitUserActor.builder()
                            .deleted(true)
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                            .build()
                    )
                    .spendSummary(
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
                    .status(BetaSpendLimitIncreaseRequestStatus.APPROVED)
                    .build()
            )
        assertThat(increaseRequestListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val increaseRequestListPageResponse =
            IncreaseRequestListPageResponse.builder()
                .addData(
                    BetaSpendLimitIncreaseRequest.builder()
                        .id("id")
                        .actor(
                            BetaSpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .period(BetaSpendLimitPeriod.DAILY)
                        .resolution(
                            BetaSpendLimitIncreaseRequestDecisionResolution.builder().build()
                        )
                        .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .resolvedBy(
                            BetaSpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .spendSummary(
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
                                        .spendLimitIncreaseRequestId(
                                            "spend_limit_increase_request_id"
                                        )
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
                        .status(BetaSpendLimitIncreaseRequestStatus.APPROVED)
                        .build()
                )
                .nextPage("next_page")
                .build()

        val roundtrippedIncreaseRequestListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(increaseRequestListPageResponse),
                jacksonTypeRef<IncreaseRequestListPageResponse>(),
            )

        assertThat(roundtrippedIncreaseRequestListPageResponse)
            .isEqualTo(increaseRequestListPageResponse)
    }
}
