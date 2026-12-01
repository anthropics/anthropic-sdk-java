package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsRoleActorTest {

    @Test
    fun create() {
        val betaManagedAgentsRoleActor =
            BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()

        assertThat(betaManagedAgentsRoleActor.arn()).isEqualTo("arn")
        assertThat(betaManagedAgentsRoleActor.roleId()).isEqualTo("role_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsRoleActor =
            BetaManagedAgentsRoleActor.builder().arn("arn").roleId("role_id").build()

        val roundtrippedBetaManagedAgentsRoleActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsRoleActor),
                jacksonTypeRef<BetaManagedAgentsRoleActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsRoleActor).isEqualTo(betaManagedAgentsRoleActor)
    }
}
