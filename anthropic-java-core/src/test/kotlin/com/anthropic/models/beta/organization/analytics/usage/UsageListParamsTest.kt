package com.anthropic.models.beta.organization.analytics.usage

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsActorType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsClaudeTagCategory
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsContextWindow
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsInferenceGeoFilter
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsServiceTier
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsSpeed
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsTimeBucketWidth
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsUsageCostProductFilter
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsUsageCostSortOrder
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UsageListParamsTest {

    @Test
    fun create() {
        UsageListParams.builder()
            .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
            .addActorId("user_01WxYzAbCdEfGhJkMnPqRsTu")
            .addActorType(BetaAnalyticsActorType.SERVICE_ACCOUNT_ACTOR)
            .addAgentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
            .addApiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
            .addClaudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
            .addClaudeTagCategory(BetaAnalyticsClaudeTagCategory.ENGAGED)
            .addClaudeTagUserId("U0123ABCDEF")
            .addContextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
            .addDeploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
            .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
            .addEnvironmentId("env_017oTjuGedHtjhJauVC5xGJD")
            .excludeDeletedUsers(true)
            .addGroupBy(BetaAnalyticsUsageGroupBy.ACTOR)
            .addInferenceGeo(BetaAnalyticsInferenceGeoFilter.GLOBAL)
            .limit(1L)
            .addModel("string")
            .order(BetaAnalyticsUsageCostSortOrder.ASC)
            .orderBy(BetaAnalyticsUsageOrderBy.OUTPUT_TOKENS)
            .addOrganizationId("12345678-1234-5678-1234-567812345678")
            .page("page")
            .addProduct(BetaAnalyticsUsageCostProductFilter.CHAT)
            .addRbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
            .addServiceTier(BetaAnalyticsServiceTier.BATCH)
            .addSessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
            .addSlackChannelId("C0123ABCDEF")
            .addSpeed(BetaAnalyticsSpeed.FAST)
            .tags(
                UsageListParams.Tags.builder()
                    .claudeApps(
                        UsageListParams.Tags.ClaudeApps.builder()
                            .putAdditionalProperties("foo", listOf("string"))
                            .build()
                    )
                    .claudeProject(
                        UsageListParams.Tags.ClaudeProject.builder()
                            .putAdditionalProperties("foo", listOf("string"))
                            .build()
                    )
                    .build()
            )
            .timeBucketWidth(BetaAnalyticsTimeBucketWidth.DAY)
            .addUserProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
            .addWorkspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .build()
    }

    @Test
    fun headers() {
        val params =
            UsageListParams.builder()
                .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                .addActorId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .addActorType(BetaAnalyticsActorType.SERVICE_ACCOUNT_ACTOR)
                .addAgentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                .addApiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                .addClaudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                .addClaudeTagCategory(BetaAnalyticsClaudeTagCategory.ENGAGED)
                .addClaudeTagUserId("U0123ABCDEF")
                .addContextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
                .addDeploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
                .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
                .addEnvironmentId("env_017oTjuGedHtjhJauVC5xGJD")
                .excludeDeletedUsers(true)
                .addGroupBy(BetaAnalyticsUsageGroupBy.ACTOR)
                .addInferenceGeo(BetaAnalyticsInferenceGeoFilter.GLOBAL)
                .limit(1L)
                .addModel("string")
                .order(BetaAnalyticsUsageCostSortOrder.ASC)
                .orderBy(BetaAnalyticsUsageOrderBy.OUTPUT_TOKENS)
                .addOrganizationId("12345678-1234-5678-1234-567812345678")
                .page("page")
                .addProduct(BetaAnalyticsUsageCostProductFilter.CHAT)
                .addRbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .addServiceTier(BetaAnalyticsServiceTier.BATCH)
                .addSessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
                .addSlackChannelId("C0123ABCDEF")
                .addSpeed(BetaAnalyticsSpeed.FAST)
                .tags(
                    UsageListParams.Tags.builder()
                        .claudeApps(
                            UsageListParams.Tags.ClaudeApps.builder()
                                .putAdditionalProperties("foo", listOf("string"))
                                .build()
                        )
                        .claudeProject(
                            UsageListParams.Tags.ClaudeProject.builder()
                                .putAdditionalProperties("foo", listOf("string"))
                                .build()
                        )
                        .build()
                )
                .timeBucketWidth(BetaAnalyticsTimeBucketWidth.DAY)
                .addUserProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
                .addWorkspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "analytics-usage-cost-2026-08-24")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            UsageListParams.builder()
                .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            UsageListParams.builder()
                .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                .addActorId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                .addActorType(BetaAnalyticsActorType.SERVICE_ACCOUNT_ACTOR)
                .addAgentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                .addApiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                .addClaudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                .addClaudeTagCategory(BetaAnalyticsClaudeTagCategory.ENGAGED)
                .addClaudeTagUserId("U0123ABCDEF")
                .addContextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
                .addDeploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
                .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
                .addEnvironmentId("env_017oTjuGedHtjhJauVC5xGJD")
                .excludeDeletedUsers(true)
                .addGroupBy(BetaAnalyticsUsageGroupBy.ACTOR)
                .addInferenceGeo(BetaAnalyticsInferenceGeoFilter.GLOBAL)
                .limit(1L)
                .addModel("string")
                .order(BetaAnalyticsUsageCostSortOrder.ASC)
                .orderBy(BetaAnalyticsUsageOrderBy.OUTPUT_TOKENS)
                .addOrganizationId("12345678-1234-5678-1234-567812345678")
                .page("page")
                .addProduct(BetaAnalyticsUsageCostProductFilter.CHAT)
                .addRbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                .addServiceTier(BetaAnalyticsServiceTier.BATCH)
                .addSessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
                .addSlackChannelId("C0123ABCDEF")
                .addSpeed(BetaAnalyticsSpeed.FAST)
                .tags(
                    UsageListParams.Tags.builder()
                        .claudeApps(
                            UsageListParams.Tags.ClaudeApps.builder()
                                .putAdditionalProperties("foo", listOf("string"))
                                .build()
                        )
                        .claudeProject(
                            UsageListParams.Tags.ClaudeProject.builder()
                                .putAdditionalProperties("foo", listOf("string"))
                                .build()
                        )
                        .build()
                )
                .timeBucketWidth(BetaAnalyticsTimeBucketWidth.DAY)
                .addUserProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
                .addWorkspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(
                QueryParams.builder()
                    .put("starting_at", "2026-09-01T00:00:00Z")
                    .put("actor_ids[]", "user_01WxYzAbCdEfGhJkMnPqRsTu")
                    .put("actor_types[]", "service_account_actor")
                    .put("agent_ids[]", "agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                    .put("api_key_ids[]", "apikey_01BcDeFgHjKmNpQrStUvWxYz")
                    .put("claude_project_ids[]", "claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                    .put("claude_tag_categories[]", "engaged")
                    .put("claude_tag_user_ids[]", "U0123ABCDEF")
                    .put("context_windows[]", "0-200k")
                    .put("deployment_ids[]", "depl_01JFC6ihzZHtAuyHsaENdJhY")
                    .put("ending_at", "2026-10-01T00:00:00Z")
                    .put("environment_ids[]", "env_017oTjuGedHtjhJauVC5xGJD")
                    .put("exclude_deleted_users", "true")
                    .put("group_by[]", "actor")
                    .put("inference_geos[]", "global")
                    .put("limit", "1")
                    .put("models[]", "string")
                    .put("order", "asc")
                    .put("order_by", "output_tokens")
                    .put("organization_ids[]", "12345678-1234-5678-1234-567812345678")
                    .put("page", "page")
                    .put("products[]", "chat")
                    .put("rbac_group_ids[]", "rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                    .put("service_tiers[]", "batch")
                    .put("session_ids[]", "sesn_0187kPDyNCwibNNvfaPEApCJ")
                    .put("slack_channel_ids[]", "C0123ABCDEF")
                    .put("speeds[]", "fast")
                    .put("tags[claude_apps][foo][]", "string")
                    .put("tags[claude_project][foo][]", "string")
                    .put("time_bucket_width", "1d")
                    .put("user_profile_ids[]", "uprof_01M33NeYUQK2WV9PpYcsPHLi")
                    .put("workspace_ids[]", "wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                    .build()
            )
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            UsageListParams.builder()
                .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams)
            .isEqualTo(QueryParams.builder().put("starting_at", "2026-09-01T00:00:00Z").build())
    }
}
