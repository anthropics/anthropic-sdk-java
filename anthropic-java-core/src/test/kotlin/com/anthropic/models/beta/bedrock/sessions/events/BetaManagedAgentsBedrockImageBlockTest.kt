package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockImageBlockTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockImageBlock =
            BetaManagedAgentsBedrockImageBlock.builder()
                .source(
                    BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()
                )
                .build()

        assertThat(betaManagedAgentsBedrockImageBlock.source())
            .isEqualTo(
                BetaManagedAgentsBedrockImageSource.ofBase64(
                    BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockImageBlock =
            BetaManagedAgentsBedrockImageBlock.builder()
                .source(
                    BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()
                )
                .build()

        val roundtrippedBetaManagedAgentsBedrockImageBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockImageBlock),
                jacksonTypeRef<BetaManagedAgentsBedrockImageBlock>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockImageBlock)
            .isEqualTo(betaManagedAgentsBedrockImageBlock)
    }
}
