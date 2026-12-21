package com.anthropic.services.async.beta.organization.claudetag.bundles

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomainAllow
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomainMatchParam
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomainMatchUpdate
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomainMethod
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class DomainServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val domainServiceAsync =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomainFuture =
            domainServiceAsync.create(
                DomainCreateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .action(BetaClaudeTagBundleDomainAllow.builder().build())
                    .match(
                        BetaClaudeTagBundleDomainMatchParam.builder()
                            .addHost("example.com")
                            .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                            .addPathPattern("string")
                            .addPort(0)
                            .build()
                    )
                    .build()
            )

        val betaClaudeTagBundleDomain = betaClaudeTagBundleDomainFuture.get()
        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun retrieve() {
        val domainServiceAsync =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomainFuture =
            domainServiceAsync.retrieve(
                DomainRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagBundleDomain = betaClaudeTagBundleDomainFuture.get()
        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun update() {
        val domainServiceAsync =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomainFuture =
            domainServiceAsync.update(
                DomainUpdateParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .action(BetaClaudeTagBundleDomainAllow.builder().build())
                    .match(
                        BetaClaudeTagBundleDomainMatchUpdate.builder()
                            .addHost("example.com")
                            .addHost("*.example.com")
                            .addMethod(BetaClaudeTagBundleDomainMethod.GET)
                            .addPathPattern("string")
                            .addPort(0)
                            .build()
                    )
                    .build()
            )

        val betaClaudeTagBundleDomain = betaClaudeTagBundleDomainFuture.get()
        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun list() {
        val domainServiceAsync =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = domainServiceAsync.list("capp_011CZkZjLP1cWxj5EtMmdgbq")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val domainServiceAsync =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedBundleDomainFuture =
            domainServiceAsync.delete(
                DomainDeleteParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaClaudeTagDeletedBundleDomain = betaClaudeTagDeletedBundleDomainFuture.get()
        betaClaudeTagDeletedBundleDomain.validate()
    }
}
