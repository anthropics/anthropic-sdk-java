package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserMessageEventParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserMessageEventParams =
            BetaManagedAgentsBedrockUserMessageEventParams.builder()
                .addTextContent("Where is my order #1234?")
                .build()

        assertThat(betaManagedAgentsBedrockUserMessageEventParams.content())
            .containsExactly(
                BetaManagedAgentsBedrockUserContentBlock.ofText("Where is my order #1234?")
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserMessageEventParams =
            BetaManagedAgentsBedrockUserMessageEventParams.builder()
                .addTextContent("Where is my order #1234?")
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserMessageEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserMessageEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockUserMessageEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserMessageEventParams)
            .isEqualTo(betaManagedAgentsBedrockUserMessageEventParams)
    }
}
