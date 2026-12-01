package com.anthropic.services.async.beta.bedrock.memorystores

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRedactParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRetrieveParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockMemoryVersionServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val bedrockMemoryVersionServiceAsync =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryVersionFuture =
            bedrockMemoryVersionServiceAsync.retrieve(
                BedrockMemoryVersionRetrieveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                    .view(BetaManagedAgentsMemoryView.BASIC)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockMemoryVersion =
            betaManagedAgentsBedrockMemoryVersionFuture.get()
        betaManagedAgentsBedrockMemoryVersion.validate()
    }

    @Test
    fun list() {
        val bedrockMemoryVersionServiceAsync =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture = bedrockMemoryVersionServiceAsync.list("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun redact() {
        val bedrockMemoryVersionServiceAsync =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryVersionFuture =
            bedrockMemoryVersionServiceAsync.redact(
                BedrockMemoryVersionRedactParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockMemoryVersion =
            betaManagedAgentsBedrockMemoryVersionFuture.get()
        betaManagedAgentsBedrockMemoryVersion.validate()
    }
}
