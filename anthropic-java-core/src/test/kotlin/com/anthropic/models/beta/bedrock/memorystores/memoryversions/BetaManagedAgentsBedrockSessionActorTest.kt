package com.anthropic.models.beta.bedrock.memorystores.memoryversions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionActorTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionActor =
            BetaManagedAgentsBedrockSessionActor.builder()
                .sessionId("session_id")
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockSessionActor.sessionId()).isEqualTo("session_id")
        assertThat(betaManagedAgentsBedrockSessionActor.sessionThreadId())
            .isEqualTo("sthr_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockSessionActor.toolUseId())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionActor =
            BetaManagedAgentsBedrockSessionActor.builder()
                .sessionId("session_id")
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .toolUseId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionActor =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionActor),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionActor>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionActor)
            .isEqualTo(betaManagedAgentsBedrockSessionActor)
    }
}
