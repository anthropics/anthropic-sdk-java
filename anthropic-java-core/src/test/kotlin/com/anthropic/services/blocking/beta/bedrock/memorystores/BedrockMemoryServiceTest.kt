package com.anthropic.services.blocking.beta.bedrock.memorystores

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryCreateParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryUpdateParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsPrecondition
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockMemoryServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bedrockMemoryService =
            client.beta().bedrock().memoryStores().memories().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsMemory =
            bedrockMemoryService.create(
                BedrockMemoryCreateParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .view(BetaManagedAgentsMemoryView.BASIC)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .content("content")
                    .path("/P")
                    .build()
            )

        betaManagedAgentsMemory.validate()
    }

    @Test
    fun retrieve() {
        val bedrockMemoryService =
            client.beta().bedrock().memoryStores().memories().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsMemory =
            bedrockMemoryService.retrieve(
                BedrockMemoryRetrieveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                    .view(BetaManagedAgentsMemoryView.BASIC)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsMemory.validate()
    }

    @Test
    fun update() {
        val bedrockMemoryService =
            client.beta().bedrock().memoryStores().memories().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsMemory =
            bedrockMemoryService.update(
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
            )

        betaManagedAgentsMemory.validate()
    }

    @Test
    fun list() {
        val bedrockMemoryService =
            client.beta().bedrock().memoryStores().memories().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockMemoryService.list("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")

        page.response().validate()
    }

    @Test
    fun delete() {
        val bedrockMemoryService =
            client.beta().bedrock().memoryStores().memories().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsDeletedMemory =
            bedrockMemoryService.delete(
                BedrockMemoryDeleteParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryId("mem_011CZkZ9X2dpNyB6YbtxvB6e")
                    .expectedContentSha256("expected_content_sha256")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsDeletedMemory.validate()
    }
}
