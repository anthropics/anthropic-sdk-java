package com.anthropic.models.beta.organization.analytics.cost

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsActorType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsClaudeTagCategory
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsContextWindow
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsGroupedCostType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsReportUserActor
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsServiceTier
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsSpeed
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsTokenType
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsUsageCostInferenceGeo
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CostListPageResponseTest {

    @Test
    fun create() {
        val costListPageResponse =
            CostListPageResponse.builder()
                .addData(
                    BetaAnalyticsCostItem.builder()
                        .cost(
                            BetaAnalyticsCostMetrics.builder()
                                .amount("41280.000000")
                                .currency("USD")
                                .listAmount("51600.000000")
                                .requests(128L)
                                .build()
                        )
                        .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
                        .group(
                            BetaAnalyticsCostGroup.builder()
                                .actor(
                                    BetaAnalyticsReportUserActor.builder()
                                        .deleted(false)
                                        .emailAddress("user@example.com")
                                        .name("Jane Doe")
                                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                        .build()
                                )
                                .actorType(BetaAnalyticsActorType.USER_ACTOR)
                                .agentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                                .apiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                                .claudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                                .claudeTagCategory(BetaAnalyticsClaudeTagCategory.DM)
                                .claudeTagUserId("U0123ABCDEF")
                                .contextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
                                .costType(BetaAnalyticsGroupedCostType.TOKENS)
                                .deploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
                                .environmentId("env_017oTjuGedHtjhJauVC5xGJD")
                                .inferenceGeo(BetaAnalyticsUsageCostInferenceGeo.GLOBAL)
                                .model("claude-opus-5-5")
                                .organizationId("12345678-1234-5678-1234-567812345678")
                                .product("chat")
                                .rbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                                .serviceTier(BetaAnalyticsServiceTier.STANDARD)
                                .sessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
                                .slackChannelId("C0123ABCDEF")
                                .speed(BetaAnalyticsSpeed.FAST)
                                .tags(
                                    BetaAnalyticsCostGroup.Tags.builder()
                                        .putAdditionalProperty(
                                            "foo",
                                            JsonValue.from(mapOf("foo" to "string")),
                                        )
                                        .build()
                                )
                                .tokenType(
                                    BetaAnalyticsTokenType.CACHE_CREATION_EPHEMERAL_1H_INPUT_TOKENS
                                )
                                .userProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
                                .workspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                                .build()
                        )
                        .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                        .build()
                )
                .dataRefreshedAt(OffsetDateTime.parse("2026-10-01T04:02:11Z"))
                .hasMore(true)
                .nextPage("next_page")
                .build()

        assertThat(costListPageResponse.data())
            .containsExactly(
                BetaAnalyticsCostItem.builder()
                    .cost(
                        BetaAnalyticsCostMetrics.builder()
                            .amount("41280.000000")
                            .currency("USD")
                            .listAmount("51600.000000")
                            .requests(128L)
                            .build()
                    )
                    .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
                    .group(
                        BetaAnalyticsCostGroup.builder()
                            .actor(
                                BetaAnalyticsReportUserActor.builder()
                                    .deleted(false)
                                    .emailAddress("user@example.com")
                                    .name("Jane Doe")
                                    .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                    .build()
                            )
                            .actorType(BetaAnalyticsActorType.USER_ACTOR)
                            .agentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                            .apiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                            .claudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                            .claudeTagCategory(BetaAnalyticsClaudeTagCategory.DM)
                            .claudeTagUserId("U0123ABCDEF")
                            .contextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
                            .costType(BetaAnalyticsGroupedCostType.TOKENS)
                            .deploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
                            .environmentId("env_017oTjuGedHtjhJauVC5xGJD")
                            .inferenceGeo(BetaAnalyticsUsageCostInferenceGeo.GLOBAL)
                            .model("claude-opus-5-5")
                            .organizationId("12345678-1234-5678-1234-567812345678")
                            .product("chat")
                            .rbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                            .serviceTier(BetaAnalyticsServiceTier.STANDARD)
                            .sessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
                            .slackChannelId("C0123ABCDEF")
                            .speed(BetaAnalyticsSpeed.FAST)
                            .tags(
                                BetaAnalyticsCostGroup.Tags.builder()
                                    .putAdditionalProperty(
                                        "foo",
                                        JsonValue.from(mapOf("foo" to "string")),
                                    )
                                    .build()
                            )
                            .tokenType(
                                BetaAnalyticsTokenType.CACHE_CREATION_EPHEMERAL_1H_INPUT_TOKENS
                            )
                            .userProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
                            .workspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                            .build()
                    )
                    .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                    .build()
            )
        assertThat(costListPageResponse.dataRefreshedAt())
            .contains(OffsetDateTime.parse("2026-10-01T04:02:11Z"))
        assertThat(costListPageResponse.hasMore()).isEqualTo(true)
        assertThat(costListPageResponse.nextPage()).contains("next_page")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val costListPageResponse =
            CostListPageResponse.builder()
                .addData(
                    BetaAnalyticsCostItem.builder()
                        .cost(
                            BetaAnalyticsCostMetrics.builder()
                                .amount("41280.000000")
                                .currency("USD")
                                .listAmount("51600.000000")
                                .requests(128L)
                                .build()
                        )
                        .endingAt(OffsetDateTime.parse("2026-10-01T00:00:00Z"))
                        .group(
                            BetaAnalyticsCostGroup.builder()
                                .actor(
                                    BetaAnalyticsReportUserActor.builder()
                                        .deleted(false)
                                        .emailAddress("user@example.com")
                                        .name("Jane Doe")
                                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                        .build()
                                )
                                .actorType(BetaAnalyticsActorType.USER_ACTOR)
                                .agentId("agent_01VHd3EAGJ6PLkP9LM7DDu3f")
                                .apiKeyId("apikey_01BcDeFgHjKmNpQrStUvWxYz")
                                .claudeProjectId("claude_proj_01Nm7PqRsTuVwXyZaBcDeFgH")
                                .claudeTagCategory(BetaAnalyticsClaudeTagCategory.DM)
                                .claudeTagUserId("U0123ABCDEF")
                                .contextWindow(BetaAnalyticsContextWindow.FROM_0_TO_200K)
                                .costType(BetaAnalyticsGroupedCostType.TOKENS)
                                .deploymentId("depl_01JFC6ihzZHtAuyHsaENdJhY")
                                .environmentId("env_017oTjuGedHtjhJauVC5xGJD")
                                .inferenceGeo(BetaAnalyticsUsageCostInferenceGeo.GLOBAL)
                                .model("claude-opus-5-5")
                                .organizationId("12345678-1234-5678-1234-567812345678")
                                .product("chat")
                                .rbacGroupId("rbac_group_012rppKaSVsmTo6NqRDXQXNF")
                                .serviceTier(BetaAnalyticsServiceTier.STANDARD)
                                .sessionId("sesn_0187kPDyNCwibNNvfaPEApCJ")
                                .slackChannelId("C0123ABCDEF")
                                .speed(BetaAnalyticsSpeed.FAST)
                                .tags(
                                    BetaAnalyticsCostGroup.Tags.builder()
                                        .putAdditionalProperty(
                                            "foo",
                                            JsonValue.from(mapOf("foo" to "string")),
                                        )
                                        .build()
                                )
                                .tokenType(
                                    BetaAnalyticsTokenType.CACHE_CREATION_EPHEMERAL_1H_INPUT_TOKENS
                                )
                                .userProfileId("uprof_01M33NeYUQK2WV9PpYcsPHLi")
                                .workspaceId("wrkspc_01AbCdEfGhJkLmNpQrStUvWx")
                                .build()
                        )
                        .startingAt(OffsetDateTime.parse("2026-09-01T00:00:00Z"))
                        .build()
                )
                .dataRefreshedAt(OffsetDateTime.parse("2026-10-01T04:02:11Z"))
                .hasMore(true)
                .nextPage("next_page")
                .build()

        val roundtrippedCostListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(costListPageResponse),
                jacksonTypeRef<CostListPageResponse>(),
            )

        assertThat(roundtrippedCostListPageResponse).isEqualTo(costListPageResponse)
    }
}
