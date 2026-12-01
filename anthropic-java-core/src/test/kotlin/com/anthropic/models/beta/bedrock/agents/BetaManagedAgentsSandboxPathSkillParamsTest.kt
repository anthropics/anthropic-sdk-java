package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSandboxPathSkillParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsSandboxPathSkillParams =
            BetaManagedAgentsSandboxPathSkillParams.of("/workspace/skills")

        assertThat(betaManagedAgentsSandboxPathSkillParams.path()).isEqualTo("/workspace/skills")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxPathSkillParams =
            BetaManagedAgentsSandboxPathSkillParams.of("/workspace/skills")

        val roundtrippedBetaManagedAgentsSandboxPathSkillParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxPathSkillParams),
                jacksonTypeRef<BetaManagedAgentsSandboxPathSkillParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxPathSkillParams)
            .isEqualTo(betaManagedAgentsSandboxPathSkillParams)
    }
}
