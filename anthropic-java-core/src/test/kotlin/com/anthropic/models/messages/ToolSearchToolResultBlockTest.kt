package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ToolSearchToolResultBlockTest {

    @Test
    fun create() {
        val toolSearchToolResultBlock =
            ToolSearchToolResultBlock.builder()
                .content(
                    ToolSearchToolSearchResultBlock.builder()
                        .addToolReference(ToolReferenceBlock.of("get_weather"))
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        assertThat(toolSearchToolResultBlock.content())
            .isEqualTo(
                ToolSearchToolResultBlock.Content.ofToolSearchToolSearchResultBlock(
                    ToolSearchToolSearchResultBlock.builder()
                        .addToolReference(ToolReferenceBlock.of("get_weather"))
                        .build()
                )
            )
        assertThat(toolSearchToolResultBlock.toolUseId()).isEqualTo("srvtoolu_c")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val toolSearchToolResultBlock =
            ToolSearchToolResultBlock.builder()
                .content(
                    ToolSearchToolSearchResultBlock.builder()
                        .addToolReference(ToolReferenceBlock.of("get_weather"))
                        .build()
                )
                .toolUseId("srvtoolu_c")
                .build()

        val roundtrippedToolSearchToolResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(toolSearchToolResultBlock),
                jacksonTypeRef<ToolSearchToolResultBlock>(),
            )

        assertThat(roundtrippedToolSearchToolResultBlock).isEqualTo(toolSearchToolResultBlock)
    }
}
