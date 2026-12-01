package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsPersonActorTest {

    @Test
    fun create() {
        val betaManagedAgentsPersonActor =
            BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()

        assertThat(betaManagedAgentsPersonActor.issuer()).isEqualTo("issuer")
        assertThat(betaManagedAgentsPersonActor.subject()).isEqualTo("subject")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsPersonActor =
            BetaManagedAgentsPersonActor.builder().issuer("issuer").subject("subject").build()

        val roundtrippedBetaManagedAgentsPersonActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsPersonActor),
                jacksonTypeRef<BetaManagedAgentsPersonActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsPersonActor).isEqualTo(betaManagedAgentsPersonActor)
    }
}
