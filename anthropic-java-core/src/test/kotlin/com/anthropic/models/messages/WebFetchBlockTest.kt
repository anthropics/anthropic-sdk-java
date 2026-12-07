package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebFetchBlockTest {

    @Test
    fun create() {
        val webFetchBlock =
            WebFetchBlock.builder()
                .content(
                    DocumentBlock.builder()
                        .citations(CitationsConfig.of(true))
                        .textSource(
                            "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                        )
                        .title("Claude Shannon - Wikipedia")
                        .build()
                )
                .retrievedAt("2025-08-25T10:30:00Z")
                .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                .build()

        assertThat(webFetchBlock.content())
            .isEqualTo(
                DocumentBlock.builder()
                    .citations(CitationsConfig.of(true))
                    .textSource(
                        "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                    )
                    .title("Claude Shannon - Wikipedia")
                    .build()
            )
        assertThat(webFetchBlock.retrievedAt()).contains("2025-08-25T10:30:00Z")
        assertThat(webFetchBlock.url()).isEqualTo("https://en.wikipedia.org/wiki/Claude_Shannon")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webFetchBlock =
            WebFetchBlock.builder()
                .content(
                    DocumentBlock.builder()
                        .citations(CitationsConfig.of(true))
                        .textSource(
                            "Claude Shannon was an American mathematician, electrical engineer, and cryptographer known as the father of information theory."
                        )
                        .title("Claude Shannon - Wikipedia")
                        .build()
                )
                .retrievedAt("2025-08-25T10:30:00Z")
                .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                .build()

        val roundtrippedWebFetchBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webFetchBlock),
                jacksonTypeRef<WebFetchBlock>(),
            )

        assertThat(roundtrippedWebFetchBlock).isEqualTo(webFetchBlock)
    }
}
