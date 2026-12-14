package com.anthropic.services.async.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceRetrieveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceUpdateParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateArchiveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateRepositoryParams
import com.anthropic.models.organization.plugins.PluginInstallationPreference
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class PluginMarketplaceServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val pluginMarketplaceServiceAsync = client.organization().pluginMarketplaces()

        val pluginMarketplaceFuture =
            pluginMarketplaceServiceAsync.retrieve(
                PluginMarketplaceRetrieveParams.builder()
                    .marketplaceId("marketplace_id")
                    .organizationId("organization_id")
                    .build()
            )

        val pluginMarketplace = pluginMarketplaceFuture.get()
        pluginMarketplace.validate()
    }

    @Test
    fun update() {
        val pluginMarketplaceServiceAsync = client.organization().pluginMarketplaces()

        val pluginMarketplaceFuture =
            pluginMarketplaceServiceAsync.update(
                PluginMarketplaceUpdateParams.builder()
                    .marketplaceId("marketplace_id")
                    .defaultInstallationPreference(PluginInstallationPreference.AUTO_INSTALL)
                    .build()
            )

        val pluginMarketplace = pluginMarketplaceFuture.get()
        pluginMarketplace.validate()
    }

    @Test
    fun list() {
        val pluginMarketplaceServiceAsync = client.organization().pluginMarketplaces()

        val pageFuture = pluginMarketplaceServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun validateArchive() {
        val pluginMarketplaceServiceAsync = client.organization().pluginMarketplaces()

        val pluginMarketplaceValidationReportFuture =
            pluginMarketplaceServiceAsync.validateArchive(
                PluginMarketplaceValidateArchiveParams.builder()
                    .archive("Example data".byteInputStream())
                    .build()
            )

        val pluginMarketplaceValidationReport = pluginMarketplaceValidationReportFuture.get()
        pluginMarketplaceValidationReport.validate()
    }

    @Test
    fun validateRepository() {
        val pluginMarketplaceServiceAsync = client.organization().pluginMarketplaces()

        val pluginMarketplaceValidationReportFuture =
            pluginMarketplaceServiceAsync.validateRepository(
                PluginMarketplaceValidateRepositoryParams.builder()
                    .repositoryUrl("https://github.com/example-org/example-marketplace")
                    .ref("main")
                    .build()
            )

        val pluginMarketplaceValidationReport = pluginMarketplaceValidationReportFuture.get()
        pluginMarketplaceValidationReport.validate()
    }
}
