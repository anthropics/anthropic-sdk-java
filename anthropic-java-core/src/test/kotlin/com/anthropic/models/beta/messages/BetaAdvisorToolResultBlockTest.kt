package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAdvisorToolResultBlockTest {

    @Test
    fun create() {
        val betaAdvisorToolResultBlock =
            BetaAdvisorToolResultBlock.builder()
                .content(
                    BetaAdvisorResultBlock.builder()
                        .stopReason("end_turn")
                        .text(
                            "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
                        )
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(betaAdvisorToolResultBlock.content())
            .isEqualTo(
                BetaAdvisorToolResultBlock.Content.ofBetaAdvisorResultBlock(
                    BetaAdvisorResultBlock.builder()
                        .stopReason("end_turn")
                        .text(
                            "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
                        )
                        .build()
                )
            )
        assertThat(betaAdvisorToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAdvisorToolResultBlock =
            BetaAdvisorToolResultBlock.builder()
                .content(
                    BetaAdvisorResultBlock.builder()
                        .stopReason("end_turn")
                        .text(
                            "Use a channel-based coordination pattern. Close the input channel first, then wait on a WaitGroup so that in-flight work drains before shutdown."
                        )
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBetaAdvisorToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAdvisorToolResultBlock),
                jacksonTypeRef<BetaAdvisorToolResultBlock>(),
            )

        assertThat(roundtrippedBetaAdvisorToolResultBlock).isEqualTo(betaAdvisorToolResultBlock)
    }
}
