package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class CodeExecutionToolResultBlockTest {

    @Test
    fun create() {
        val codeExecutionToolResultBlock =
            CodeExecutionToolResultBlock.builder()
                .content(
                    CodeExecutionResultBlock.builder()
                        .addContent(CodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(codeExecutionToolResultBlock.content())
            .isEqualTo(
                CodeExecutionToolResultBlockContent.ofResultBlock(
                    CodeExecutionResultBlock.builder()
                        .addContent(CodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
            )
        assertThat(codeExecutionToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val codeExecutionToolResultBlock =
            CodeExecutionToolResultBlock.builder()
                .content(
                    CodeExecutionResultBlock.builder()
                        .addContent(CodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedCodeExecutionToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(codeExecutionToolResultBlock),
                jacksonTypeRef<CodeExecutionToolResultBlock>(),
            )

        assertThat(roundtrippedCodeExecutionToolResultBlock).isEqualTo(codeExecutionToolResultBlock)
    }
}
