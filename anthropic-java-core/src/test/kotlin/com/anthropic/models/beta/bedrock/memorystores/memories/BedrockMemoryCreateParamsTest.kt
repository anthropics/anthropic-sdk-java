package com.anthropic.models.beta.bedrock.memorystores.memories

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryCreateParamsTest {

    @Test
    fun create() {
        BedrockMemoryCreateParams.builder()
            .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
            .view(BetaManagedAgentsMemoryView.BASIC)
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .content("content")
            .path("/P")
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .content("content")
                .path("/P")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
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
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .content("content")
                .path("/P")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("view", "basic").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .content("content")
                .path("/P")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
                .build()

        val body = params._body()

        assertThat(body.content()).contains("content")
        assertThat(body.path()).isEqualTo("/P")
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockMemoryCreateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .content("content")
                .path("/P")
                .build()

        val body = params._body()

        assertThat(body.content()).contains("content")
        assertThat(body.path()).isEqualTo("/P")
    }
}
