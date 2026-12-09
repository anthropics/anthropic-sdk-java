package com.anthropic.models.beta.organization.claudetag.bundles.plugins

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginUpdateParamsTest {

    @Test
    fun create() {
        PluginUpdateParams.builder()
            .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
            .build()
    }

    @Test
    fun pathParams() {
        val params = PluginUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        assertThat(params._pathParam(0)).isEqualTo("capp_011CZkZjLP1cWxj5EtMmdgbq")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            PluginUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "experimental-claude-tag-2026-10-21")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = PluginUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            PluginUpdateParams.builder()
                .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addPluginId("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
                .build()

        val body = params._body()

        assertThat(body.pluginIds().getOrNull()).containsExactly("plugin_01JyHfbRkZvD1gW7oTqXc3Ne")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = PluginUpdateParams.builder().bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq").build()

        val body = params._body()
    }
}
