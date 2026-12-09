package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistRetrieveParams
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class IpAllowlistServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val ipAllowlistService =
            client.beta().organization().ipAllowlist().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaIpAllowlist =
            ipAllowlistService.retrieve(
                IpAllowlistRetrieveParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaIpAllowlist.validate()
    }

    @Test
    fun update() {
        val ipAllowlistService =
            client.beta().organization().ipAllowlist().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaIpAllowlist =
            ipAllowlistService.update(
                IpAllowlistUpdateParams.builder()
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addIpRange("192.0.2.0/24")
                    .addIpRange("2001:db8::/48")
                    .ipRangesVersion(
                        "308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae"
                    )
                    .build()
            )

        betaIpAllowlist.validate()
    }
}
