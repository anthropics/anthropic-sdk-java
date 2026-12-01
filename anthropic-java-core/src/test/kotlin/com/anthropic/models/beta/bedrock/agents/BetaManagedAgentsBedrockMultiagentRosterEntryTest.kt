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

internal class BetaManagedAgentsBedrockMultiagentRosterEntryTest {

    @Test
    fun ofAgent() {
        val agent =
            BetaManagedAgentsAgentReference.builder()
                .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                .version(1)
                .build()

        val betaManagedAgentsBedrockMultiagentRosterEntry =
            BetaManagedAgentsBedrockMultiagentRosterEntry.ofAgent(agent)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagentRosterEntry))
            .isEqualTo(mapOf("agent" to Optional.of(agent)))
    }

    @Test
    fun ofAgentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentRosterEntry =
            BetaManagedAgentsBedrockMultiagentRosterEntry.ofAgent(
                BetaManagedAgentsAgentReference.builder()
                    .id("agent_011CZkYqphY8vELVzwCUpqiQ")
                    .version(1)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntry =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentRosterEntry),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntry>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntry)
            .isEqualTo(betaManagedAgentsBedrockMultiagentRosterEntry)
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
        val betaManagedAgentsBedrockMultiagentRosterEntry =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntry>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMultiagentRosterEntry.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMultiagentRosterEntry: BetaManagedAgentsBedrockMultiagentRosterEntry
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("agent" to betaManagedAgentsBedrockMultiagentRosterEntry.agent())
            .filterValues { it.isPresent }
}
