package com.anthropic.services.blocking.beta.bedrock.sessions

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockDeltaType
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventSendParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventStreamParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserContentBlock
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
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val page = bedrockEventService.list("sesn_011CZkZAtmR3yMPDzynEDxu7")

        page.response().validate()
    }

    @Test
    fun send() {
        val bedrockEventService =
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsSendBedrockSessionEvents =
            bedrockEventService.send(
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

        betaManagedAgentsSendBedrockSessionEvents.validate()
    }

    @Test
    fun streamStreaming() {
        val bedrockEventService =
            client.beta().bedrock().sessions().events().withOptions {
                it.putQueryParam("beta", "true").putQueryParam("bedrock", "true")
            }

        val betaManagedAgentsStreamBedrockSessionEventsStreamResponse =
            bedrockEventService.streamStreaming(
                BedrockEventStreamParams.builder()
                    .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                    .addEventDelta(BetaManagedAgentsBedrockDeltaType.AGENT_MESSAGE)
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaManagedAgentsStreamBedrockSessionEventsStreamResponse.use {
            betaManagedAgentsStreamBedrockSessionEventsStreamResponse.stream().forEach {
                betaManagedAgentsStreamBedrockSessionEvents ->
                betaManagedAgentsStreamBedrockSessionEvents.validate()
            }
        }
    }
}
