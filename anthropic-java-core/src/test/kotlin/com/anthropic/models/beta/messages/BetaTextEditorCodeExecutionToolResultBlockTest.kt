package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTextEditorCodeExecutionToolResultBlockTest {

    @Test
    fun create() {
        val betaTextEditorCodeExecutionToolResultBlock =
            BetaTextEditorCodeExecutionToolResultBlock.builder()
                .content(
                    BetaTextEditorCodeExecutionViewResultBlock.builder()
                        .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                        .fileType(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                        .numLines(4L)
                        .startLine(1L)
                        .totalLines(4L)
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(betaTextEditorCodeExecutionToolResultBlock.content())
            .isEqualTo(
                BetaTextEditorCodeExecutionToolResultBlock.Content
                    .ofBetaTextEditorCodeExecutionViewResultBlock(
                        BetaTextEditorCodeExecutionViewResultBlock.builder()
                            .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                            .fileType(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                            .numLines(4L)
                            .startLine(1L)
                            .totalLines(4L)
                            .build()
                    )
            )
        assertThat(betaTextEditorCodeExecutionToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTextEditorCodeExecutionToolResultBlock =
            BetaTextEditorCodeExecutionToolResultBlock.builder()
                .content(
                    BetaTextEditorCodeExecutionViewResultBlock.builder()
                        .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                        .fileType(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                        .numLines(4L)
                        .startLine(1L)
                        .totalLines(4L)
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBetaTextEditorCodeExecutionToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTextEditorCodeExecutionToolResultBlock),
                jacksonTypeRef<BetaTextEditorCodeExecutionToolResultBlock>(),
            )

        assertThat(roundtrippedBetaTextEditorCodeExecutionToolResultBlock)
            .isEqualTo(betaTextEditorCodeExecutionToolResultBlock)
    }
}
