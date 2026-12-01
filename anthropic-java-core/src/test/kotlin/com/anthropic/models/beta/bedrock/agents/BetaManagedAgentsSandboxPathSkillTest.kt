package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSandboxPathSkillTest {

    @Test
    fun create() {
        val betaManagedAgentsSandboxPathSkill =
            BetaManagedAgentsSandboxPathSkill.of("/workspace/skills")

        assertThat(betaManagedAgentsSandboxPathSkill.path()).isEqualTo("/workspace/skills")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxPathSkill =
            BetaManagedAgentsSandboxPathSkill.of("/workspace/skills")

        val roundtrippedBetaManagedAgentsSandboxPathSkill =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxPathSkill),
                jacksonTypeRef<BetaManagedAgentsSandboxPathSkill>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxPathSkill)
            .isEqualTo(betaManagedAgentsSandboxPathSkill)
    }
}
