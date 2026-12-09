package com.anthropic.services.async.beta.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistRetrieveParams
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class IpAllowlistServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val ipAllowlistServiceAsync =
            client.beta().organization().ipAllowlist().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaIpAllowlistFuture =
            ipAllowlistServiceAsync.retrieve(
                IpAllowlistRetrieveParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaIpAllowlist = betaIpAllowlistFuture.get()
        betaIpAllowlist.validate()
    }

    @Test
    fun update() {
        val ipAllowlistServiceAsync =
            client.beta().organization().ipAllowlist().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaIpAllowlistFuture =
            ipAllowlistServiceAsync.update(
                IpAllowlistUpdateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addIpRange("192.0.2.0/24")
                    .addIpRange("2001:db8::/48")
                    .ipRangesVersion(
                        "308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae"
                    )
                    .build()
            )

        val betaIpAllowlist = betaIpAllowlistFuture.get()
        betaIpAllowlist.validate()
    }
}
