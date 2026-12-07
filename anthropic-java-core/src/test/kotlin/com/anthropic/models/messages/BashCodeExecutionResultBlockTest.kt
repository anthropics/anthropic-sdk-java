package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BashCodeExecutionResultBlockTest {

    @Test
    fun create() {
        val bashCodeExecutionResultBlock =
            BashCodeExecutionResultBlock.builder()
                .addContent(BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                .returnCode(0L)
                .stderr("")
                .stdout("Wrote 120 rows to report.csv\n")
                .build()

        assertThat(bashCodeExecutionResultBlock.content())
            .containsExactly(BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
        assertThat(bashCodeExecutionResultBlock.returnCode()).isEqualTo(0L)
        assertThat(bashCodeExecutionResultBlock.stderr()).isEqualTo("")
        assertThat(bashCodeExecutionResultBlock.stdout())
            .isEqualTo("Wrote 120 rows to report.csv\n")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bashCodeExecutionResultBlock =
            BashCodeExecutionResultBlock.builder()
                .addContent(BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                .returnCode(0L)
                .stderr("")
                .stdout("Wrote 120 rows to report.csv\n")
                .build()

        val roundtrippedBashCodeExecutionResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bashCodeExecutionResultBlock),
                jacksonTypeRef<BashCodeExecutionResultBlock>(),
            )

        assertThat(roundtrippedBashCodeExecutionResultBlock).isEqualTo(bashCodeExecutionResultBlock)
    }
}
