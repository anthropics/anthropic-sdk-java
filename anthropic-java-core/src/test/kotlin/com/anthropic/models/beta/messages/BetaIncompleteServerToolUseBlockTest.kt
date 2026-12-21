package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncompleteServerToolUseBlockTest {

    @Test
    fun create() {
        val betaIncompleteServerToolUseBlock =
            BetaIncompleteServerToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .caller(BetaDirectCaller.builder().build())
                .build()

        assertThat(betaIncompleteServerToolUseBlock.name()).isEqualTo("name")
        assertThat(betaIncompleteServerToolUseBlock.partialJson()).isEqualTo("partial_json")
        assertThat(betaIncompleteServerToolUseBlock.toolUseId()).isEqualTo("tool_use_id")
        assertThat(betaIncompleteServerToolUseBlock.caller())
            .contains(BetaToolUseCaller.ofDirect(BetaDirectCaller.builder().build()))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteServerToolUseBlock =
            BetaIncompleteServerToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .caller(BetaDirectCaller.builder().build())
                .build()

        val roundtrippedBetaIncompleteServerToolUseBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteServerToolUseBlock),
                jacksonTypeRef<BetaIncompleteServerToolUseBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteServerToolUseBlock)
            .isEqualTo(betaIncompleteServerToolUseBlock)
    }
}
