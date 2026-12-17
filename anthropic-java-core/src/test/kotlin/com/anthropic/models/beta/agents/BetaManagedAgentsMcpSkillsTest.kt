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

internal class BetaManagedAgentsMcpSkillsTest {

    @Test
    fun ofEnabled() {
        val enabled =
            BetaManagedAgentsMcpSkillsEnabled.of(
                BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                    .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                    .build()
            )

        val betaManagedAgentsMcpSkills = BetaManagedAgentsMcpSkills.ofEnabled(enabled)

        assertThat(presentVariants(betaManagedAgentsMcpSkills))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkills =
            BetaManagedAgentsMcpSkills.ofEnabled(
                BetaManagedAgentsMcpSkillsEnabled.of(
                    BetaManagedAgentsMcpSkillsDefaultConfig.builder()
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
            )

        val roundtrippedBetaManagedAgentsMcpSkills =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkills),
                jacksonTypeRef<BetaManagedAgentsMcpSkills>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkills).isEqualTo(betaManagedAgentsMcpSkills)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaManagedAgentsMcpSkillsDisabled.builder().build()

        val betaManagedAgentsMcpSkills = BetaManagedAgentsMcpSkills.ofDisabled(disabled)

        assertThat(presentVariants(betaManagedAgentsMcpSkills))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkills =
            BetaManagedAgentsMcpSkills.ofDisabled(
                BetaManagedAgentsMcpSkillsDisabled.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkills =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkills),
                jacksonTypeRef<BetaManagedAgentsMcpSkills>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkills).isEqualTo(betaManagedAgentsMcpSkills)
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
        val betaManagedAgentsMcpSkills =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsMcpSkills>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaManagedAgentsMcpSkills.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMcpSkills: BetaManagedAgentsMcpSkills
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaManagedAgentsMcpSkills.enabled(),
                "disabled" to betaManagedAgentsMcpSkills.disabled(),
            )
            .filterValues { it.isPresent }
}
