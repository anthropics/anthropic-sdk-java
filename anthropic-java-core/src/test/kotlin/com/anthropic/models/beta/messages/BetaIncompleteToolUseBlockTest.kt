package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncompleteToolUseBlockTest {

    @Test
    fun create() {
        val betaIncompleteToolUseBlock =
            BetaIncompleteToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .toolsetName("toolset_name")
                .caller(BetaDirectCaller.builder().build())
                .build()

        assertThat(betaIncompleteToolUseBlock.name()).isEqualTo("name")
        assertThat(betaIncompleteToolUseBlock.partialJson()).isEqualTo("partial_json")
        assertThat(betaIncompleteToolUseBlock.toolUseId()).isEqualTo("tool_use_id")
        assertThat(betaIncompleteToolUseBlock.toolsetName()).contains("toolset_name")
        assertThat(betaIncompleteToolUseBlock.caller())
            .contains(BetaToolUseCaller.ofDirect(BetaDirectCaller.builder().build()))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteToolUseBlock =
            BetaIncompleteToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .toolUseId("tool_use_id")
                .toolsetName("toolset_name")
                .caller(BetaDirectCaller.builder().build())
                .build()

        val roundtrippedBetaIncompleteToolUseBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteToolUseBlock),
                jacksonTypeRef<BetaIncompleteToolUseBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteToolUseBlock).isEqualTo(betaIncompleteToolUseBlock)
    }
}
