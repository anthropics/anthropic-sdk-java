package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class WebSearchToolResultBlockTest {

    @Test
    fun create() {
        val webSearchToolResultBlock =
            WebSearchToolResultBlock.builder()
                .caller(DirectCaller.builder().build())
                .contentOfResultBlocks(
                    listOf(
                        WebSearchResultBlock.builder()
                            .encryptedContent(
                                "EqgfCioIARgBIiQ3YTAwMjY1Mi1mZjM5LTQ1NGUtODgxNC1kNjNjNTk1ZWI3Y2M"
                            )
                            .pageAge("April 30, 2025")
                            .title("Claude Shannon - Wikipedia")
                            .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                            .build()
                    )
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(webSearchToolResultBlock.caller())
            .isEqualTo(WebSearchToolResultBlock.Caller.ofDirect(DirectCaller.builder().build()))
        assertThat(webSearchToolResultBlock.content())
            .isEqualTo(
                WebSearchToolResultBlockContent.ofResultBlocks(
                    listOf(
                        WebSearchResultBlock.builder()
                            .encryptedContent(
                                "EqgfCioIARgBIiQ3YTAwMjY1Mi1mZjM5LTQ1NGUtODgxNC1kNjNjNTk1ZWI3Y2M"
                            )
                            .pageAge("April 30, 2025")
                            .title("Claude Shannon - Wikipedia")
                            .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                            .build()
                    )
                )
            )
        assertThat(webSearchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val webSearchToolResultBlock =
            WebSearchToolResultBlock.builder()
                .caller(DirectCaller.builder().build())
                .contentOfResultBlocks(
                    listOf(
                        WebSearchResultBlock.builder()
                            .encryptedContent(
                                "EqgfCioIARgBIiQ3YTAwMjY1Mi1mZjM5LTQ1NGUtODgxNC1kNjNjNTk1ZWI3Y2M"
                            )
                            .pageAge("April 30, 2025")
                            .title("Claude Shannon - Wikipedia")
                            .url("https://en.wikipedia.org/wiki/Claude_Shannon")
                            .build()
                    )
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedWebSearchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(webSearchToolResultBlock),
                jacksonTypeRef<WebSearchToolResultBlock>(),
            )

        assertThat(roundtrippedWebSearchToolResultBlock).isEqualTo(webSearchToolResultBlock)
    }
}
