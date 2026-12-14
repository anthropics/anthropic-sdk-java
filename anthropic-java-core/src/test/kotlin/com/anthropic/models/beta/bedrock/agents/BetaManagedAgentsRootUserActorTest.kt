package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsRootUserActorTest {

    @Test
    fun create() {
        val betaManagedAgentsRootUserActor = BetaManagedAgentsRootUserActor.of("arn")

        assertThat(betaManagedAgentsRootUserActor.arn()).isEqualTo("arn")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsRootUserActor = BetaManagedAgentsRootUserActor.of("arn")

        val roundtrippedBetaManagedAgentsRootUserActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsRootUserActor),
                jacksonTypeRef<BetaManagedAgentsRootUserActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsRootUserActor)
            .isEqualTo(betaManagedAgentsRootUserActor)
    }
}
