package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAdvisorResultBlockTest {

    @Test
    fun create() {
        val betaAdvisorResultBlock =
            BetaAdvisorResultBlock.builder()
                .stopReason("end_turn")
                .text(
                    "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
                )
                .build()

        assertThat(betaAdvisorResultBlock.stopReason()).contains("end_turn")
        assertThat(betaAdvisorResultBlock.text())
            .isEqualTo(
                "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAdvisorResultBlock =
            BetaAdvisorResultBlock.builder()
                .stopReason("end_turn")
                .text(
                    "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
                )
                .build()

        val roundtrippedBetaAdvisorResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAdvisorResultBlock),
                jacksonTypeRef<BetaAdvisorResultBlock>(),
            )

        assertThat(roundtrippedBetaAdvisorResultBlock).isEqualTo(betaAdvisorResultBlock)
    }
}
