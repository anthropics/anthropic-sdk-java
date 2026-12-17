package com.anthropic.models.beta.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsMcpSkillsDisabledParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsMcpSkillsDisabledParams =
            BetaManagedAgentsMcpSkillsDisabledParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsDisabledParams =
            BetaManagedAgentsMcpSkillsDisabledParams.builder().build()

        val roundtrippedBetaManagedAgentsMcpSkillsDisabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsDisabledParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsDisabledParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsDisabledParams)
            .isEqualTo(betaManagedAgentsMcpSkillsDisabledParams)
    }
}
