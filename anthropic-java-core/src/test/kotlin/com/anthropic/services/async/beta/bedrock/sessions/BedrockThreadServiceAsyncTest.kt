package com.anthropic.services.async.beta.bedrock.sessions

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockThreadServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val bedrockThreadServiceAsync =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSessionThreadFuture =
            bedrockThreadServiceAsync.retrieve(
                BedrockThreadRetrieveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockSessionThread =
            betaManagedAgentsBedrockSessionThreadFuture.get()
        betaManagedAgentsBedrockSessionThread.validate()
    }

    @Test
    fun list() {
        val bedrockThreadServiceAsync =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture = bedrockThreadServiceAsync.list("sesn_011CZkZAtmR3yMPDzynEDxu7")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun archive() {
        val bedrockThreadServiceAsync =
            client.beta().bedrock().sessions().threads().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsBedrockSessionThreadFuture =
            bedrockThreadServiceAsync.archive(
                BedrockThreadArchiveParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaManagedAgentsBedrockSessionThread =
            betaManagedAgentsBedrockSessionThreadFuture.get()
        betaManagedAgentsBedrockSessionThread.validate()
    }
}
