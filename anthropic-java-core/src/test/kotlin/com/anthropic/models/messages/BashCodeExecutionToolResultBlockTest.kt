package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BashCodeExecutionToolResultBlockTest {

    @Test
    fun create() {
        val bashCodeExecutionToolResultBlock =
            BashCodeExecutionToolResultBlock.builder()
                .content(
                    BashCodeExecutionResultBlock.builder()
                        .addContent(
                            BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(bashCodeExecutionToolResultBlock.content())
            .isEqualTo(
                BashCodeExecutionToolResultBlock.Content.ofBashCodeExecutionResultBlock(
                    BashCodeExecutionResultBlock.builder()
                        .addContent(
                            BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
            )
        assertThat(bashCodeExecutionToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bashCodeExecutionToolResultBlock =
            BashCodeExecutionToolResultBlock.builder()
                .content(
                    BashCodeExecutionResultBlock.builder()
                        .addContent(
                            BashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBashCodeExecutionToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bashCodeExecutionToolResultBlock),
                jacksonTypeRef<BashCodeExecutionToolResultBlock>(),
            )

        assertThat(roundtrippedBashCodeExecutionToolResultBlock)
            .isEqualTo(bashCodeExecutionToolResultBlock)
    }
}
