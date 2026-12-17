package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillDecisionAllowTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillDecisionAllow =
            BetaManagedAgentsMcpSkillDecisionAllow.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionAllow =
            BetaManagedAgentsMcpSkillDecisionAllow.builder().build()

        val roundtrippedBetaManagedAgentsMcpSkillDecisionAllow =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionAllow),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionAllow>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionAllow)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionAllow)
    }
}
