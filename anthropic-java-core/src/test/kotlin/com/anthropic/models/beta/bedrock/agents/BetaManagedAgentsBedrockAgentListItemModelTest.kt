package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsModel
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockAgentListItemModelTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockAgentListItemModel =
            BetaManagedAgentsBedrockAgentListItemModel.of(BetaManagedAgentsModel.CLAUDE_OPUS_5_6)

        assertThat(betaManagedAgentsBedrockAgentListItemModel.id())
            .isEqualTo(BetaManagedAgentsModel.CLAUDE_OPUS_5_6)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentListItemModel =
            BetaManagedAgentsBedrockAgentListItemModel.of(BetaManagedAgentsModel.CLAUDE_OPUS_5_6)

        val roundtrippedBetaManagedAgentsBedrockAgentListItemModel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentListItemModel),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentListItemModel>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentListItemModel)
            .isEqualTo(betaManagedAgentsBedrockAgentListItemModel)
    }
}
