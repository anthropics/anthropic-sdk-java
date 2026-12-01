package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockModelConfigParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockModelConfigParams =
            BetaManagedAgentsBedrockModelConfigParams.builder()
                .id("us.anthropic.claude-sonnet-5-5")
                .effort(
                    BetaManagedAgentsBedrockModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                        .LOW
                )
                .build()

        assertThat(betaManagedAgentsBedrockModelConfigParams.id())
            .isEqualTo("us.anthropic.claude-sonnet-5-5")
        assertThat(betaManagedAgentsBedrockModelConfigParams.effort())
            .contains(
                BetaManagedAgentsBedrockModelConfigParams.Effort.ofBetaManagedAgentsEffortLevel(
                    BetaManagedAgentsBedrockModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                        .LOW
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockModelConfigParams =
            BetaManagedAgentsBedrockModelConfigParams.builder()
                .id("us.anthropic.claude-sonnet-5-5")
                .effort(
                    BetaManagedAgentsBedrockModelConfigParams.Effort.BetaManagedAgentsEffortLevel
                        .LOW
                )
                .build()

        val roundtrippedBetaManagedAgentsBedrockModelConfigParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockModelConfigParams),
                jacksonTypeRef<BetaManagedAgentsBedrockModelConfigParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockModelConfigParams)
            .isEqualTo(betaManagedAgentsBedrockModelConfigParams)
    }
}
