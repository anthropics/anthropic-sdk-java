package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTextEditorCodeExecutionViewResultBlockTest {

    @Test
    fun create() {
        val betaTextEditorCodeExecutionViewResultBlock =
            BetaTextEditorCodeExecutionViewResultBlock.builder()
                .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                .fileType(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                .numLines(4L)
                .startLine(1L)
                .totalLines(4L)
                .build()

        assertThat(betaTextEditorCodeExecutionViewResultBlock.content())
            .isEqualTo("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
        assertThat(betaTextEditorCodeExecutionViewResultBlock.fileType())
            .isEqualTo(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
        assertThat(betaTextEditorCodeExecutionViewResultBlock.numLines()).contains(4L)
        assertThat(betaTextEditorCodeExecutionViewResultBlock.startLine()).contains(1L)
        assertThat(betaTextEditorCodeExecutionViewResultBlock.totalLines()).contains(4L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTextEditorCodeExecutionViewResultBlock =
            BetaTextEditorCodeExecutionViewResultBlock.builder()
                .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                .fileType(BetaTextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                .numLines(4L)
                .startLine(1L)
                .totalLines(4L)
                .build()

        val roundtrippedBetaTextEditorCodeExecutionViewResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTextEditorCodeExecutionViewResultBlock),
                jacksonTypeRef<BetaTextEditorCodeExecutionViewResultBlock>(),
            )

        assertThat(roundtrippedBetaTextEditorCodeExecutionViewResultBlock)
            .isEqualTo(betaTextEditorCodeExecutionViewResultBlock)
    }
}
