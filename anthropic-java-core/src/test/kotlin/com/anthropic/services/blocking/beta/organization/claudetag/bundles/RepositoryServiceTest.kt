package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RepositoryServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val repositoryService =
            client.beta().organization().claudeTag().bundles().repositories().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleRepositories =
            repositoryService.retrieve(
                RepositoryRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagBundleRepositories.validate()
    }

    @Test
    fun update() {
        val repositoryService =
            client.beta().organization().claudeTag().bundles().repositories().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleRepositories =
            repositoryService.update(
                RepositoryUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addReadOnlyRepository("acme/docs")
                    .addRepository("acme/api")
                    .addRepository("acme-labs/*")
                    .build()
            )

        betaClaudeTagBundleRepositories.validate()
    }
}
