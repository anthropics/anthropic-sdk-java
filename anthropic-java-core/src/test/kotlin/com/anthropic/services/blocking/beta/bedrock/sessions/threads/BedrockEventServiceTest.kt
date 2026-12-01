package com.anthropic.services.blocking.beta.bedrock.sessions.threads

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockDeltaType
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventStreamParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class BedrockEventServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val bedrockEventService =
            client.beta().bedrock().sessions().threads().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page =
            bedrockEventService.list(
                BedrockEventListParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .build()
            )

        page.response().validate()
    }

    @Test
    fun streamStreaming() {
        val bedrockEventService =
            client.beta().bedrock().sessions().threads().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsStreamBedrockSessionThreadEventsStreamResponse =
            bedrockEventService.streamStreaming(
                BedrockEventStreamParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .threadId("sthr_011CZkZVWa6oJjw1rgXZpnBt")
                    .addEventDelta(BetaManagedAgentsBedrockDeltaType.AGENT_MESSAGE)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsStreamBedrockSessionThreadEventsStreamResponse.use {
            betaManagedAgentsStreamBedrockSessionThreadEventsStreamResponse.stream().forEach {
                betaManagedAgentsStreamBedrockSessionThreadEvents ->
                betaManagedAgentsStreamBedrockSessionThreadEvents.validate()
            }
        }
    }
}
