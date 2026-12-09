package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaToolSearchToolSearchResultBlockTest {

    @Test
    fun create() {
        val betaToolSearchToolSearchResultBlock =
            BetaToolSearchToolSearchResultBlock.builder()
                .addToolReference(BetaToolReferenceBlock.of("get_weather"))
                .build()

        assertThat(betaToolSearchToolSearchResultBlock.toolReferences())
            .containsExactly(BetaToolReferenceBlock.of("get_weather"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaToolSearchToolSearchResultBlock =
            BetaToolSearchToolSearchResultBlock.builder()
                .addToolReference(BetaToolReferenceBlock.of("get_weather"))
                .build()

        val roundtrippedBetaToolSearchToolSearchResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaToolSearchToolSearchResultBlock),
                jacksonTypeRef<BetaToolSearchToolSearchResultBlock>(),
            )

        assertThat(roundtrippedBetaToolSearchToolSearchResultBlock)
            .isEqualTo(betaToolSearchToolSearchResultBlock)
    }
}
