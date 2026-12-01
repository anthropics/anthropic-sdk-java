package com.anthropic.services.async.beta.bedrock.sessions

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockDeltaType
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventSendParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventStreamParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserContentBlock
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
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val pageFuture = bedrockEventServiceAsync.list("sesn_011CZkZAtmR3yMPDzynEDxu7")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun send() {
        val bedrockEventServiceAsync =
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsSendBedrockSessionEventsFuture =
            bedrockEventServiceAsync.send(
                BedrockEventSendParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .addUserMessageEvent(
                        listOf(
                            BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291.")
                        )
                    )
                    .build()
            )

        val betaManagedAgentsSendBedrockSessionEvents =
            betaManagedAgentsSendBedrockSessionEventsFuture.get()
        betaManagedAgentsSendBedrockSessionEvents.validate()
    }

    @Test
    fun streamStreaming() {
        val bedrockEventServiceAsync =
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsStreamBedrockSessionEventsStreamResponse =
            bedrockEventServiceAsync.streamStreaming(
                BedrockEventStreamParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addEventDelta(BetaManagedAgentsBedrockDeltaType.AGENT_MESSAGE)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val onCompleteFuture =
            betaManagedAgentsStreamBedrockSessionEventsStreamResponse
                .subscribe { betaManagedAgentsStreamBedrockSessionEvents ->
                    betaManagedAgentsStreamBedrockSessionEvents.validate()
                }
                .onCompleteFuture()
        onCompleteFuture.get()
    }
}
