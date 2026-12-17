package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsDefaultConfigParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsDefaultConfigParams =
            BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .build()

        assertThat(betaManagedAgentsMcpSkillsDefaultConfigParams.permissionPolicy())
            .contains(
                BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(
                    BetaManagedAgentsAlwaysAllowPolicy.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsDefaultConfigParams =
            BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsMcpSkillsDefaultConfigParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsDefaultConfigParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsDefaultConfigParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsDefaultConfigParams)
            .isEqualTo(betaManagedAgentsMcpSkillsDefaultConfigParams)
    }
}
