package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentMcpElicitationEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentMcpElicitationEvent =
            BetaManagedAgentsBedrockAgentMcpElicitationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpServerName("mcp_server_name")
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .request(
                    BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                        .message("message")
                        .url("url")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.mcpServerName())
            .isEqualTo("mcp_server_name")
        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.mcpToolUseId())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.processedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.request())
            .isEqualTo(
                BetaManagedAgentsBedrockMcpElicitationRequest.ofUrl(
                    BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                        .message("message")
                        .url("url")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockAgentMcpElicitationEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentMcpElicitationEvent =
            BetaManagedAgentsBedrockAgentMcpElicitationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpServerName("mcp_server_name")
                .mcpToolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .request(
                    BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                        .message("message")
                        .url("url")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockAgentMcpElicitationEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentMcpElicitationEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentMcpElicitationEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentMcpElicitationEvent)
            .isEqualTo(betaManagedAgentsBedrockAgentMcpElicitationEvent)
    }
}
