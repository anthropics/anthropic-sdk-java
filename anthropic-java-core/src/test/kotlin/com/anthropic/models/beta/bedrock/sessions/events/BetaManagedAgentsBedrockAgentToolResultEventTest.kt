package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentToolResultEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentToolResultEvent =
            BetaManagedAgentsBedrockAgentToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockAgentToolResultEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockAgentToolResultEvent.content())
            .containsExactly(
                BetaManagedAgentsBedrockAgentToolResultEvent.Content.ofText(
                    "Where is my order #1234?"
                )
            )
        assertThat(betaManagedAgentsBedrockAgentToolResultEvent.isError()).isEqualTo(true)
        assertThat(betaManagedAgentsBedrockAgentToolResultEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsBedrockAgentToolResultEvent.toolUseId())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentToolResultEvent =
            BetaManagedAgentsBedrockAgentToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockAgentToolResultEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentToolResultEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentToolResultEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentToolResultEvent)
            .isEqualTo(betaManagedAgentsBedrockAgentToolResultEvent)
    }
}
