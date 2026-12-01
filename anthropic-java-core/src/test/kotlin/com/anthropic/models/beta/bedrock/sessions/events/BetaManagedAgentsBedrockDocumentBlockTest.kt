package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockDocumentBlockTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockDocumentBlock =
            BetaManagedAgentsBedrockDocumentBlock.builder()
                .source(
                    BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()
                )
                .context("context")
                .title("title")
                .build()

        assertThat(betaManagedAgentsBedrockDocumentBlock.source())
            .isEqualTo(
                BetaManagedAgentsBedrockDocumentSource.ofBase64(
                    BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()
                )
            )
        assertThat(betaManagedAgentsBedrockDocumentBlock.context()).contains("context")
        assertThat(betaManagedAgentsBedrockDocumentBlock.title()).contains("title")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockDocumentBlock =
            BetaManagedAgentsBedrockDocumentBlock.builder()
                .source(
                    BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()
                )
                .context("context")
                .title("title")
                .build()

        val roundtrippedBetaManagedAgentsBedrockDocumentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockDocumentBlock),
                jacksonTypeRef<BetaManagedAgentsBedrockDocumentBlock>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockDocumentBlock)
            .isEqualTo(betaManagedAgentsBedrockDocumentBlock)
    }
}
