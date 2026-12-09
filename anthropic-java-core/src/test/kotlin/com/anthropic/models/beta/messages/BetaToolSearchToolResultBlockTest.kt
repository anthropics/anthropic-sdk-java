package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaToolSearchToolResultBlockTest {

    @Test
    fun create() {
        val betaToolSearchToolResultBlock =
            BetaToolSearchToolResultBlock.builder()
                .content(
                    BetaToolSearchToolSearchResultBlock.builder()
                        .addToolReference(BetaToolReferenceBlock.of("get_weather"))
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(betaToolSearchToolResultBlock.content())
            .isEqualTo(
                BetaToolSearchToolResultBlock.Content.ofBetaToolSearchToolSearchResultBlock(
                    BetaToolSearchToolSearchResultBlock.builder()
                        .addToolReference(BetaToolReferenceBlock.of("get_weather"))
                        .build()
                )
            )
        assertThat(betaToolSearchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolSearchToolResultBlock =
            BetaToolSearchToolResultBlock.builder()
                .content(
                    BetaToolSearchToolSearchResultBlock.builder()
                        .addToolReference(BetaToolReferenceBlock.of("get_weather"))
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedBetaToolSearchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolSearchToolResultBlock),
                jacksonTypeRef<BetaToolSearchToolResultBlock>(),
            )

        assertThat(roundtrippedBetaToolSearchToolResultBlock)
            .isEqualTo(betaToolSearchToolResultBlock)
    }
}
