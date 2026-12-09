package com.anthropic.models.beta.sessions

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

internal class BetaManagedAgentsSessionAsyncToolsParamsTest {

    @Test
    fun ofEnabled() {
        val enabled = BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build()

        val betaManagedAgentsSessionAsyncToolsParams =
            BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(enabled)

        assertThat(presentVariants(betaManagedAgentsSessionAsyncToolsParams))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsParams =
            BetaManagedAgentsSessionAsyncToolsParams.ofEnabled(
                BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build()
            )

        val roundtrippedBetaManagedAgentsSessionAsyncToolsParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsParams),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsParams)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsParams)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaManagedAgentsSessionAsyncToolsDisabledParams.builder().build()

        val betaManagedAgentsSessionAsyncToolsParams =
            BetaManagedAgentsSessionAsyncToolsParams.ofDisabled(disabled)

        assertThat(presentVariants(betaManagedAgentsSessionAsyncToolsParams))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsParams =
            BetaManagedAgentsSessionAsyncToolsParams.ofDisabled(
                BetaManagedAgentsSessionAsyncToolsDisabledParams.builder().build()
            )

        val roundtrippedBetaManagedAgentsSessionAsyncToolsParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsParams),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsParams)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsParams)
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
        val betaManagedAgentsSessionAsyncToolsParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsSessionAsyncToolsParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsSessionAsyncToolsParams: BetaManagedAgentsSessionAsyncToolsParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaManagedAgentsSessionAsyncToolsParams.enabled(),
                "disabled" to betaManagedAgentsSessionAsyncToolsParams.disabled(),
            )
            .filterValues { it.isPresent }
}
