package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsUserMcpSkillConfirmationEventParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsUserMcpSkillConfirmationEventParams =
            BetaManagedAgentsUserMcpSkillConfirmationEventParams.builder()
                .decision(BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build())
                .mcpSkillReadId("x")
                .build()

        assertThat(betaManagedAgentsUserMcpSkillConfirmationEventParams.decision())
            .isEqualTo(
                BetaManagedAgentsMcpSkillDecisionParams.ofAllow(
                    BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build()
                )
            )
        assertThat(betaManagedAgentsUserMcpSkillConfirmationEventParams.mcpSkillReadId())
            .isEqualTo("x")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsUserMcpSkillConfirmationEventParams =
            BetaManagedAgentsUserMcpSkillConfirmationEventParams.builder()
                .decision(BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build())
                .mcpSkillReadId("x")
                .build()

        val roundtrippedBetaManagedAgentsUserMcpSkillConfirmationEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsUserMcpSkillConfirmationEventParams),
                jacksonTypeRef<BetaManagedAgentsUserMcpSkillConfirmationEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsUserMcpSkillConfirmationEventParams)
            .isEqualTo(betaManagedAgentsUserMcpSkillConfirmationEventParams)
    }
}
