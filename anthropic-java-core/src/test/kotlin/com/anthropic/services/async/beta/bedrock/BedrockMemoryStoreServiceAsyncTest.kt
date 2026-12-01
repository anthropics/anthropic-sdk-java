package com.anthropic.services.async.beta.bedrock

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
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
internal class BedrockMemoryStoreServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStoreFuture =
            bedrockMemoryStoreServiceAsync.create(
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

        val betaManagedAgentsBedrockMemoryStore = betaManagedAgentsBedrockMemoryStoreFuture.get()
        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun retrieve() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStoreFuture =
            bedrockMemoryStoreServiceAsync.retrieve(
                BedrockMemoryStoreRetrieveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockMemoryStore = betaManagedAgentsBedrockMemoryStoreFuture.get()
        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun update() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStoreFuture =
            bedrockMemoryStoreServiceAsync.update(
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

        val betaManagedAgentsBedrockMemoryStore = betaManagedAgentsBedrockMemoryStoreFuture.get()
        betaManagedAgentsBedrockMemoryStore.validate()
    }

    @Test
    fun list() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture = bedrockMemoryStoreServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsDeletedMemoryStoreFuture =
            bedrockMemoryStoreServiceAsync.delete(
                BedrockMemoryStoreDeleteParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsDeletedMemoryStore = betaManagedAgentsDeletedMemoryStoreFuture.get()
        betaManagedAgentsDeletedMemoryStore.validate()
    }

    @Test
    fun archive() {
        val bedrockMemoryStoreServiceAsync =
            client.beta().bedrock().memoryStores().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryStoreFuture =
            bedrockMemoryStoreServiceAsync.archive(
                BedrockMemoryStoreArchiveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockMemoryStore = betaManagedAgentsBedrockMemoryStoreFuture.get()
        betaManagedAgentsBedrockMemoryStore.validate()
    }
}
