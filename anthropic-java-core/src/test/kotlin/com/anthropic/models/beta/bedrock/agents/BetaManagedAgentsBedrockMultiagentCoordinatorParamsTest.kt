package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMultiagentCoordinatorParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMultiagentCoordinatorParams =
            BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                .build()

        assertThat(betaManagedAgentsBedrockMultiagentCoordinatorParams.agents())
            .containsExactly(
                BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofString(
                    "agent_011CZkYqphY8vELVzwCUpqiQ"
                ),
                BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofMultiagentSelf(
                    BetaManagedAgentsMultiagentSelfParams.builder().build()
                ),
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentCoordinatorParams =
            BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                .build()

        val roundtrippedBetaManagedAgentsBedrockMultiagentCoordinatorParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentCoordinatorParams),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentCoordinatorParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentCoordinatorParams)
            .isEqualTo(betaManagedAgentsBedrockMultiagentCoordinatorParams)
    }
}
