package com.anthropic.services.blocking.beta.organization.claudetag

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.BundleCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BundleServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bundleService =
            client.beta().organization().claudeTag().bundles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundle =
            bundleService.create(
                BundleCreateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .displayName("display_name")
                    .description("description")
                    .instructions("instructions")
                    .build()
            )

        betaClaudeTagBundle.validate()
    }

    @Test
    fun retrieve() {
        val bundleService =
            client.beta().organization().claudeTag().bundles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundle =
            bundleService.retrieve(
                BundleRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagBundle.validate()
    }

    @Test
    fun update() {
        val bundleService =
            client.beta().organization().claudeTag().bundles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundle =
            bundleService.update(
                BundleUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .description("description")
                    .displayName("display_name")
                    .instructions("instructions")
                    .build()
            )

        betaClaudeTagBundle.validate()
    }

    @Test
    fun list() {
        val bundleService =
            client.beta().organization().claudeTag().bundles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = bundleService.list()

        page.response().validate()
    }
}
