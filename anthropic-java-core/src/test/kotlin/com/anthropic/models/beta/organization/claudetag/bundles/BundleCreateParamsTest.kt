package com.anthropic.models.beta.organization.claudetag.bundles

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BundleCreateParamsTest {

    @Test
    fun create() {
        BundleCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .displayName("display_name")
            .description("description")
            .instructions("instructions")
            .build()
    }

    @Test
    fun headers() {
        val params =
            BundleCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .displayName("display_name")
                .description("description")
                .instructions("instructions")
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "experimental-claude-tag-2026-10-21")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = BundleCreateParams.builder().displayName("display_name").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BundleCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .displayName("display_name")
                .description("description")
                .instructions("instructions")
                .build()

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
        assertThat(body.description()).contains("description")
        assertThat(body.instructions()).contains("instructions")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = BundleCreateParams.builder().displayName("display_name").build()

        val body = params._body()

        assertThat(body.displayName()).isEqualTo("display_name")
    }
}
