package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.models.organization.plugins.PluginInstallationPreference
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceUpdateParamsTest {

    @Test
    fun create() {
        PluginMarketplaceUpdateParams.builder()
            .marketplaceId("marketplace_id")
            .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("marketplace_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.defaultInstallationPreference())
            .isEqualTo(PluginInstallationPreference.AUTO_INSTALL)
    }
}
