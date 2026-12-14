package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginTest {

    @Test
    fun create() {
        val plugin =
            Plugin.builder()
                .id("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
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
                .latestVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                .manifestVersion("1.2.0")
                .marketplaceId("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
                .name("code-review-helper")
                .organizationInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .organizationInstallationPreferenceInherited(true)
                .owner(PluginOwnerOrganization.builder().build())
                .reach(PluginReach.CONTAINED)
                .servedVersionId("pluginver_01K9wPcHd4Rm2Tx8Vq6Ln3Sb")
                .servedVersionPinned(true)
                .updatedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .build()

        assertThat(plugin.id()).isEqualTo("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
        assertThat(plugin.components().getOrNull())
            .containsExactly(
                PluginComponent.builder()
                    .description("description")
                    .name("review-pr")
                    .type(PluginComponent.Type.SKILL)
                    .build()
            )
        assertThat(plugin.contentScan())
            .contains(
                PluginContentScan.builder()
                    .assessment(PluginContentScan.Assessment.WARN)
                    .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                    .status(PluginContentScan.Status.COMPLETED)
                    .build()
            )
        assertThat(plugin.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
        assertThat(plugin.createdBy())
            .contains(
                PluginActor.ofUser(
                    PluginUserActor.builder()
                        .emailAddress("user@example.com")
                        .userId("user_01WxYzAbCdEfGhJkMnPqRsTu")
                        .build()
                )
            )
        assertThat(plugin.description())
            .contains("Reviews pull requests against your team's conventions.")
        assertThat(plugin.displayName()).contains("Code Review Helper")
        assertThat(plugin.latestVersionId()).isEqualTo("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
        assertThat(plugin.manifestVersion()).contains("1.2.0")
        assertThat(plugin.marketplaceId()).isEqualTo("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
        assertThat(plugin.name()).isEqualTo("code-review-helper")
        assertThat(plugin.organizationInstallationPreference())
            .contains(PluginInstallationPreference.AUTO_INSTALL)
        assertThat(plugin.organizationInstallationPreferenceInherited()).contains(true)
        assertThat(plugin.owner())
            .isEqualTo(PluginOwner.ofOrganization(PluginOwnerOrganization.builder().build()))
        assertThat(plugin.reach()).contains(PluginReach.CONTAINED)
        assertThat(plugin.servedVersionId()).isEqualTo("pluginver_01K9wPcHd4Rm2Tx8Vq6Ln3Sb")
        assertThat(plugin.servedVersionPinned()).isEqualTo(true)
        assertThat(plugin.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val plugin =
            Plugin.builder()
                .id("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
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
                .latestVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                .manifestVersion("1.2.0")
                .marketplaceId("marketplace_01HxQ3v9KpZ2mTn8RwLc4Ys7")
                .name("code-review-helper")
                .organizationInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .organizationInstallationPreferenceInherited(true)
                .owner(PluginOwnerOrganization.builder().build())
                .reach(PluginReach.CONTAINED)
                .servedVersionId("pluginver_01K9wPcHd4Rm2Tx8Vq6Ln3Sb")
                .servedVersionPinned(true)
                .updatedAt(OffsetDateTime.parse("2026-03-14T09:26:53.589793Z"))
                .build()

        val roundtrippedPlugin =
            jsonMapper.readValue(jsonMapper.writeValueAsString(plugin), jacksonTypeRef<Plugin>())

        assertThat(roundtrippedPlugin).isEqualTo(plugin)
    }
}
