package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserMcpElicitationResponseEventParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserMcpElicitationResponseEventParams =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams.builder()
                .mcpElicitationId("sevt_")
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .build()

        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.mcpElicitationId())
            .isEqualTo("sevt_")
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEventParams.response())
            .isEqualTo(
                BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(
                    BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserMcpElicitationResponseEventParams =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams.builder()
                .mcpElicitationId("sevt_")
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserMcpElicitationResponseEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaManagedAgentsBedrockUserMcpElicitationResponseEventParams
                ),
                jacksonTypeRef<BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserMcpElicitationResponseEventParams)
            .isEqualTo(betaManagedAgentsBedrockUserMcpElicitationResponseEventParams)
    }
}
