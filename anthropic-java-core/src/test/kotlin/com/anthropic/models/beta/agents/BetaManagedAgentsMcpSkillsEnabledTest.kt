package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsEnabledTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsEnabled =
            BetaManagedAgentsMcpSkillsEnabled.of(
                BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )

        assertThat(betaManagedAgentsMcpSkillsEnabled.defaultConfig())
            .isEqualTo(
                BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsEnabled =
            BetaManagedAgentsMcpSkillsEnabled.of(
                BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillsEnabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsEnabled),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsEnabled>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsEnabled)
            .isEqualTo(betaManagedAgentsMcpSkillsEnabled)
    }
}
