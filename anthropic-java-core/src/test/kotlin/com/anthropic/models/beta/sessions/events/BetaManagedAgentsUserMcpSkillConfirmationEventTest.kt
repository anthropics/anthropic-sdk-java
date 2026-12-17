package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsUserMcpSkillConfirmationEventTest {

    @Test
    fun create() {
        val betaManagedAgentsUserMcpSkillConfirmationEvent =
            BetaManagedAgentsUserMcpSkillConfirmationEvent.builder()
                .id("id")
                .decision(BetaManagedAgentsMcpSkillDecisionAllow.builder().build())
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        assertThat(betaManagedAgentsUserMcpSkillConfirmationEvent.id()).isEqualTo("id")
        assertThat(betaManagedAgentsUserMcpSkillConfirmationEvent.decision())
            .isEqualTo(
                BetaManagedAgentsMcpSkillDecision.ofAllow(
                    BetaManagedAgentsMcpSkillDecisionAllow.builder().build()
                )
            )
        assertThat(betaManagedAgentsUserMcpSkillConfirmationEvent.mcpSkillReadId())
            .isEqualTo("mcp_skill_read_id")
        assertThat(betaManagedAgentsUserMcpSkillConfirmationEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsUserMcpSkillConfirmationEvent.sessionThreadId())
            .contains("session_thread_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsUserMcpSkillConfirmationEvent =
            BetaManagedAgentsUserMcpSkillConfirmationEvent.builder()
                .id("id")
                .decision(BetaManagedAgentsMcpSkillDecisionAllow.builder().build())
                .mcpSkillReadId("mcp_skill_read_id")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .build()

        val roundtrippedBetaManagedAgentsUserMcpSkillConfirmationEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsUserMcpSkillConfirmationEvent),
                jacksonTypeRef<BetaManagedAgentsUserMcpSkillConfirmationEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsUserMcpSkillConfirmationEvent)
            .isEqualTo(betaManagedAgentsUserMcpSkillConfirmationEvent)
    }
}
