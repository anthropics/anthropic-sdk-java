package com.anthropic.models.beta.bedrock.memorystores

import com.anthropic.core.JsonValue
import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryStoreCreateParamsTest {

    @Test
    fun create() {
        BedrockMemoryStoreCreateParams.builder()
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .name("User Preferences")
            .backend(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
            .description("Per-user preferences and project context.")
            .metadata(
                BedrockMemoryStoreCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
            .build()
    }

    @Test
    fun headers() {
        val params =
            BedrockMemoryStoreCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .name("User Preferences")
                .backend(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
                .description("Per-user preferences and project context.")
                .metadata(
                    BedrockMemoryStoreCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "managed-agents-2026-04-01")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params = BedrockMemoryStoreCreateParams.builder().name("User Preferences").build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockMemoryStoreCreateParams.builder()
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .name("User Preferences")
                .backend(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
                .description("Per-user preferences and project context.")
                .metadata(
                    BedrockMemoryStoreCreateParams.Metadata.builder()
                        .putAdditionalProperty("foo", JsonValue.from("string"))
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("User Preferences")
        assertThat(body.backend())
            .contains(BetaManagedAgentsManagedMemoryStoreBackend.builder().build())
        assertThat(body.description()).contains("Per-user preferences and project context.")
        assertThat(body.metadata())
            .contains(
                BedrockMemoryStoreCreateParams.Metadata.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params = BedrockMemoryStoreCreateParams.builder().name("User Preferences").build()

        val body = params._body()

        assertThat(body.name()).isEqualTo("User Preferences")
    }
}
