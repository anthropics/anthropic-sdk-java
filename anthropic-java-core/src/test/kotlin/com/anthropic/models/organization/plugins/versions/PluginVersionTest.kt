package com.anthropic.models.organization.plugins.versions

import com.anthropic.core.jsonMapper
import com.anthropic.models.organization.plugins.PluginActor
import com.anthropic.models.organization.plugins.PluginComponent
import com.anthropic.models.organization.plugins.PluginContentScan
import com.anthropic.models.organization.plugins.PluginReach
import com.anthropic.models.organization.plugins.PluginUserActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginVersionTest {

    @Test
    fun create() {
        val pluginVersion =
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

        assertThat(pluginVersion.id()).isEqualTo("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
        assertThat(pluginVersion.components().getOrNull())
            .containsExactly(
                PluginComponent.builder()
                    .description("description")
                    .name("review-pr")
                    .type(PluginComponent.Type.SKILL)
                    .build()
            )
        assertThat(pluginVersion.contentScan())
            .contains(
                PluginContentScan.builder()
                    .assessment(PluginContentScan.Assessment.WARN)
                    .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                    .status(PluginContentScan.Status.COMPLETED)
                    .build()
            )
        assertThat(pluginVersion.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(pluginVersion.createdBy())
            .contains(
                PluginActor.ofUser(
                    PluginUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(pluginVersion.description())
            .contains("Reviews pull requests against your team's conventions.")
        assertThat(pluginVersion.displayName()).contains("Code Review Helper")
        assertThat(pluginVersion.manifestVersion()).contains("1.2.0")
        assertThat(pluginVersion.pluginId()).isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(pluginVersion.reach()).contains(PluginReach.CONTAINED)
        assertThat(pluginVersion.releaseNotes())
            .contains("Adds a review checklist for database migrations.")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginVersion =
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

        val roundtrippedPluginVersion =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginVersion),
                jacksonTypeRef<PluginVersion>(),
            )

        assertThat(roundtrippedPluginVersion).isEqualTo(pluginVersion)
    }
}
