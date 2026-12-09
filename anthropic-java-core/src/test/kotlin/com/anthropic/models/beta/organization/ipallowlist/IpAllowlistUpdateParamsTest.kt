package com.anthropic.models.beta.organization.ipallowlist

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class IpAllowlistUpdateParamsTest {

    @Test
    fun create() {
        IpAllowlistUpdateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .addIpRange("192.0.2.0/24")
            .addIpRange("2001:db8::/48")
            .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
            .build()
    }

    @Test
    fun headers() {
        val params =
            IpAllowlistUpdateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "admin-ip-allowlist-2026-10-22")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            IpAllowlistUpdateParams.builder()
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            IpAllowlistUpdateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        val body = params._body()

        assertThat(body.ipRanges()).containsExactly("192.0.2.0/24", "2001:db8::/48")
        assertThat(body.ipRangesVersion())
            .isEqualTo("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            IpAllowlistUpdateParams.builder()
                .addIpRange("192.0.2.0/24")
                .addIpRange("2001:db8::/48")
                .ipRangesVersion("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
                .build()

        val body = params._body()

        assertThat(body.ipRanges()).containsExactly("192.0.2.0/24", "2001:db8::/48")
        assertThat(body.ipRangesVersion())
            .isEqualTo("308c1d686d21b8f5ba8ad995ce27a5c68ffb2278b0979e6446406b4fdb02a5ae")
    }
}
