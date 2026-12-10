package com.anthropic.models.organization.spendlimits.increaserequests

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.spendlimits.SpendLimitAutoRaise
import com.anthropic.models.organization.spendlimits.SpendLimitPeriod
import com.anthropic.models.organization.spendlimits.SpendLimitUserActor
import com.anthropic.models.organization.spendlimits.SpendSummary
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class SpendLimitIncreaseRequestTest {

    @Test
    fun create() {
        val spendLimitIncreaseRequest =
            SpendLimitIncreaseRequest.builder()
                .id("id")
                .actor(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .period(SpendLimitPeriod.DAILY)
                .resolution(SpendLimitIncreaseRequestDecisionResolution.builder().build())
                .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .resolvedBy(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .spendSummary(
                    SpendSummary.builder()
                        .actor(
                            SpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .amount("50000")
                        .autoRaise(
                            SpendLimitAutoRaise.builder()
                                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .amountRevertsTo("50000")
                                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                                .build()
                        )
                        .currency("USD")
                        .period(SpendLimitPeriod.DAILY)
                        .periodToDateSpend("12050.5")
                        .userScope("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .userSource("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .spendLimitId("spend_limit_id")
                        .build()
                )
                .status(SpendLimitIncreaseRequestStatus.APPROVED)
                .build()

        assertThat(spendLimitIncreaseRequest.id()).isEqualTo("id")
        assertThat(spendLimitIncreaseRequest.actor())
            .isEqualTo(
                SpendLimitIncreaseRequestActor.ofUser(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(spendLimitIncreaseRequest.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(spendLimitIncreaseRequest.period()).isEqualTo(SpendLimitPeriod.DAILY)
        assertThat(spendLimitIncreaseRequest.resolution())
            .contains(
                SpendLimitIncreaseRequestResolution.ofDecision(
                    SpendLimitIncreaseRequestDecisionResolution.builder().build()
                )
            )
        assertThat(spendLimitIncreaseRequest.resolvedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(spendLimitIncreaseRequest.resolvedBy())
            .contains(
                SpendLimitIncreaseRequestResolvedBy.ofUserActor(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(spendLimitIncreaseRequest.spendSummary())
            .contains(
                SpendSummary.builder()
                    .actor(
                        SpendLimitUserActor.builder()
                            .deleted(true)
                            .emailAddress("email_address")
                            .name("name")
                            .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                            .build()
                    )
                    .amount("50000")
                    .autoRaise(
                        SpendLimitAutoRaise.builder()
                            .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .amountRevertsTo("50000")
                            .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                            .build()
                    )
                    .currency("USD")
                    .period(SpendLimitPeriod.DAILY)
                    .periodToDateSpend("12050.5")
                    .userScope("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .userSource("user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .spendLimitId("spend_limit_id")
                    .build()
            )
        assertThat(spendLimitIncreaseRequest.status())
            .isEqualTo(SpendLimitIncreaseRequestStatus.APPROVED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val spendLimitIncreaseRequest =
            SpendLimitIncreaseRequest.builder()
                .id("id")
                .actor(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .period(SpendLimitPeriod.DAILY)
                .resolution(SpendLimitIncreaseRequestDecisionResolution.builder().build())
                .resolvedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .resolvedBy(
                    SpendLimitUserActor.builder()
                        .deleted(true)
                        .emailAddress("email_address")
                        .name("name")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
                .spendSummary(
                    SpendSummary.builder()
                        .actor(
                            SpendLimitUserActor.builder()
                                .deleted(true)
                                .emailAddress("email_address")
                                .name("name")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .amount("50000")
                        .autoRaise(
                            SpendLimitAutoRaise.builder()
                                .expiresAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .amountRevertsTo("50000")
                                .spendLimitIncreaseRequestId("spend_limit_increase_request_id")
                                .build()
                        )
                        .currency("USD")
                        .period(SpendLimitPeriod.DAILY)
                        .periodToDateSpend("12050.5")
                        .userScope("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .userSource("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .spendLimitId("spend_limit_id")
                        .build()
                )
                .status(SpendLimitIncreaseRequestStatus.APPROVED)
                .build()

        val roundtrippedSpendLimitIncreaseRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(spendLimitIncreaseRequest),
                jacksonTypeRef<SpendLimitIncreaseRequest>(),
            )

        assertThat(roundtrippedSpendLimitIncreaseRequest).isEqualTo(spendLimitIncreaseRequest)
    }
}
