package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreArchiveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreCreateParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreUpdateParams
import com.anthropic.models.beta.bedrock.memorystores.BetaManagedAgentsManagedMemoryStoreBackend
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockMemoryStoreServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStore =
            bedrockMemoryStoreService.create(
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
            )

        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun retrieve() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStore =
            bedrockMemoryStoreService.retrieve(
                BedrockMemoryStoreRetrieveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun update() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStore =
            bedrockMemoryStoreService.update(
                BedrockMemoryStoreUpdateParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .description("description")
                    .metadata(
                        BedrockMemoryStoreUpdateParams.Metadata.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .name("x")
                    .build()
            )

        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun list() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockMemoryStoreService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsDeletedMemoryStore =
            bedrockMemoryStoreService.delete(
                BedrockMemoryStoreDeleteParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsDeletedMemoryStore.validate()
    }

    @Test
    fun archive() {
        val bedrockMemoryStoreService =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStore =
            bedrockMemoryStoreService.archive(
                BedrockMemoryStoreArchiveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockMemoryStore.validate()
    }
}
