package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockMultiagentParamsTest {

    @Test
    fun ofCoordinator() {
        val coordinator =
            BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                .build()

        val betaManagedAgentsBedrockMultiagentParams =
            BetaManagedAgentsBedrockMultiagentParams.ofCoordinator(coordinator)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagentParams))
            .isEqualTo(mapOf("coordinator" to Optional.of(coordinator)))
    }

    @Test
    fun ofCoordinatorRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentParams =
            BetaManagedAgentsBedrockMultiagentParams.ofCoordinator(
                BetaManagedAgentsBedrockMultiagentCoordinatorParams.builder()
                    .addAgent("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .addAgent(BetaManagedAgentsMultiagentSelfParams.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockMultiagentParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentParams),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentParams)
            .isEqualTo(betaManagedAgentsBedrockMultiagentParams)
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
        val betaManagedAgentsBedrockMultiagentParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockMultiagentParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMultiagentParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMultiagentParams: BetaManagedAgentsBedrockMultiagentParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "coordinator" to betaManagedAgentsBedrockMultiagentParams.coordinator()
            )
            .filterValues { it.isPresent }
}
