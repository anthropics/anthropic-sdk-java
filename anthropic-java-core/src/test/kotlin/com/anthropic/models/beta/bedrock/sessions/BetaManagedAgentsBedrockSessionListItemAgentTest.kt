package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionListItemAgentTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionListItemAgent =
            BetaManagedAgentsBedrockSessionListItemAgent.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .version(1)
                .build()

        assertThat(betaManagedAgentsBedrockSessionListItemAgent.id())
            .isEqualTo("agent_011CZkYpogX7uDKUyvBTophP")
        assertThat(betaManagedAgentsBedrockSessionListItemAgent.version()).isEqualTo(1)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionListItemAgent =
            BetaManagedAgentsBedrockSessionListItemAgent.builder()
                .id("agent_011CZkYpogX7uDKUyvBTophP")
                .version(1)
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionListItemAgent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionListItemAgent),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionListItemAgent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionListItemAgent)
            .isEqualTo(betaManagedAgentsBedrockSessionListItemAgent)
    }
}
