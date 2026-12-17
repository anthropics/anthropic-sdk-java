package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAgentMcpSkillReadEventTest {

    @Test
    fun create() {
        val betaManagedAgentsAgentMcpSkillReadEvent =
            BetaManagedAgentsAgentMcpSkillReadEvent.builder()
                .id("id")
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .mcpServerName("mcp_server_name")
                .path("path")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .skillDescription("skill_description")
                .skillName("skill_name")
                .skillUri("skill_uri")
                .skillVersion("skill_version")
                .build()

        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.id()).isEqualTo("id")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.evaluatedPermission())
            .isEqualTo(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.evaluation())
            .contains(
                BetaManagedAgentsAgentToolEvaluation.ofAlwaysAllow(
                    BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build()
                )
            )
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.mcpServerName())
            .isEqualTo("mcp_server_name")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.path()).isEqualTo("path")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.processedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.sessionThreadId())
            .contains("session_thread_id")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.skillDescription())
            .contains("skill_description")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.skillName()).contains("skill_name")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.skillUri()).isEqualTo("skill_uri")
        assertThat(betaManagedAgentsAgentMcpSkillReadEvent.skillVersion()).contains("skill_version")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAgentMcpSkillReadEvent =
            BetaManagedAgentsAgentMcpSkillReadEvent.builder()
                .id("id")
                .evaluatedPermission(BetaManagedAgentsAgentEvaluatedPermission.ALLOW)
                .evaluation(BetaManagedAgentsAgentToolEvaluationAlwaysAllow.builder().build())
                .mcpServerName("mcp_server_name")
                .path("path")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("session_thread_id")
                .skillDescription("skill_description")
                .skillName("skill_name")
                .skillUri("skill_uri")
                .skillVersion("skill_version")
                .build()

        val roundtrippedBetaManagedAgentsAgentMcpSkillReadEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAgentMcpSkillReadEvent),
                jacksonTypeRef<BetaManagedAgentsAgentMcpSkillReadEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAgentMcpSkillReadEvent)
            .isEqualTo(betaManagedAgentsAgentMcpSkillReadEvent)
    }
}
