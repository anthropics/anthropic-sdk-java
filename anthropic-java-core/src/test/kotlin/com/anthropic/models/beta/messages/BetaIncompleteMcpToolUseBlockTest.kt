package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaIncompleteMcpToolUseBlockTest {

    @Test
    fun create() {
        val betaIncompleteMcpToolUseBlock =
            BetaIncompleteMcpToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .serverName("server_name")
                .toolUseId("tool_use_id")
                .build()

        assertThat(betaIncompleteMcpToolUseBlock.name()).isEqualTo("name")
        assertThat(betaIncompleteMcpToolUseBlock.partialJson()).isEqualTo("partial_json")
        assertThat(betaIncompleteMcpToolUseBlock.serverName()).isEqualTo("server_name")
        assertThat(betaIncompleteMcpToolUseBlock.toolUseId()).isEqualTo("tool_use_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaIncompleteMcpToolUseBlock =
            BetaIncompleteMcpToolUseBlock.builder()
                .name("name")
                .partialJson("partial_json")
                .serverName("server_name")
                .toolUseId("tool_use_id")
                .build()

        val roundtrippedBetaIncompleteMcpToolUseBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaIncompleteMcpToolUseBlock),
                jacksonTypeRef<BetaIncompleteMcpToolUseBlock>(),
            )

        assertThat(roundtrippedBetaIncompleteMcpToolUseBlock)
            .isEqualTo(betaIncompleteMcpToolUseBlock)
    }
}
