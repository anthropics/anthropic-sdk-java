package com.anthropic.models.organization.plugins.versions

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginComponent
import com.anthropic.models.organization.plugins.PluginContentScan
import com.anthropic.models.organization.plugins.PluginReach
import com.anthropic.models.organization.plugins.PluginUserActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class VersionListPageResponseTest {

    @Test
    fun create() {
        val versionListPageResponse =
            VersionListPageResponse.builder()
                .addData(
                    PluginVersion.builder()
                        .id("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                        .addComponent(
                            PluginComponent.builder()
                                .description("description")
                                .name("review-pr")
                                .type(PluginComponent.Type.SKILL)
                                .build()
                        )
                        .contentScan(
                            PluginContentScan.builder()
                                .assessment(PluginContentScan.Assessment.WARN)
                                .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                                .status(PluginContentScan.Status.COMPLETED)
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                        .createdBy(
                            PluginUserActor.builder()
                                .emailAddress("user@example.com")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .description("Reviews pull requests against your team's conventions.")
                        .displayName("Code Review Helper")
                        .manifestVersion("1.2.0")
                        .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                        .reach(PluginReach.CONTAINED)
                        .releaseNotes("Adds a review checklist for database migrations.")
                        .build()
                )
                .nextPage("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
                .build()

        assertThat(versionListPageResponse.data())
            .containsExactly(
                PluginVersion.builder()
                    .id("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                    .addComponent(
                        PluginComponent.builder()
                            .description("description")
                            .name("review-pr")
                            .type(PluginComponent.Type.SKILL)
                            .build()
                    )
                    .contentScan(
                        PluginContentScan.builder()
                            .assessment(PluginContentScan.Assessment.WARN)
                            .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                            .status(PluginContentScan.Status.COMPLETED)
                            .build()
                    )
                    .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                    .createdBy(
                        PluginUserActor.builder()
                            .emailAddress("user@example.com")
                            .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                            .build()
                    )
                    .description("Reviews pull requests against your team's conventions.")
                    .displayName("Code Review Helper")
                    .manifestVersion("1.2.0")
                    .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                    .reach(PluginReach.CONTAINED)
                    .releaseNotes("Adds a review checklist for database migrations.")
                    .build()
            )
        assertThat(versionListPageResponse.nextPage()).contains("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val versionListPageResponse =
            VersionListPageResponse.builder()
                .addData(
                    PluginVersion.builder()
                        .id("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                        .addComponent(
                            PluginComponent.builder()
                                .description("description")
                                .name("review-pr")
                                .type(PluginComponent.Type.SKILL)
                                .build()
                        )
                        .contentScan(
                            PluginContentScan.builder()
                                .assessment(PluginContentScan.Assessment.WARN)
                                .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                                .status(PluginContentScan.Status.COMPLETED)
                                .build()
                        )
                        .createdAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                        .createdBy(
                            PluginUserActor.builder()
                                .emailAddress("user@example.com")
                                .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                                .build()
                        )
                        .description("Reviews pull requests against your team's conventions.")
                        .displayName("Code Review Helper")
                        .manifestVersion("1.2.0")
                        .pluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                        .reach(PluginReach.CONTAINED)
                        .releaseNotes("Adds a review checklist for database migrations.")
                        .build()
                )
                .nextPage("page_MjAyNi0wOS0xNlQxNDowNTowOVo")
                .build()

        val roundtrippedVersionListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(versionListPageResponse),
                jacksonTypeRef<VersionListPageResponse>(),
            )

        assertThat(roundtrippedVersionListPageResponse).isEqualTo(versionListPageResponse)
    }
}
