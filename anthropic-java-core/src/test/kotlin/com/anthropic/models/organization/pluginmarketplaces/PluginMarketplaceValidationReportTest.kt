package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidationReportTest {

    @Test
    fun create() {
        val pluginMarketplaceValidationReport =
            PluginMarketplaceValidationReport.builder()
                .commitSha("9fceb02d0ae598e95dc970b74767f19372d61af8")
                .manifestError("manifest_error")
                .manifestErrorCode("marketplace_sync_manifest_not_found")
                .addPluginError(
                    PluginMarketplaceValidationPluginErrorObject.builder()
                        .error("error")
                        .errorCode("marketplace_sync_plugin_missing_manifest")
                        .name("name")
                        .build()
                )
                .addPluginWarning(
                    PluginMarketplaceValidationPluginWarnings.builder()
                        .name("name")
                        .addWarning(
                            PluginMarketplaceValidationPluginWarning.builder()
                                .errorCode("marketplace_sync_zipball_symlink_dangling")
                                .message("message")
                                .build()
                        )
                        .build()
                )
                .ref("main")
                .totalPluginCount(0L)
                .valid(false)
                .build()

        assertThat(pluginMarketplaceValidationReport.commitSha())
            .contains("9fceb02d0ae598e95dc970b74767f19372d61af8")
        assertThat(pluginMarketplaceValidationReport.manifestError()).contains("manifest_error")
        assertThat(pluginMarketplaceValidationReport.manifestErrorCode())
            .contains("marketplace_sync_manifest_not_found")
        assertThat(pluginMarketplaceValidationReport.pluginErrors())
            .containsExactly(
                PluginMarketplaceValidationPluginErrorObject.builder()
                    .error("error")
                    .errorCode("marketplace_sync_plugin_missing_manifest")
                    .name("name")
                    .build()
            )
        assertThat(pluginMarketplaceValidationReport.pluginWarnings())
            .containsExactly(
                PluginMarketplaceValidationPluginWarnings.builder()
                    .name("name")
                    .addWarning(
                        PluginMarketplaceValidationPluginWarning.builder()
                            .errorCode("marketplace_sync_zipball_symlink_dangling")
                            .message("message")
                            .build()
                    )
                    .build()
            )
        assertThat(pluginMarketplaceValidationReport.ref()).contains("main")
        assertThat(pluginMarketplaceValidationReport.totalPluginCount()).isEqualTo(0L)
        assertThat(pluginMarketplaceValidationReport.valid()).isEqualTo(false)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginMarketplaceValidationReport =
            PluginMarketplaceValidationReport.builder()
                .commitSha("9fceb02d0ae598e95dc970b74767f19372d61af8")
                .manifestError("manifest_error")
                .manifestErrorCode("marketplace_sync_manifest_not_found")
                .addPluginError(
                    PluginMarketplaceValidationPluginErrorObject.builder()
                        .error("error")
                        .errorCode("marketplace_sync_plugin_missing_manifest")
                        .name("name")
                        .build()
                )
                .addPluginWarning(
                    PluginMarketplaceValidationPluginWarnings.builder()
                        .name("name")
                        .addWarning(
                            PluginMarketplaceValidationPluginWarning.builder()
                                .errorCode("marketplace_sync_zipball_symlink_dangling")
                                .message("message")
                                .build()
                        )
                        .build()
                )
                .ref("main")
                .totalPluginCount(0L)
                .valid(false)
                .build()

        val roundtrippedPluginMarketplaceValidationReport =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginMarketplaceValidationReport),
                jacksonTypeRef<PluginMarketplaceValidationReport>(),
            )

        assertThat(roundtrippedPluginMarketplaceValidationReport)
            .isEqualTo(pluginMarketplaceValidationReport)
    }
}
