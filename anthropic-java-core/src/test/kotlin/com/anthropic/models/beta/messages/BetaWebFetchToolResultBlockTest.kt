package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebFetchToolResultBlockTest {

    @Test
    fun create() {
        val betaWebFetchToolResultBlock =
            BetaWebFetchToolResultBlock.builder()
                .content(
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
                )
                .toolUseId("srvtoolu_c")
                .caller(BetaDirectCaller.builder().build())
                .build()

        assertThat(betaWebFetchToolResultBlock.content())
            .isEqualTo(
                BetaWebFetchToolResultBlock.Content.ofBetaWebFetchBlock(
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
                )
            )
        assertThat(betaWebFetchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
        assertThat(betaWebFetchToolResultBlock.caller())
            .contains(
                BetaWebFetchToolResultBlock.Caller.ofDirect(BetaDirectCaller.builder().build())
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWebFetchToolResultBlock =
            BetaWebFetchToolResultBlock.builder()
                .content(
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
                )
                .toolUseId("srvtoolu_c")
                .caller(BetaDirectCaller.builder().build())
                .build()

        val roundtrippedBetaWebFetchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebFetchToolResultBlock),
                jacksonTypeRef<BetaWebFetchToolResultBlock>(),
            )

        assertThat(roundtrippedBetaWebFetchToolResultBlock).isEqualTo(betaWebFetchToolResultBlock)
    }
}
