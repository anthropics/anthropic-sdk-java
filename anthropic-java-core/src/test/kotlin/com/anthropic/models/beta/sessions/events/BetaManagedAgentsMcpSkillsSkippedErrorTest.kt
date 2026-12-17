package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsSkippedErrorTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsSkippedError =
            BetaManagedAgentsMcpSkillsSkippedError.builder()
                .mcpServerName("mcp_server_name")
                .message("message")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        assertThat(betaManagedAgentsMcpSkillsSkippedError.mcpServerName())
            .isEqualTo("mcp_server_name")
        assertThat(betaManagedAgentsMcpSkillsSkippedError.message()).isEqualTo("message")
        assertThat(betaManagedAgentsMcpSkillsSkippedError.retryStatus())
            .isEqualTo(
                BetaManagedAgentsMcpSkillsSkippedError.RetryStatus.ofRetrying(
                    BetaManagedAgentsRetryStatusRetrying.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsSkippedError =
            BetaManagedAgentsMcpSkillsSkippedError.builder()
                .mcpServerName("mcp_server_name")
                .message("message")
                .retryStatus(BetaManagedAgentsRetryStatusRetrying.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMcpSkillsSkippedError =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsSkippedError),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsSkippedError>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsSkippedError)
            .isEqualTo(betaManagedAgentsMcpSkillsSkippedError)
    }
}
