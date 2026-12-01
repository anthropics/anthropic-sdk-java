package com.anthropic.services.async.beta.bedrock.sessions.threads

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockDeltaType
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventStreamParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockEventServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val bedrockEventServiceAsync =
            client.beta().bedrock().sessions().threads().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture =
            bedrockEventServiceAsync.list(
                BedrockEventListParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .build()
            )

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun streamStreaming() {
        val bedrockEventServiceAsync =
            client.beta().bedrock().sessions().threads().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsStreamBedrockSessionThreadEventsStreamResponse =
            bedrockEventServiceAsync.streamStreaming(
                BedrockEventStreamParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addEventDelta(BetaManagedAgentsBedrockDeltaType.AGENT_MESSAGE)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val onCompleteFuture =
            betaManagedAgentsStreamBedrockSessionThreadEventsStreamResponse
                .subscribe { betaManagedAgentsStreamBedrockSessionThreadEvents ->
                    betaManagedAgentsStreamBedrockSessionThreadEvents.validate()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
    }
}
