package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextEditorCodeExecutionViewResultBlockTest {

    @Test
    fun create() {
        val textEditorCodeExecutionViewResultBlock =
            TextEditorCodeExecutionViewResultBlock.builder()
                .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                .fileType(TextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                .numLines(4L)
                .startLine(1L)
                .totalLines(4L)
                .build()

        assertThat(textEditorCodeExecutionViewResultBlock.content())
            .isEqualTo("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
        assertThat(textEditorCodeExecutionViewResultBlock.fileType())
            .isEqualTo(TextEditorCodeExecutionViewResultBlock.FileType.TEXT)
        assertThat(textEditorCodeExecutionViewResultBlock.numLines()).contains(4L)
        assertThat(textEditorCodeExecutionViewResultBlock.startLine()).contains(1L)
        assertThat(textEditorCodeExecutionViewResultBlock.totalLines()).contains(4L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val textEditorCodeExecutionViewResultBlock =
            TextEditorCodeExecutionViewResultBlock.builder()
                .content("{\n  \"setting\": \"value\",\n  \"debug\": true\n}")
                .fileType(TextEditorCodeExecutionViewResultBlock.FileType.TEXT)
                .numLines(4L)
                .startLine(1L)
                .totalLines(4L)
                .build()

        val roundtrippedTextEditorCodeExecutionViewResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(textEditorCodeExecutionViewResultBlock),
                jacksonTypeRef<TextEditorCodeExecutionViewResultBlock>(),
            )

        assertThat(roundtrippedTextEditorCodeExecutionViewResultBlock)
            .isEqualTo(textEditorCodeExecutionViewResultBlock)
    }
}
