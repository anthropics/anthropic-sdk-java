package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceValidationPluginErrorObjectTest {

    @Test
    fun create() {
        val pluginMarketplaceValidationPluginErrorObject =
            PluginMarketplaceValidationPluginErrorObject.builder()
                .error("error")
                .errorCode("marketplace_sync_plugin_missing_manifest")
                .name("name")
                .build()

        assertThat(pluginMarketplaceValidationPluginErrorObject.error()).isEqualTo("error")
        assertThat(pluginMarketplaceValidationPluginErrorObject.errorCode())
            .isEqualTo("marketplace_sync_plugin_missing_manifest")
        assertThat(pluginMarketplaceValidationPluginErrorObject.name()).isEqualTo("name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginMarketplaceValidationPluginErrorObject =
            PluginMarketplaceValidationPluginErrorObject.builder()
                .error("error")
                .errorCode("marketplace_sync_plugin_missing_manifest")
                .name("name")
                .build()

        val roundtrippedPluginMarketplaceValidationPluginErrorObject =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginMarketplaceValidationPluginErrorObject),
                jacksonTypeRef<PluginMarketplaceValidationPluginErrorObject>(),
            )

        assertThat(roundtrippedPluginMarketplaceValidationPluginErrorObject)
            .isEqualTo(pluginMarketplaceValidationPluginErrorObject)
    }
}
