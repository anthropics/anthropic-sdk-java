package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillDecisionDenyTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillDecisionDeny =
            BetaManagedAgentsMcpSkillDecisionDeny.of("message")

        assertThat(betaManagedAgentsMcpSkillDecisionDeny.message()).contains("message")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionDeny =
            BetaManagedAgentsMcpSkillDecisionDeny.of("message")

        val roundtrippedBetaManagedAgentsMcpSkillDecisionDeny =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionDeny),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionDeny>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionDeny)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionDeny)
    }
}
