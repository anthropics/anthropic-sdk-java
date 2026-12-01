package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3MountSkillParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsS3MountSkillParams =
            BetaManagedAgentsS3MountSkillParams.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        assertThat(betaManagedAgentsS3MountSkillParams.mountPath()).isEqualTo("/mnt/team-skills")
        assertThat(betaManagedAgentsS3MountSkillParams.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3MountSkillParams.s3Uri())
            .isEqualTo("s3://acme-agents/skills/claims/")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3MountSkillParams =
            BetaManagedAgentsS3MountSkillParams.builder()
                .mountPath("/mnt/team-skills")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/skills/claims/")
                .build()

        val roundtrippedBetaManagedAgentsS3MountSkillParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3MountSkillParams),
                jacksonTypeRef<BetaManagedAgentsS3MountSkillParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3MountSkillParams)
            .isEqualTo(betaManagedAgentsS3MountSkillParams)
    }
}
