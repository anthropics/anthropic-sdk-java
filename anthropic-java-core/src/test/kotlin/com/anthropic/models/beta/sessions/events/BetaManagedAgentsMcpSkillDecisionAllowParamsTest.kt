package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillDecisionAllowParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillDecisionAllowParams =
            BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionAllowParams =
            BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build()

        val roundtrippedBetaManagedAgentsMcpSkillDecisionAllowParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionAllowParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionAllowParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionAllowParams)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionAllowParams)
    }
}
