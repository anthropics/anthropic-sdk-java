package com.anthropic.models.beta.bedrock.memorystores.memories

import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsPrecondition
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockMemoryUpdateParamsTest {

    @Test
    fun create() {
        BedrockMemoryUpdateParams.builder()
            .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
            .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
            .view(BetaManagedAgentsMemoryView.BASIC)
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .content("content")
            .path("/P")
            .precondition(
                BetaManagedAgentsPrecondition.builder()
                    .contentSha256(
                        "210b9798eb53baa4e69d31c1071cf03d212b8ad0ca30cf321e0ea82e120aac26"
                    )
                    .build()
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .build()

        assertThat(params._pathParam(0)).isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        assertThat(params._pathParam(1)).isEqualTo("mem_011CZkZ9X2dpNyB6YbtxvB6e")
        // out-of-bound path param
        assertThat(params._pathParam(2)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
                .precondition(
                    BetaManagedAgentsPrecondition.builder()
                        .contentSha256(
                            "210b9798eb53baa4e69d31c1071cf03d212b8ad0ca30cf321e0ea82e120aac26"
                        )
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
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun queryParams() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
                .precondition(
                    BetaManagedAgentsPrecondition.builder()
                        .contentSha256(
                            "210b9798eb53baa4e69d31c1071cf03d212b8ad0ca30cf321e0ea82e120aac26"
                        )
                        .build()
                )
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().put("view", "basic").build())
    }

    @Test
    fun queryParamsWithoutOptionalFields() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .build()

        val queryParams = params._queryParams()

        assertThat(queryParams).isEqualTo(QueryParams.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .view(BetaManagedAgentsMemoryView.BASIC)
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .content("content")
                .path("/P")
                .precondition(
                    BetaManagedAgentsPrecondition.builder()
                        .contentSha256(
                            "210b9798eb53baa4e69d31c1071cf03d212b8ad0ca30cf321e0ea82e120aac26"
                        )
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.content()).contains("content")
        assertThat(body.path()).contains("/P")
        assertThat(body.precondition())
            .contains(
                BetaManagedAgentsPrecondition.builder()
                    .contentSha256(
                        "210b9798eb53baa4e69d31c1071cf03d212b8ad0ca30cf321e0ea82e120aac26"
                    )
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockMemoryUpdateParams.builder()
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                .build()

        val body = params._body()
    }
}
