package com.anthropic.models.beta.organization.analytics.projects

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsProjectCreatorActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsSessionProjectActivity
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsSessionProjectStatus
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ProjectListPageResponseTest {

    @Test
    fun create() {
        val projectListPageResponse =
            ProjectListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        assertThat(projectListPageResponse.data())
            .containsExactly(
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
            )
        assertThat(projectListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val projectListPageResponse =
            ProjectListPageResponse.builder()
                .addData(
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
                )
                .nextPage("next_page")
                .build()

        val roundtrippedProjectListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(projectListPageResponse),
                jacksonTypeRef<ProjectListPageResponse>(),
            )

        assertThat(roundtrippedProjectListPageResponse).isEqualTo(projectListPageResponse)
    }
}
