package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaBashCodeExecutionResultBlockTest {

    @Test
    fun create() {
        val betaBashCodeExecutionResultBlock =
            BetaBashCodeExecutionResultBlock.builder()
                .addContent(BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                .returnCode(0L)
                .stderr("")
                .stdout("Wrote 120 rows to report.csv\n")
                .build()

        assertThat(betaBashCodeExecutionResultBlock.content())
            .containsExactly(BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
        assertThat(betaBashCodeExecutionResultBlock.returnCode()).isEqualTo(0L)
        assertThat(betaBashCodeExecutionResultBlock.stderr()).isEqualTo("")
        assertThat(betaBashCodeExecutionResultBlock.stdout())
            .isEqualTo("Wrote 120 rows to report.csv\n")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaBashCodeExecutionResultBlock =
            BetaBashCodeExecutionResultBlock.builder()
                .addContent(BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w"))
                .returnCode(0L)
                .stderr("")
                .stdout("Wrote 120 rows to report.csv\n")
                .build()

        val roundtrippedBetaBashCodeExecutionResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaBashCodeExecutionResultBlock),
                jacksonTypeRef<BetaBashCodeExecutionResultBlock>(),
            )

        assertThat(roundtrippedBetaBashCodeExecutionResultBlock)
            .isEqualTo(betaBashCodeExecutionResultBlock)
    }
}
