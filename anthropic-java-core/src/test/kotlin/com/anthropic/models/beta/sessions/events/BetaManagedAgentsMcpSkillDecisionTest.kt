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

internal class BetaManagedAgentsMcpSkillDecisionTest {

    @Test
    fun ofAllow() {
        val allow = BetaManagedAgentsMcpSkillDecisionAllow.builder().build()

        val betaManagedAgentsMcpSkillDecision = BetaManagedAgentsMcpSkillDecision.ofAllow(allow)

        assertThat(presentVariants(betaManagedAgentsMcpSkillDecision))
            .isEqualTo(mapOf("allow" to Optional.of(allow)))
    }

    @Test
    fun ofAllowRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecision =
            BetaManagedAgentsMcpSkillDecision.ofAllow(
                BetaManagedAgentsMcpSkillDecisionAllow.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillDecision =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecision),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecision>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecision)
            .isEqualTo(betaManagedAgentsMcpSkillDecision)
    }

    @Test
    fun ofDeny() {
        val deny = BetaManagedAgentsMcpSkillDecisionDeny.of("message")

        val betaManagedAgentsMcpSkillDecision = BetaManagedAgentsMcpSkillDecision.ofDeny(deny)

        assertThat(presentVariants(betaManagedAgentsMcpSkillDecision))
            .isEqualTo(mapOf("deny" to Optional.of(deny)))
    }

    @Test
    fun ofDenyRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillDecision =
            BetaManagedAgentsMcpSkillDecision.ofDeny(
                BetaManagedAgentsMcpSkillDecisionDeny.of("message")
            )

        val roundtrippedBetaManagedAgentsMcpSkillDecision =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillDecision),
                jacksonTypeRef<BetaManagedAgentsMcpSkillDecision>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillDecision)
            .isEqualTo(betaManagedAgentsMcpSkillDecision)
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
        val betaManagedAgentsMcpSkillDecision =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsMcpSkillDecision>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsMcpSkillDecision.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMcpSkillDecision: BetaManagedAgentsMcpSkillDecision
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "allow" to betaManagedAgentsMcpSkillDecision.allow(),
                "deny" to betaManagedAgentsMcpSkillDecision.deny(),
            )
            .filterValues { it.isPresent }
}
