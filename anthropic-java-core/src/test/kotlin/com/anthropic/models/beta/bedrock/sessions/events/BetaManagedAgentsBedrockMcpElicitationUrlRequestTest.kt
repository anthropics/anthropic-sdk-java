package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMcpElicitationUrlRequestTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMcpElicitationUrlRequest =
            BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                .message("message")
                .url("url")
                .build()

        assertThat(betaManagedAgentsBedrockMcpElicitationUrlRequest.message()).isEqualTo("message")
        assertThat(betaManagedAgentsBedrockMcpElicitationUrlRequest.url()).contains("url")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationUrlRequest =
            BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                .message("message")
                .url("url")
                .build()

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationUrlRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationUrlRequest),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationUrlRequest>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationUrlRequest)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationUrlRequest)
    }
}
