package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMcpElicitationAcceptTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMcpElicitationAccept =
            BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationAccept =
            BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationAccept =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationAccept),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationAccept>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationAccept)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationAccept)
    }
}
