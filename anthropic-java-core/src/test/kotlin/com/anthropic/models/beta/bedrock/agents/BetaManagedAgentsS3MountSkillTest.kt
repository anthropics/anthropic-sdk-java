package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3MountSkillTest {

    @Test
    fun create() {
        val betaManagedAgentsS3MountSkill =
            BetaManagedAgentsS3MountSkill.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        assertThat(betaManagedAgentsS3MountSkill.mountPath()).isEqualTo("/mnt/team-skills")
        assertThat(betaManagedAgentsS3MountSkill.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3MountSkill.s3Uri())
            .isEqualTo("s3://acme-agents/skills/claims/")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3MountSkill =
            BetaManagedAgentsS3MountSkill.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        val roundtrippedBetaManagedAgentsS3MountSkill =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3MountSkill),
                jacksonTypeRef<BetaManagedAgentsS3MountSkill>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3MountSkill)
            .isEqualTo(betaManagedAgentsS3MountSkill)
    }
}
