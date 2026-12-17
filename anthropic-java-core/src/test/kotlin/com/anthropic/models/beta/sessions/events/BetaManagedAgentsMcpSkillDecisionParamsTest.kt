package com.anthropic.models.beta.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsMcpSkillDecisionParamsTest {

    @Test
    fun ofAllow() {
        val allow = BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build()

        val betaManagedAgentsMcpSkillDecisionParams =
            BetaManagedAgentsMcpSkillDecisionParams.ofAllow(allow)

        assertThat(presentVariants(betaManagedAgentsMcpSkillDecisionParams))
            .isEqualTo(mapOf("allow" to Optional.of(allow)))
    }

    @Test
    fun ofAllowRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionParams =
            BetaManagedAgentsMcpSkillDecisionParams.ofAllow(
                BetaManagedAgentsMcpSkillDecisionAllowParams.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillDecisionParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionParams)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionParams)
    }

    @Test
    fun ofDeny() {
        val deny = BetaManagedAgentsMcpSkillDecisionDenyParams.builder().message("message").build()

        val betaManagedAgentsMcpSkillDecisionParams =
            BetaManagedAgentsMcpSkillDecisionParams.ofDeny(deny)

        assertThat(presentVariants(betaManagedAgentsMcpSkillDecisionParams))
            .isEqualTo(mapOf("deny" to Optional.of(deny)))
    }

    @Test
    fun ofDenyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecisionParams =
            BetaManagedAgentsMcpSkillDecisionParams.ofDeny(
                BetaManagedAgentsMcpSkillDecisionDenyParams.builder().message("message").build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillDecisionParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecisionParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecisionParams)
            .isEqualTo(betaManagedAgentsMcpSkillDecisionParams)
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
        val betaManagedAgentsMcpSkillDecisionParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsMcpSkillDecisionParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsMcpSkillDecisionParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMcpSkillDecisionParams: BetaManagedAgentsMcpSkillDecisionParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "allow" to betaManagedAgentsMcpSkillDecisionParams.allow(),
                "deny" to betaManagedAgentsMcpSkillDecisionParams.deny(),
            )
            .filterValues { it.isPresent }
}
