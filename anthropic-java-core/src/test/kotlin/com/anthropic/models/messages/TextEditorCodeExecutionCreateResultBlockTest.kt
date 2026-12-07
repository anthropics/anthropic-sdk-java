package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TextEditorCodeExecutionCreateResultBlockTest {

    @Test
    fun create() {
        val textEditorCodeExecutionCreateResultBlock =
            TextEditorCodeExecutionCreateResultBlock.of(false)

        assertThat(textEditorCodeExecutionCreateResultBlock.isFileUpdate()).isEqualTo(false)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val textEditorCodeExecutionCreateResultBlock =
            TextEditorCodeExecutionCreateResultBlock.of(false)

        val roundtrippedTextEditorCodeExecutionCreateResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(textEditorCodeExecutionCreateResultBlock),
                jacksonTypeRef<TextEditorCodeExecutionCreateResultBlock>(),
            )

        assertThat(roundtrippedTextEditorCodeExecutionCreateResultBlock)
            .isEqualTo(textEditorCodeExecutionCreateResultBlock)
    }
}
