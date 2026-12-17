package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsDefaultConfigTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsDefaultConfig =
            BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .build()

        assertThat(betaManagedAgentsMcpSkillsDefaultConfig.permissionPolicy())
            .isEqualTo(
                BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(
                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsDefaultConfig =
            BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMcpSkillsDefaultConfig =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsDefaultConfig),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsDefaultConfig>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsDefaultConfig)
            .isEqualTo(betaManagedAgentsMcpSkillsDefaultConfig)
    }
}
