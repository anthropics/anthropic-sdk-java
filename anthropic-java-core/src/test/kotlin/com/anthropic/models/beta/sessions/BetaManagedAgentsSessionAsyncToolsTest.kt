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

internal class BetaManagedAgentsSessionAsyncToolsTest {

    @Test
    fun ofEnabled() {
        val enabled = BetaManagedAgentsSessionAsyncToolsEnabled.builder().build()

        val betaManagedAgentsSessionAsyncTools =
            BetaManagedAgentsSessionAsyncTools.ofEnabled(enabled)

        assertThat(presentVariants(betaManagedAgentsSessionAsyncTools))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncTools =
            BetaManagedAgentsSessionAsyncTools.ofEnabled(
                BetaManagedAgentsSessionAsyncToolsEnabled.builder().build()
            )

        val roundtrippedBetaManagedAgentsSessionAsyncTools =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncTools),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncTools>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncTools)
            .isEqualTo(betaManagedAgentsSessionAsyncTools)
    }

    @Test
    fun ofDisabled() {
        val disabled = BetaManagedAgentsSessionAsyncToolsDisabled.builder().build()

        val betaManagedAgentsSessionAsyncTools =
            BetaManagedAgentsSessionAsyncTools.ofDisabled(disabled)

        assertThat(presentVariants(betaManagedAgentsSessionAsyncTools))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncTools =
            BetaManagedAgentsSessionAsyncTools.ofDisabled(
                BetaManagedAgentsSessionAsyncToolsDisabled.builder().build()
            )

        val roundtrippedBetaManagedAgentsSessionAsyncTools =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncTools),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncTools>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncTools)
            .isEqualTo(betaManagedAgentsSessionAsyncTools)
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
        val betaManagedAgentsSessionAsyncTools =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsSessionAsyncTools>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsSessionAsyncTools.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsSessionAsyncTools: BetaManagedAgentsSessionAsyncTools
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to betaManagedAgentsSessionAsyncTools.enabled(),
                "disabled" to betaManagedAgentsSessionAsyncTools.disabled(),
            )
            .filterValues { it.isPresent }
}
