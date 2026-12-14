package com.anthropic.models.beta.organization.pluginmarketplaces

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginMarketplaceUpdateParamsTest {

    @Test
    fun create() {
        PluginMarketplaceUpdateParams.builder()
            .marketplaceId("marketplace_id")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        assertThat(params._pathParam(0)).isEqualTo("marketplace_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put("anthropic-beta", listOf("computer-use-2024-10-22").joinToString(","))
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.defaultInstallationPreference())
            .isEqualTo(BetaPluginInstallationPreference.AUTO_INSTALL)
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            PluginMarketplaceUpdateParams.builder()
                .marketplaceId("marketplace_id")
                .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                .build()

        val body = params._body()

        assertThat(body.defaultInstallationPreference())
            .isEqualTo(BetaPluginInstallationPreference.AUTO_INSTALL)
    }
}
