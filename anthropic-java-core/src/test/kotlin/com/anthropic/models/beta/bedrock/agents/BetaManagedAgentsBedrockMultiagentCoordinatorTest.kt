package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentReference
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMultiagentCoordinatorTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMultiagentCoordinator =
            BetaManagedAgentsBedrockMultiagentCoordinator.builder()
                .addAgent(
                    BetaManagedAgentsAgentReference.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .version(1)
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsBedrockMultiagentCoordinator.agents())
            .containsExactly(
                BetaManagedAgentsBedrockMultiagentRosterEntry.ofAgent(
                    BetaManagedAgentsAgentReference.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .version(1)
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentCoordinator =
            BetaManagedAgentsBedrockMultiagentCoordinator.builder()
                .addAgent(
                    BetaManagedAgentsAgentReference.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .version(1)
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsBedrockMultiagentCoordinator =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentCoordinator),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentCoordinator>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentCoordinator)
            .isEqualTo(betaManagedAgentsBedrockMultiagentCoordinator)
    }
}
