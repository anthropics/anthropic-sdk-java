package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaCodeExecutionToolResultBlockTest {

    @Test
    fun create() {
        val betaCodeExecutionToolResultBlock =
            BetaCodeExecutionToolResultBlock.builder()
                .content(
                    BetaCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(betaCodeExecutionToolResultBlock.content())
            .isEqualTo(
                BetaCodeExecutionToolResultBlockContent.ofResultBlock(
                    BetaCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
            )
        assertThat(betaCodeExecutionToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaCodeExecutionToolResultBlock =
            BetaCodeExecutionToolResultBlock.builder()
                .content(
                    BetaCodeExecutionResultBlock.builder()
                        .addContent(
                            BetaCodeExecutionOutputBlock.of("file_011CNha8iCJcU1wXNR6q4V8w")
                        )
                        .returnCode(0L)
                        .stderr("")
                        .stdout("Mean: 5.5\nStandard deviation: 2.87\nSaved histogram.png\n")
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBetaCodeExecutionToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaCodeExecutionToolResultBlock),
                jacksonTypeRef<BetaCodeExecutionToolResultBlock>(),
            )

        assertThat(roundtrippedBetaCodeExecutionToolResultBlock)
            .isEqualTo(betaCodeExecutionToolResultBlock)
    }
}
