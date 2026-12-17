package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsEnabledParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsEnabledParams =
            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                .defaultConfig(
                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsMcpSkillsEnabledParams.defaultConfig())
            .contains(
                BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsEnabledParams =
            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                .defaultConfig(
                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsMcpSkillsEnabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsEnabledParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsEnabledParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsEnabledParams)
            .isEqualTo(betaManagedAgentsMcpSkillsEnabledParams)
    }
}
