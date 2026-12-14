package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidationPluginWarningsTest {

    @Test
    fun create() {
        val pluginMarketplaceValidationPluginWarnings =
            PluginMarketplaceValidationPluginWarnings.builder()
                .name("name")
                .addWarning(
                    PluginMarketplaceValidationPluginWarning.builder()
                        .errorCode("marketplace_sync_zipball_symlink_dangling")
                        .message("message")
                        .build()
                )
                .build()

        assertThat(pluginMarketplaceValidationPluginWarnings.name()).isEqualTo("name")
        assertThat(pluginMarketplaceValidationPluginWarnings.warnings())
            .containsExactly(
                PluginMarketplaceValidationPluginWarning.builder()
                    .errorCode("marketplace_sync_zipball_symlink_dangling")
                    .message("message")
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginMarketplaceValidationPluginWarnings =
            PluginMarketplaceValidationPluginWarnings.builder()
                .name("name")
                .addWarning(
                    PluginMarketplaceValidationPluginWarning.builder()
                        .errorCode("marketplace_sync_zipball_symlink_dangling")
                        .message("message")
                        .build()
                )
                .build()

        val roundtrippedPluginMarketplaceValidationPluginWarnings =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginMarketplaceValidationPluginWarnings),
                jacksonTypeRef<PluginMarketplaceValidationPluginWarnings>(),
            )

        assertThat(roundtrippedPluginMarketplaceValidationPluginWarnings)
            .isEqualTo(pluginMarketplaceValidationPluginWarnings)
    }
}
