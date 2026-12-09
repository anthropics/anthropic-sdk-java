package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextEditorCodeExecutionStrReplaceResultBlockTest {

    @Test
    fun create() {
        val textEditorCodeExecutionStrReplaceResultBlock =
            TextEditorCodeExecutionStrReplaceResultBlock.builder()
                .addLine("-  \"debug\": true")
                .addLine("+  \"debug\": false")
                .newLines(1L)
                .newStart(3L)
                .oldLines(1L)
                .oldStart(3L)
                .build()

        assertThat(textEditorCodeExecutionStrReplaceResultBlock.lines().getOrNull())
            .containsExactly("-  \"debug\": true", "+  \"debug\": false")
        assertThat(textEditorCodeExecutionStrReplaceResultBlock.newLines()).contains(1L)
        assertThat(textEditorCodeExecutionStrReplaceResultBlock.newStart()).contains(3L)
        assertThat(textEditorCodeExecutionStrReplaceResultBlock.oldLines()).contains(1L)
        assertThat(textEditorCodeExecutionStrReplaceResultBlock.oldStart()).contains(3L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val textEditorCodeExecutionStrReplaceResultBlock =
            TextEditorCodeExecutionStrReplaceResultBlock.builder()
                .addLine("-  \"debug\": true")
                .addLine("+  \"debug\": false")
                .newLines(1L)
                .newStart(3L)
                .oldLines(1L)
                .oldStart(3L)
                .build()

        val roundtrippedTextEditorCodeExecutionStrReplaceResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(textEditorCodeExecutionStrReplaceResultBlock),
                jacksonTypeRef<TextEditorCodeExecutionStrReplaceResultBlock>(),
            )

        assertThat(roundtrippedTextEditorCodeExecutionStrReplaceResultBlock)
            .isEqualTo(textEditorCodeExecutionStrReplaceResultBlock)
    }
}
