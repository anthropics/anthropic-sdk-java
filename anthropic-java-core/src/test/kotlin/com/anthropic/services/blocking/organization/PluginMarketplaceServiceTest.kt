package com.anthropic.services.blocking.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceRetrieveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceUpdateParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateArchiveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateRepositoryParams
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PluginMarketplaceServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val pluginMarketplaceService = client.organization().pluginMarketplaces()

        val pluginMarketplace =
            pluginMarketplaceService.retrieve(
                PluginMarketplaceRetrieveParams.builder()
                    .marketplaceId("marketplace_id")
                    .organizationId("organization_id")
                    .build()
            )

        pluginMarketplace.validate()
    }

    @Test
    fun update() {
        val pluginMarketplaceService = client.organization().pluginMarketplaces()

        val pluginMarketplace =
            pluginMarketplaceService.update(
                PluginMarketplaceUpdateParams.builder()
                    .marketplaceId("marketplace_id")
                    .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        pluginMarketplace.validate()
    }

    @Test
    fun list() {
        val pluginMarketplaceService = client.organization().pluginMarketplaces()

        val page = pluginMarketplaceService.list()

        page.response().validate()
    }

    @Test
    fun validateArchive() {
        val pluginMarketplaceService = client.organization().pluginMarketplaces()

        val pluginMarketplaceValidationReport =
            pluginMarketplaceService.validateArchive(
                PluginMarketplaceValidateArchiveParams.builder()
                    .archive("Example data".byteInputStream())
                    .build()
            )

        pluginMarketplaceValidationReport.validate()
    }

    @Test
    fun validateRepository() {
        val pluginMarketplaceService = client.organization().pluginMarketplaces()

        val pluginMarketplaceValidationReport =
            pluginMarketplaceService.validateRepository(
                PluginMarketplaceValidateRepositoryParams.builder()
                    .repositoryUrl("https://github.com/example-org/example-marketplace")
                    .ref("main")
                    .build()
            )

        pluginMarketplaceValidationReport.validate()
    }
}
