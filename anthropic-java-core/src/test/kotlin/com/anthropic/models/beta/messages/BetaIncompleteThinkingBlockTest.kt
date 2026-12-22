package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncompleteThinkingBlockTest {

    @Test
    fun create() {
        val betaIncompleteThinkingBlock = BetaIncompleteThinkingBlock.of("thinking")

        assertThat(betaIncompleteThinkingBlock.thinking()).isEqualTo("thinking")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteThinkingBlock = BetaIncompleteThinkingBlock.of("thinking")

        val roundtrippedBetaIncompleteThinkingBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteThinkingBlock),
                jacksonTypeRef<BetaIncompleteThinkingBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteThinkingBlock).isEqualTo(betaIncompleteThinkingBlock)
    }
}
