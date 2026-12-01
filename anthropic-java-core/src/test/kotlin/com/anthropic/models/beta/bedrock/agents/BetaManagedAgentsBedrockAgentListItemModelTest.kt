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
            BetaManagedAgentsBedrockAgentListItemModel.of(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)

        assertThat(betaManagedAgentsBedrockAgentListItemModel.id())
            .isEqualTo(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockAgentListItemModel =
            BetaManagedAgentsBedrockAgentListItemModel.of(BetaManagedAgentsModel.CLAUDE_FABLE_5_2)

        val roundtrippedBetaManagedAgentsBedrockAgentListItemModel =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockAgentListItemModel),
                jacksonTypeRef<BetaManagedAgentsBedrockAgentListItemModel>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockAgentListItemModel)
            .isEqualTo(betaManagedAgentsBedrockAgentListItemModel)
    }
}
