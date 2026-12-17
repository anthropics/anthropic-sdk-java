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

internal class BetaManagedAgentsMcpSkillsParamsTest {

    @Test
    fun ofEnabled() {
        val enabled =
            BetaManagedAgentsMcpSkillsEnabledParams.builder()
                .defaultConfig(
                    BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                        .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                        .build()
                )
                .build()

        val betaManagedAgentsMcpSkillsParams = BetaManagedAgentsMcpSkillsParams.ofEnabled(enabled)

        assertThat(presentVariants(betaManagedAgentsMcpSkillsParams))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsParams =
            BetaManagedAgentsMcpSkillsParams.ofEnabled(
                BetaManagedAgentsMcpSkillsEnabledParams.builder()
                    .defaultConfig(
                        BetaManagedAgentsMcpSkillsDefaultConfigParams.builder()
                            .permissionPolicy(BetaManagedAgentsAlwaysAllowPolicy.builder().build())
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillsParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsParams)
            .isEqualTo(betaManagedAgentsMcpSkillsParams)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaManagedAgentsMcpSkillsDisabledParams.builder().build()

        val betaManagedAgentsMcpSkillsParams = BetaManagedAgentsMcpSkillsParams.ofDisabled(disabled)

        assertThat(presentVariants(betaManagedAgentsMcpSkillsParams))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsMcpSkillsParams =
            BetaManagedAgentsMcpSkillsParams.ofDisabled(
                BetaManagedAgentsMcpSkillsDisabledParams.builder().build()
            )

        val roundtrippedBetaManagedAgentsMcpSkillsParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsMcpSkillsParams),
                jacksonTypeRef<BetaManagedAgentsMcpSkillsParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsMcpSkillsParams)
            .isEqualTo(betaManagedAgentsMcpSkillsParams)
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
        val betaManagedAgentsMcpSkillsParams =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsMcpSkillsParams>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsMcpSkillsParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsMcpSkillsParams: BetaManagedAgentsMcpSkillsParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaManagedAgentsMcpSkillsParams.enabled(),
                "disabled" to betaManagedAgentsMcpSkillsParams.disabled(),
            )
            .filterValues { it.isPresent }
}
