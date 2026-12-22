package com.anthropic.services.async.beta.organization.claudetag.bundles

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.BetaClaudeTagBundleCredentialHeaderParam
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class CredentialServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val credentialServiceAsync =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredentialFuture =
            credentialServiceAsync.create(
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

        val betaClaudeTagBundleCredential = betaClaudeTagBundleCredentialFuture.get()
        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun retrieve() {
        val credentialServiceAsync =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredentialFuture =
            credentialServiceAsync.retrieve(
                CredentialRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagBundleCredential = betaClaudeTagBundleCredentialFuture.get()
        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun update() {
        val credentialServiceAsync =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleCredentialFuture =
            credentialServiceAsync.update(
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

        val betaClaudeTagBundleCredential = betaClaudeTagBundleCredentialFuture.get()
        betaClaudeTagBundleCredential.validate()
    }

    @Test
    fun list() {
        val credentialServiceAsync =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = credentialServiceAsync.list("capp_011CZkZjLP1cWxj5EtMmdgbq")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val credentialServiceAsync =
            client.beta().organization().claudeTag().bundles().credentials().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedBundleCredentialFuture =
            credentialServiceAsync.delete(
                CredentialDeleteParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .credentialId("apc_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagDeletedBundleCredential = betaClaudeTagDeletedBundleCredentialFuture.get()
        betaClaudeTagDeletedBundleCredential.validate()
    }
}
