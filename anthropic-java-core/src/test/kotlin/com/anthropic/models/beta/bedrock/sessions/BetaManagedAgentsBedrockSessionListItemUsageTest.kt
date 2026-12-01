package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionListItemUsageTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionListItemUsage =
            BetaManagedAgentsBedrockSessionListItemUsage.builder()
                .inputTokens(0L)
                .outputTokens(0L)
                .build()

        assertThat(betaManagedAgentsBedrockSessionListItemUsage.inputTokens()).contains(0L)
        assertThat(betaManagedAgentsBedrockSessionListItemUsage.outputTokens()).contains(0L)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionListItemUsage =
            BetaManagedAgentsBedrockSessionListItemUsage.builder()
                .inputTokens(0L)
                .outputTokens(0L)
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionListItemUsage =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionListItemUsage),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionListItemUsage>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionListItemUsage)
            .isEqualTo(betaManagedAgentsBedrockSessionListItemUsage)
    }
}
