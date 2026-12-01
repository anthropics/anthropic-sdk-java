package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMcpElicitationCancelTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMcpElicitationCancel =
            BetaManagedAgentsBedrockMcpElicitationCancel.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationCancel =
            BetaManagedAgentsBedrockMcpElicitationCancel.builder().build()

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationCancel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationCancel),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationCancel>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationCancel)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationCancel)
    }
}
