package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceRetrieveParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceUpdateParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceValidateArchiveParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceValidateRepositoryParams
import com.anthropic.models.beta.organization.plugins.BetaPluginInstallationPreference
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
        val pluginMarketplaceService =
            client.beta().organization().pluginMarketplaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginMarketplace =
            pluginMarketplaceService.retrieve(
                PluginMarketplaceRetrieveParams.builder()
                    .marketplaceId("marketplace_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaPluginMarketplace.validate()
    }

    @Test
    fun update() {
        val pluginMarketplaceService =
            client.beta().organization().pluginMarketplaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginMarketplace =
            pluginMarketplaceService.update(
                PluginMarketplaceUpdateParams.builder()
                    .marketplaceId("marketplace_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .defaultInstallationPreference(BetaPluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        betaPluginMarketplace.validate()
    }

    @Test
    fun list() {
        val pluginMarketplaceService =
            client.beta().organization().pluginMarketplaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = pluginMarketplaceService.list()

        page.response().validate()
    }

    @Test
    fun validateArchive() {
        val pluginMarketplaceService =
            client.beta().organization().pluginMarketplaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginMarketplaceValidationReport =
            pluginMarketplaceService.validateArchive(
                PluginMarketplaceValidateArchiveParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .archive("Example data".byteInputStream())
                    .build()
            )

        betaPluginMarketplaceValidationReport.validate()
    }

    @Test
    fun validateRepository() {
        val pluginMarketplaceService =
            client.beta().organization().pluginMarketplaces().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaPluginMarketplaceValidationReport =
            pluginMarketplaceService.validateRepository(
                PluginMarketplaceValidateRepositoryParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .repositoryUrl("https://github.com/example-org/example-marketplace")
                    .ref("main")
                    .build()
            )

        betaPluginMarketplaceValidationReport.validate()
    }
}
