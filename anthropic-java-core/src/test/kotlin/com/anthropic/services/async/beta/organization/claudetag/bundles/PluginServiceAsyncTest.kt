package com.anthropic.services.async.beta.organization.claudetag.bundles

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PluginServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val pluginServiceAsync =
            client.beta().organization().claudeTag().bundles().plugins().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundlePluginsFuture =
            pluginServiceAsync.retrieve(
                PluginRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagBundlePlugins = betaClaudeTagBundlePluginsFuture.get()
        betaClaudeTagBundlePlugins.validate()
    }

    @Test
    fun update() {
        val pluginServiceAsync =
            client.beta().organization().claudeTag().bundles().plugins().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundlePluginsFuture =
            pluginServiceAsync.update(
                PluginUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                    .build()
            )

        val betaClaudeTagBundlePlugins = betaClaudeTagBundlePluginsFuture.get()
        betaClaudeTagBundlePlugins.validate()
    }
}
