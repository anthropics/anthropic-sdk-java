package com.anthropic.services.blocking.beta.bedrock.sessions

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockThreadServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val bedrockThreadService =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSessionThread =
            bedrockThreadService.retrieve(
                BedrockThreadRetrieveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockSessionThread.validate()
    }

    @Test
    fun list() {
        val bedrockThreadService =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockThreadService.list("sesn_011CZkZAtmR3yMPDzynEDxu7")

        page.response().validate()
    }

    @Test
    fun archive() {
        val bedrockThreadService =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSessionThread =
            bedrockThreadService.archive(
                BedrockThreadArchiveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsBedrockSessionThread.validate()
    }
}
