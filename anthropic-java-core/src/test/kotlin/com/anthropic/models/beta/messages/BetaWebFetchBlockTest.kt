package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebFetchBlockTest {

    @Test
    fun create() {
        val betaWebFetchBlock =
            BetaWebFetchBlock.builder()
                .content(
                    BetaDocumentBlock.builder()
                        .citations(BetaCitationConfig.of(true))
                        .textSource(
                            "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                        )
                        .title("Claude Shannon - Wikipedia")
                        .build()
                )
                .retrievedAt("2025-08-25T10:30:00Z")
                .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                .build()

        assertThat(betaWebFetchBlock.content())
            .isEqualTo(
                BetaDocumentBlock.builder()
                    .citations(BetaCitationConfig.of(true))
                    .textSource(
                        "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                    )
                    .title("Claude Shannon - Wikipedia")
                    .build()
            )
        assertThat(betaWebFetchBlock.retrievedAt()).contains("2025-08-25T10:30:00Z")
        assertThat(betaWebFetchBlock.url())
            .isEqualTo("https://en.wikipedia.org/wiki/Claude_Shannon")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWebFetchBlock =
            BetaWebFetchBlock.builder()
                .content(
                    BetaDocumentBlock.builder()
                        .citations(BetaCitationConfig.of(true))
                        .textSource(
                            "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                        )
                        .title("Claude Shannon - Wikipedia")
                        .build()
                )
                .retrievedAt("2025-08-25T10:30:00Z")
                .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                .build()

        val roundtrippedBetaWebFetchBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebFetchBlock),
                jacksonTypeRef<BetaWebFetchBlock>(),
            )

        assertThat(roundtrippedBetaWebFetchBlock).isEqualTo(betaWebFetchBlock)
    }
}
