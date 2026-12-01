package com.anthropic.services.blocking.beta.bedrock.memorystores

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRedactParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRetrieveParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemoryView
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockMemoryVersionServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val bedrockMemoryVersionService =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryVersion =
            bedrockMemoryVersionService.retrieve(
                BedrockMemoryVersionRetrieveParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                    .view(BetaManagedAgentsMemoryView.BASIC)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockMemoryVersion.validate()
    }

    @Test
    fun list() {
        val bedrockMemoryVersionService =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockMemoryVersionService.list("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")

        page.response().validate()
    }

    @Test
    fun redact() {
        val bedrockMemoryVersionService =
            client.beta().bedrock().memoryStores().memoryVersions().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockMemoryVersion =
            bedrockMemoryVersionService.redact(
                BedrockMemoryVersionRedactParams.builder()
                    .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                    .memoryVersionId("memver_011CZkZBJq5dWxk9fVLNcPht")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockMemoryVersion.validate()
    }
}
