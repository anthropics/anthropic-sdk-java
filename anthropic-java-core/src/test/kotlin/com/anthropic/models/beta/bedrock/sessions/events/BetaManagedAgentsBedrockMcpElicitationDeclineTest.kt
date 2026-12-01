package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMcpElicitationDeclineTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMcpElicitationDecline =
            BetaManagedAgentsBedrockMcpElicitationDecline.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationDecline =
            BetaManagedAgentsBedrockMcpElicitationDecline.builder().build()

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationDecline =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationDecline),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationDecline>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationDecline)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationDecline)
    }
}
