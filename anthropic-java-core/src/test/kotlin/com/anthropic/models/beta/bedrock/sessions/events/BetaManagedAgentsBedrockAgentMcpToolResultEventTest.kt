package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentMcpToolResultEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentMcpToolResultEvent =
            BetaManagedAgentsBedrockAgentMcpToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(betaManagedAgentsBedrockAgentMcpToolResultEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockAgentMcpToolResultEvent.content())
            .containsExactly(
                BetaManagedAgentsBedrockAgentMcpToolResultEvent.Content.ofText(
                    "Where is my order #1234?"
                )
            )
        assertThat(betaManagedAgentsBedrockAgentMcpToolResultEvent.isError()).isEqualTo(true)
        assertThat(betaManagedAgentsBedrockAgentMcpToolResultEvent.mcpToolUseId())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockAgentMcpToolResultEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentMcpToolResultEvent =
            BetaManagedAgentsBedrockAgentMcpToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockAgentMcpToolResultEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentMcpToolResultEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentMcpToolResultEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentMcpToolResultEvent)
            .isEqualTo(betaManagedAgentsBedrockAgentMcpToolResultEvent)
    }
}
