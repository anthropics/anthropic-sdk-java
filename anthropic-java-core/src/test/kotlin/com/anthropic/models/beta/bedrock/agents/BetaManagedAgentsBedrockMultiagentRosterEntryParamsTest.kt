package com.anthropic.models.beta.bedrock.agents

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.agents.BetaManagedAgentsMultiagentSelfParams
import com.anthropic.models.beta.sessions.BetaManagedAgentsAgentParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockMultiagentRosterEntryParamsTest {

    @Test
    fun ofString() {
        val string = "string"

        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofString(string)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagentRosterEntryParams))
            .isEqualTo(mapOf("string" to Optional.of(string)))
    }

    @Test
    fun ofStringRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofString("string")

        val roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentRosterEntryParams),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntryParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams)
            .isEqualTo(betaManagedAgentsBedrockMultiagentRosterEntryParams)
    }

    @Test
    fun ofAgent() {
        val agent = BetaManagedAgentsAgentParams.builder().id("x").version(0).build()

        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofAgent(agent)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagentRosterEntryParams))
            .isEqualTo(mapOf("agent" to Optional.of(agent)))
    }

    @Test
    fun ofAgentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofAgent(
                BetaManagedAgentsAgentParams.builder().id("x").version(0).build()
            )

        val roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentRosterEntryParams),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntryParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams)
            .isEqualTo(betaManagedAgentsBedrockMultiagentRosterEntryParams)
    }

    @Test
    fun ofMultiagentSelf() {
        val multiagentSelf = BetaManagedAgentsMultiagentSelfParams.builder().build()

        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofMultiagentSelf(multiagentSelf)

        assertThat(presentVariants(betaManagedAgentsBedrockMultiagentRosterEntryParams))
            .isEqualTo(mapOf("multiagentSelf" to Optional.of(multiagentSelf)))
    }

    @Test
    fun ofMultiagentSelfRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            BetaManagedAgentsBedrockMultiagentRosterEntryParams.ofMultiagentSelf(
                BetaManagedAgentsMultiagentSelfParams.builder().build()
            )

        val roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMultiagentRosterEntryParams),
                jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntryParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMultiagentRosterEntryParams)
            .isEqualTo(betaManagedAgentsBedrockMultiagentRosterEntryParams)
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaManagedAgentsBedrockMultiagentRosterEntryParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockMultiagentRosterEntryParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMultiagentRosterEntryParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMultiagentRosterEntryParams:
            BetaManagedAgentsBedrockMultiagentRosterEntryParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "string" to betaManagedAgentsBedrockMultiagentRosterEntryParams.string(),
                "agent" to betaManagedAgentsBedrockMultiagentRosterEntryParams.agent(),
                "multiagentSelf" to
                    betaManagedAgentsBedrockMultiagentRosterEntryParams.multiagentSelf(),
            )
            .filterValues { it.isPresent }
}
