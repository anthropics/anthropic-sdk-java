package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebSearchToolResultBlockTest {

    @Test
    fun create() {
        val betaWebSearchToolResultBlock =
            BetaWebSearchToolResultBlock.builder()
                .contentOfResultBlocks(
                    listOf(
                        BetaWebSearchResultBlock.builder()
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
                .caller(BetaDirectCaller.builder().build())
                .build()

        assertThat(betaWebSearchToolResultBlock.content())
            .isEqualTo(
                BetaWebSearchToolResultBlockContent.ofResultBlocks(
                    listOf(
                        BetaWebSearchResultBlock.builder()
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
        assertThat(betaWebSearchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
        assertThat(betaWebSearchToolResultBlock.caller())
            .contains(
                BetaWebSearchToolResultBlock.Caller.ofDirect(BetaDirectCaller.builder().build())
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWebSearchToolResultBlock =
            BetaWebSearchToolResultBlock.builder()
                .contentOfResultBlocks(
                    listOf(
                        BetaWebSearchResultBlock.builder()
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
                .caller(BetaDirectCaller.builder().build())
                .build()

        val roundtrippedBetaWebSearchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebSearchToolResultBlock),
                jacksonTypeRef<BetaWebSearchToolResultBlock>(),
            )

        assertThat(roundtrippedBetaWebSearchToolResultBlock).isEqualTo(betaWebSearchToolResultBlock)
    }
}
