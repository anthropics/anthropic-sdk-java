package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTextEditorCodeExecutionStrReplaceResultBlockTest {

    @Test
    fun create() {
        val betaTextEditorCodeExecutionStrReplaceResultBlock =
            BetaTextEditorCodeExecutionStrReplaceResultBlock.builder()
                .addLine("-  \"debug\": true")
                .addLine("+  \"debug\": false")
                .newLines(1L)
                .newStart(3L)
                .oldLines(1L)
                .oldStart(3L)
                .build()

        assertThat(betaTextEditorCodeExecutionStrReplaceResultBlock.lines().getOrNull())
            .containsExactly("-  \"debug\": true", "+  \"debug\": false")
        assertThat(betaTextEditorCodeExecutionStrReplaceResultBlock.newLines()).contains(1L)
        assertThat(betaTextEditorCodeExecutionStrReplaceResultBlock.newStart()).contains(3L)
        assertThat(betaTextEditorCodeExecutionStrReplaceResultBlock.oldLines()).contains(1L)
        assertThat(betaTextEditorCodeExecutionStrReplaceResultBlock.oldStart()).contains(3L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTextEditorCodeExecutionStrReplaceResultBlock =
            BetaTextEditorCodeExecutionStrReplaceResultBlock.builder()
                .addLine("-  \"debug\": true")
                .addLine("+  \"debug\": false")
                .newLines(1L)
                .newStart(3L)
                .oldLines(1L)
                .oldStart(3L)
                .build()

        val roundtrippedBetaTextEditorCodeExecutionStrReplaceResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTextEditorCodeExecutionStrReplaceResultBlock),
                jacksonTypeRef<BetaTextEditorCodeExecutionStrReplaceResultBlock>(),
            )

        assertThat(roundtrippedBetaTextEditorCodeExecutionStrReplaceResultBlock)
            .isEqualTo(betaTextEditorCodeExecutionStrReplaceResultBlock)
    }
}
