package com.anthropic.services.async.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.core.MultipartField
import com.anthropic.models.organization.plugins.PluginCreateParams
import com.anthropic.models.organization.plugins.PluginRetrieveParams
import com.anthropic.models.organization.plugins.PluginUpdateParams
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
    fun create() {
        val pluginServiceAsync = client.organization().plugins()

        val pluginFuture =
            pluginServiceAsync.create(
                PluginCreateParams.builder()
                    .addFile(MultipartField.of("Example data".byteInputStream()))
                    .marketplaceId("marketplace_id")
                    .releaseNotes("release_notes")
                    .build()
            )

        val plugin = pluginFuture.get()
        plugin.validate()
    }

    @Test
    fun retrieve() {
        val pluginServiceAsync = client.organization().plugins()

        val pluginFuture =
            pluginServiceAsync.retrieve(
                PluginRetrieveParams.builder()
                    .pluginId("plugin_id")
                    .organizationId("organization_id")
                    .build()
            )

        val plugin = pluginFuture.get()
        plugin.validate()
    }

    @Test
    fun update() {
        val pluginServiceAsync = client.organization().plugins()

        val pluginFuture =
            pluginServiceAsync.update(
                PluginUpdateParams.builder()
                    .pluginId("plugin_id")
                    .servedVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                    .build()
            )

        val plugin = pluginFuture.get()
        plugin.validate()
    }

    @Test
    fun list() {
        val pluginServiceAsync = client.organization().plugins()

        val pageFuture = pluginServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val pluginServiceAsync = client.organization().plugins()

        val deletedPluginFuture = pluginServiceAsync.delete("plugin_id")

        val deletedPlugin = deletedPluginFuture.get()
        deletedPlugin.validate()
    }
}
