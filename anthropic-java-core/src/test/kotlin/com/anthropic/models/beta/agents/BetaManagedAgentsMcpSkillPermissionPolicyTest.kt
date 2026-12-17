package com.anthropic.models.beta.agents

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

internal class BetaManagedAgentsMcpSkillPermissionPolicyTest {

    @Test
    fun ofAlwaysAllow() {
        val alwaysAllow = BetaManagedAgentsAlwaysAllowPolicy.builder().build()

        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(alwaysAllow)

        assertThat(presentVariants(betaManagedAgentsMcpSkillPermissionPolicy))
            .isEqualTo(mapOf("alwaysAllow" to Optional.of(alwaysAllow)))
    }

    @Test
    fun ofAlwaysAllowRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAlwaysAllow(
                BetaManagedAgentsAlwaysAllowPolicy.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillPermissionPolicy),
                jacksonTypeRef<BetaManagedAgentsMcpSkillPermissionPolicy>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy)
            .isEqualTo(betaManagedAgentsMcpSkillPermissionPolicy)
    }

    @Test
    fun ofAskOnce() {
        val askOnce = BetaManagedAgentsAskOncePolicy.builder().build()

        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAskOnce(askOnce)

        assertThat(presentVariants(betaManagedAgentsMcpSkillPermissionPolicy))
            .isEqualTo(mapOf("askOnce" to Optional.of(askOnce)))
    }

    @Test
    fun ofAskOnceRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAskOnce(
                BetaManagedAgentsAskOncePolicy.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillPermissionPolicy),
                jacksonTypeRef<BetaManagedAgentsMcpSkillPermissionPolicy>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy)
            .isEqualTo(betaManagedAgentsMcpSkillPermissionPolicy)
    }

    @Test
    fun ofAuto() {
        val auto = BetaManagedAgentsAutoPolicy.builder().build()

        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAuto(auto)

        assertThat(presentVariants(betaManagedAgentsMcpSkillPermissionPolicy))
            .isEqualTo(mapOf("auto" to Optional.of(auto)))
    }

    @Test
    fun ofAutoRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillPermissionPolicy =
            BetaManagedAgentsMcpSkillPermissionPolicy.ofAuto(
                BetaManagedAgentsAutoPolicy.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillPermissionPolicy),
                jacksonTypeRef<BetaManagedAgentsMcpSkillPermissionPolicy>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillPermissionPolicy)
            .isEqualTo(betaManagedAgentsMcpSkillPermissionPolicy)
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
        val betaManagedAgentsMcpSkillPermissionPolicy =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsMcpSkillPermissionPolicy>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsMcpSkillPermissionPolicy.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMcpSkillPermissionPolicy: BetaManagedAgentsMcpSkillPermissionPolicy
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "alwaysAllow" to betaManagedAgentsMcpSkillPermissionPolicy.alwaysAllow(),
                "askOnce" to betaManagedAgentsMcpSkillPermissionPolicy.askOnce(),
                "auto" to betaManagedAgentsMcpSkillPermissionPolicy.auto(),
            )
            .filterValues { it.isPresent }
}
