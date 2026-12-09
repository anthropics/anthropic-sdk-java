package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebFetchToolResultBlockTest {

    @Test
    fun create() {
        val webFetchToolResultBlock =
            WebFetchToolResultBlock.builder()
                .caller(DirectCaller.builder().build())
                .content(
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
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(webFetchToolResultBlock.caller())
            .isEqualTo(WebFetchToolResultBlock.Caller.ofDirect(DirectCaller.builder().build()))
        assertThat(webFetchToolResultBlock.content())
            .isEqualTo(
                WebFetchToolResultBlock.Content.ofWebFetchBlock(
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
                )
            )
        assertThat(webFetchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webFetchToolResultBlock =
            WebFetchToolResultBlock.builder()
                .caller(DirectCaller.builder().build())
                .content(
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
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedWebFetchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webFetchToolResultBlock),
                jacksonTypeRef<WebFetchToolResultBlock>(),
            )

        assertThat(roundtrippedWebFetchToolResultBlock).isEqualTo(webFetchToolResultBlock)
    }
}
