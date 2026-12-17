package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillDecisionDenyParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillDecisionDenyParams =
            BetaManagedAgentsMcpSkillDecisionDenyParams.builder().message("message").build()

        assertThat(betaManagedAgentsMcpSkillDecisionDenyParams.message()).contains("message")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionDenyParams =
            BetaManagedAgentsMcpSkillDecisionDenyParams.builder().message("message").build()

        val roundtrippedBetaManagedAgentsMcpSkillDecisionDenyParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionDenyParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionDenyParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionDenyParams)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionDenyParams)
    }
}
