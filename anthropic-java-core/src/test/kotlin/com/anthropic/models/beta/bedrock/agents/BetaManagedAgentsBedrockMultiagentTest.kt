package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsAgentReference
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockMultiagentTest {

    @Test
    fun ofCoordinator() {
        val coordinator =
            BetaManagedAgentsBedrockMultiagentCoordinator.builder()
                .addAgent(
                    BetaManagedAgentsAgentReference.builder()
                        .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                        .version(1)
                        .build()
                )
                .build()

        val betaManagedAgentsBedrockMultiagent =
            BetaManagedAgentsBedrockMultiagent.ofCoordinator(coordinator)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagent))
            .isEqualTo(mapOf("coordinator" to Optional.of(coordinator)))
    }

    @Test
    fun ofCoordinatorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagent =
            BetaManagedAgentsBedrockMultiagent.ofCoordinator(
                BetaManagedAgentsBedrockMultiagentCoordinator.builder()
                    .addAgent(
                        BetaManagedAgentsAgentReference.builder()
                            .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                            .version(1)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockMultiagent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagent),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagent)
            .isEqualTo(betaManagedAgentsBedrockMultiagent)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaManagedAgentsBedrockMultiagent =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockMultiagent>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMultiagent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMultiagent: BetaManagedAgentsBedrockMultiagent
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "coordinator" to betaManagedAgentsBedrockMultiagent.coordinator()
            )
            .filterValues { it.isPresent }
}
