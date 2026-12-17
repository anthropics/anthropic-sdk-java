package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsDisabledTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsDisabled =
            BetaManagedAgentsMcpSkillsDisabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsDisabled =
            BetaManagedAgentsMcpSkillsDisabled.builder().build()

        val roundtrippedBetaManagedAgentsMcpSkillsDisabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsDisabled),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsDisabled>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsDisabled)
            .isEqualTo(betaManagedAgentsMcpSkillsDisabled)
    }
}
