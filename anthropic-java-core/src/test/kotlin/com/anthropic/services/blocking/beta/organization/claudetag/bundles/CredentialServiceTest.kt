package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.BetaClaudeTagBundleCredentialHeaderParam
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CredentialServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val credentialService =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredential =
            credentialService.create(
                CredentialCreateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addAllowedHost("api.example.com")
                    .bearerAuth(
                        listOf(
                            BetaClaudeTagBundleCredentialHeaderParam.builder()
                                .name("Authorization")
                                .value("Bearer YOUR_TOKEN")
                                .build()
                        )
                    )
                    .displayName("Internal billing API")
                    .addPathPrefix("string")
                    .build()
            )

        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun retrieve() {
        val credentialService =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredential =
            credentialService.retrieve(
                CredentialRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun update() {
        val credentialService =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredential =
            credentialService.update(
                CredentialUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addAllowedHost("string")
                    .bearerAuth(
                        listOf(
                            BetaClaudeTagBundleCredentialHeaderParam.builder()
                                .name("name")
                                .value("value")
                                .build()
                        )
                    )
                    .displayName("Internal billing API")
                    .addPathPrefix("string")
                    .build()
            )

        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun list() {
        val credentialService =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = credentialService.list("capp_011CZkZjLP1cWxj5EtMmdgbq")

        page.response().validate()
    }

    @Test
    fun delete() {
        val credentialService =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedBundleCredential =
            credentialService.delete(
                CredentialDeleteParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagDeletedBundleCredential.validate()
    }
}
