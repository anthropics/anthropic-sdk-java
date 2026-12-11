package com.anthropic.services.async.beta.organization.claudetag.bundles

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RepositoryServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val repositoryServiceAsync =
            client.beta().organization().claudeTag().bundles().repositories().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleRepositoriesFuture =
            repositoryServiceAsync.retrieve(
                RepositoryRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagBundleRepositories = betaClaudeTagBundleRepositoriesFuture.get()
        betaClaudeTagBundleRepositories.validate()
    }

    @Test
    fun update() {
        val repositoryServiceAsync =
            client.beta().organization().claudeTag().bundles().repositories().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleRepositoriesFuture =
            repositoryServiceAsync.update(
                RepositoryUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addReadOnlyRepository("acme/docs")
                    .addRepository("acme/api")
                    .addRepository("acme-labs/*")
                    .build()
            )

        val betaClaudeTagBundleRepositories = betaClaudeTagBundleRepositoriesFuture.get()
        betaClaudeTagBundleRepositories.validate()
    }
}
