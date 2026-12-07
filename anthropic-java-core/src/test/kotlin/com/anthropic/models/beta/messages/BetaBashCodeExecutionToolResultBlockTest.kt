package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaBashCodeExecutionToolResultBlockTest {

    @Test
    fun create() {
        val betaBashCodeExecutionToolResultBlock =
            BetaBashCodeExecutionToolResultBlock.builder()
                .content(
                    BetaBashCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(betaBashCodeExecutionToolResultBlock.content())
            .isEqualTo(
                BetaBashCodeExecutionToolResultBlock.Content.ofBetaBashCodeExecutionResultBlock(
                    BetaBashCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
            )
        assertThat(betaBashCodeExecutionToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaBashCodeExecutionToolResultBlock =
            BetaBashCodeExecutionToolResultBlock.builder()
                .content(
                    BetaBashCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaBashCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Wrote 120 rows to report.csv\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBetaBashCodeExecutionToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaBashCodeExecutionToolResultBlock),
                jacksonTypeRef<BetaBashCodeExecutionToolResultBlock>(),
            )

        assertThat(roundtrippedBetaBashCodeExecutionToolResultBlock)
            .isEqualTo(betaBashCodeExecutionToolResultBlock)
    }
}
