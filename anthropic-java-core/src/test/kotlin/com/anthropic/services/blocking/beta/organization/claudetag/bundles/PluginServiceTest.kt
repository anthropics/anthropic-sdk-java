package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PluginServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val pluginService =
            client.beta().organization().claudeTag().bundles().plugins().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundlePlugins =
            pluginService.retrieve(
                PluginRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagBundlePlugins.validate()
    }

    @Test
    fun update() {
        val pluginService =
            client.beta().organization().claudeTag().bundles().plugins().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundlePlugins =
            pluginService.update(
                PluginUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                    .build()
            )

        betaClaudeTagBundlePlugins.validate()
    }
}
