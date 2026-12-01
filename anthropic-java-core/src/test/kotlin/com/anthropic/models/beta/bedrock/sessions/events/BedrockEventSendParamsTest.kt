package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.http.Headers
import com.anthropic.models.beta.AnthropicBeta
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockEventSendParamsTest {

    @Test
    fun create() {
        BedrockEventSendParams.builder()
            .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
            .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
            .addUserMessageEvent(
                listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
            )
            .build()
    }

    @Test
    fun pathParams() {
        val params =
            BedrockEventSendParams.builder()
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .addUserMessageEvent(
                    listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
                )
                .build()

        assertThat(params._pathParam(0)).isEqualTo("sesn_011CZkZAtmR3yMPDzynEDxu7")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun headers() {
        val params =
            BedrockEventSendParams.builder()
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addUserMessageEvent(
                    listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
                )
                .build()

        val headers = params._headers()

        assertThat(headers)
            .isEqualTo(
                Headers.builder()
                    .put(
                        "anthropic-beta",
                        listOf("computer-use-2024-10-22", "managed-agents-2026-04-01")
                            .joinToString(","),
                    )
                    .build()
            )
    }

    @Test
    fun headersWithoutOptionalFields() {
        val params =
            BedrockEventSendParams.builder()
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .addUserMessageEvent(
                    listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
                )
                .build()

        val headers = params._headers()

        assertThat(headers).isEqualTo(Headers.builder().build())
    }

    @Test
    fun body() {
        val params =
            BedrockEventSendParams.builder()
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                .addUserMessageEvent(
                    listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
                )
                .build()

        val body = params._body()

        assertThat(body.events())
            .containsExactly(
                BetaManagedAgentsBedrockEventParams.ofUserMessage(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .addTextContent("Summarize claim 2291.")
                        .build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            BedrockEventSendParams.builder()
                .sessionId("sesn_011CZkZAtmR3yMPDzynEDxu7")
                .addUserMessageEvent(
                    listOf(BetaManagedAgentsBedrockUserContentBlock.ofText("Summarize claim 2291."))
                )
                .build()

        val body = params._body()

        assertThat(body.events())
            .containsExactly(
                BetaManagedAgentsBedrockEventParams.ofUserMessage(
                    BetaManagedAgentsBedrockUserMessageEventParams.builder()
                        .addTextContent("Summarize claim 2291.")
                        .build()
                )
            )
    }
}
