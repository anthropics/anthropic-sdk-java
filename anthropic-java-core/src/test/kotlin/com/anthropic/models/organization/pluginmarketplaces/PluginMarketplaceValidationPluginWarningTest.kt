package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidationPluginWarningTest {

    @Test
    fun create() {
        val pluginMarketplaceValidationPluginWarning =
            PluginMarketplaceValidationPluginWarning.builder()
                .errorCode("marketplace_sync_zipball_symlink_dangling")
                .message("message")
                .build()

        assertThat(pluginMarketplaceValidationPluginWarning.errorCode())
            .isEqualTo("marketplace_sync_zipball_symlink_dangling")
        assertThat(pluginMarketplaceValidationPluginWarning.message()).isEqualTo("message")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginMarketplaceValidationPluginWarning =
            PluginMarketplaceValidationPluginWarning.builder()
                .errorCode("marketplace_sync_zipball_symlink_dangling")
                .message("message")
                .build()

        val roundtrippedPluginMarketplaceValidationPluginWarning =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginMarketplaceValidationPluginWarning),
                jacksonTypeRef<PluginMarketplaceValidationPluginWarning>(),
            )

        assertThat(roundtrippedPluginMarketplaceValidationPluginWarning)
            .isEqualTo(pluginMarketplaceValidationPluginWarning)
    }
}
