package com.anthropic.services.blocking.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.MultipartField
import com.anthropic.models.organization.plugins.PluginCreateParams
import com.anthropic.models.organization.plugins.PluginRetrieveParams
import com.anthropic.models.organization.plugins.PluginUpdateParams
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
    fun create() {
        val pluginService = client.organization().plugins()

        val plugin =
            pluginService.create(
                PluginCreateParams.builder()
                    .addFile(MultipartField.of("Example data".byteInputStream()))
                    .marketplaceId("marketplace_id")
                    .releaseNotes("release_notes")
                    .build()
            )

        plugin.validate()
    }

    @Test
    fun retrieve() {
        val pluginService = client.organization().plugins()

        val plugin =
            pluginService.retrieve(
                PluginRetrieveParams.builder()
                    .pluginId("plugin_id")
                    .organizationId("organization_id")
                    .build()
            )

        plugin.validate()
    }

    @Test
    fun update() {
        val pluginService = client.organization().plugins()

        val plugin =
            pluginService.update(
                PluginUpdateParams.builder()
                    .pluginId("plugin_id")
                    .servedVersionId("pluginver_01KaZmQpRsTuVwXyZ2b4c6d8")
                    .build()
            )

        plugin.validate()
    }

    @Test
    fun list() {
        val pluginService = client.organization().plugins()

        val page = pluginService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val pluginService = client.organization().plugins()

        val deletedPlugin = pluginService.delete("plugin_id")

        deletedPlugin.validate()
    }
}
