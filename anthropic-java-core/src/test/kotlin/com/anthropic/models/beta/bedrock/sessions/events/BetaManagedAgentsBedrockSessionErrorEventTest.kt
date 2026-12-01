package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsRetryStatusExhausted
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsToolUseLimitReachedError
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionErrorEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionErrorEvent =
            BetaManagedAgentsBedrockSessionErrorEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .error(
                    BetaManagedAgentsToolUseLimitReachedError.builder()
                        .message(
                            "This turn stopped because the agent loop reached its limit of 500 tool-use rounds since the turn started or last resumed. A round is one model response that calls tools, plus running those tools. Nothing failed. Send the session a new message to continue; nothing from the stopped turn is discarded."
                        )
                        .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(betaManagedAgentsBedrockSessionErrorEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockSessionErrorEvent.error())
            .isEqualTo(
                BetaManagedAgentsBedrockSessionErrorEvent.Error.ofToolUseLimitReached(
                    BetaManagedAgentsToolUseLimitReachedError.builder()
                        .message(
                            "This turn stopped because the agent loop reached its limit of 500 tool-use rounds since the turn started or last resumed. A round is one model response that calls tools, plus running those tools. Nothing failed. Send the session a new message to continue; nothing from the stopped turn is discarded."
                        )
                        .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSessionErrorEvent.processedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionErrorEvent =
            BetaManagedAgentsBedrockSessionErrorEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .error(
                    BetaManagedAgentsToolUseLimitReachedError.builder()
                        .message(
                            "This turn stopped because the agent loop reached its limit of 500 tool-use rounds since the turn started or last resumed. A round is one model response that calls tools, plus running those tools. Nothing failed. Send the session a new message to continue; nothing from the stopped turn is discarded."
                        )
                        .retryStatus(BetaManagedAgentsRetryStatusExhausted.builder().build())
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionErrorEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionErrorEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionErrorEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionErrorEvent)
            .isEqualTo(betaManagedAgentsBedrockSessionErrorEvent)
    }
}
