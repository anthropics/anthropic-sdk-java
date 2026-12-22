package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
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
internal class DomainServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val domainService =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomain =
            domainService.create(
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

        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun retrieve() {
        val domainService =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomain =
            domainService.retrieve(
                DomainRetrieveParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun update() {
        val domainService =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagBundleDomain =
            domainService.update(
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

        betaClaudeTagBundleDomain.validate()
    }

    @Test
    fun list() {
        val domainService =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = domainService.list("capp_011CZkZjLP1cWxj5EtMmdgbq")

        page.response().validate()
    }

    @Test
    fun delete() {
        val domainService =
            client.beta().organization().claudeTag().bundles().domains().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaClaudeTagDeletedBundleDomain =
            domainService.delete(
                DomainDeleteParams.builder()
                    .bundleId("capp_011CZkZjLP1cWxj5EtMmdgbq")
                    .domainId("apr_01SvpyRQK3nN6eH9uhRA7n1q")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaClaudeTagDeletedBundleDomain.validate()
    }
}
