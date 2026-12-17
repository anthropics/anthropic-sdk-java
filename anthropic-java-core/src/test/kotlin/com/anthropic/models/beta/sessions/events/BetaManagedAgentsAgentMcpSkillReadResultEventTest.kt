package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAgentMcpSkillReadResultEventTest {

    @Test
    fun create() {
        val betaManagedAgentsAgentMcpSkillReadResultEvent =
            BetaManagedAgentsAgentMcpSkillReadResultEvent.builder()
                .id("id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(betaManagedAgentsAgentMcpSkillReadResultEvent.id()).isEqualTo("id")
        assertThat(betaManagedAgentsAgentMcpSkillReadResultEvent.content())
            .containsExactly(
                BetaManagedAgentsAgentMcpSkillReadResultEvent.Content.ofText(
                    "Where is my order #1234?"
                )
            )
        assertThat(betaManagedAgentsAgentMcpSkillReadResultEvent.isError()).isEqualTo(true)
        assertThat(betaManagedAgentsAgentMcpSkillReadResultEvent.mcpSkillReadId())
            .isEqualTo("mcp_skill_read_id")
        assertThat(betaManagedAgentsAgentMcpSkillReadResultEvent.processedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAgentMcpSkillReadResultEvent =
            BetaManagedAgentsAgentMcpSkillReadResultEvent.builder()
                .id("id")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBetaManagedAgentsAgentMcpSkillReadResultEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAgentMcpSkillReadResultEvent),
                jacksonTypeRef<BetaManagedAgentsAgentMcpSkillReadResultEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAgentMcpSkillReadResultEvent)
            .isEqualTo(betaManagedAgentsAgentMcpSkillReadResultEvent)
    }
}
