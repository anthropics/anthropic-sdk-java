package com.anthropic.models.beta.organization.analytics

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAnalyticsSessionProjectActivityTest {

    @Test
    fun create() {
        val betaAnalyticsSessionProjectActivity =
            BetaAnalyticsSessionProjectActivity.builder()
                .attributedListPrice("attributed_list_price")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdBy(
                    BetaAnalyticsProjectCreatorActor.builder()
                        .emailAddress("email_address")
                        .userId("user_id")
                        .build()
                )
                .currency("currency")
                .distinctSessionCount(0L)
                .distinctUserCount(0L)
                .estimatedOverageSpend("estimated_overage_spend")
                .messageCount(0L)
                .projectId("project_id")
                .projectName("project_name")
                .projectStatus(BetaAnalyticsSessionProjectStatus.ACTIVE)
                .product("product")
                .rbacGroupId("rbac_group_id")
                .rbacGroupName("rbac_group_name")
                .userId("user_id")
                .build()

        assertThat(betaAnalyticsSessionProjectActivity.attributedListPrice())
            .contains("attributed_list_price")
        assertThat(betaAnalyticsSessionProjectActivity.createdAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaAnalyticsSessionProjectActivity.createdBy())
            .contains(
                BetaAnalyticsProjectCreatorActor.builder()
                    .emailAddress("email_address")
                    .userId("user_id")
                    .build()
            )
        assertThat(betaAnalyticsSessionProjectActivity.currency()).contains("currency")
        assertThat(betaAnalyticsSessionProjectActivity.distinctSessionCount()).contains(0L)
        assertThat(betaAnalyticsSessionProjectActivity.distinctUserCount()).isEqualTo(0L)
        assertThat(betaAnalyticsSessionProjectActivity.estimatedOverageSpend())
            .contains("estimated_overage_spend")
        assertThat(betaAnalyticsSessionProjectActivity.messageCount()).isEqualTo(0L)
        assertThat(betaAnalyticsSessionProjectActivity.projectId()).isEqualTo("project_id")
        assertThat(betaAnalyticsSessionProjectActivity.projectName()).contains("project_name")
        assertThat(betaAnalyticsSessionProjectActivity.projectStatus())
            .contains(BetaAnalyticsSessionProjectStatus.ACTIVE)
        assertThat(betaAnalyticsSessionProjectActivity.product()).contains("product")
        assertThat(betaAnalyticsSessionProjectActivity.rbacGroupId()).contains("rbac_group_id")
        assertThat(betaAnalyticsSessionProjectActivity.rbacGroupName()).contains("rbac_group_name")
        assertThat(betaAnalyticsSessionProjectActivity.userId()).contains("user_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAnalyticsSessionProjectActivity =
            BetaAnalyticsSessionProjectActivity.builder()
                .attributedListPrice("attributed_list_price")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .createdBy(
                    BetaAnalyticsProjectCreatorActor.builder()
                        .emailAddress("email_address")
                        .userId("user_id")
                        .build()
                )
                .currency("currency")
                .distinctSessionCount(0L)
                .distinctUserCount(0L)
                .estimatedOverageSpend("estimated_overage_spend")
                .messageCount(0L)
                .projectId("project_id")
                .projectName("project_name")
                .projectStatus(BetaAnalyticsSessionProjectStatus.ACTIVE)
                .product("product")
                .rbacGroupId("rbac_group_id")
                .rbacGroupName("rbac_group_name")
                .userId("user_id")
                .build()

        val roundtrippedBetaAnalyticsSessionProjectActivity =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAnalyticsSessionProjectActivity),
                jacksonTypeRef<BetaAnalyticsSessionProjectActivity>(),
            )

        assertThat(roundtrippedBetaAnalyticsSessionProjectActivity)
            .isEqualTo(betaAnalyticsSessionProjectActivity)
    }
}
