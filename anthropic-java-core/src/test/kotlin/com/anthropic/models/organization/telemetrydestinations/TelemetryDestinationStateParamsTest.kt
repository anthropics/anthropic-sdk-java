package com.anthropic.models.organization.telemetrydestinations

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

internal class TelemetryDestinationStateParamsTest {

    @Test
    fun ofEnabled() {
        val enabled = TelemetryDestinationStateEnabledParams.builder().build()

        val telemetryDestinationStateParams = TelemetryDestinationStateParams.ofEnabled(enabled)

        assertThat(presentVariants(telemetryDestinationStateParams))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateParams =
            TelemetryDestinationStateParams.ofEnabled(
                TelemetryDestinationStateEnabledParams.builder().build()
            )

        val roundtrippedTelemetryDestinationStateParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateParams),
                jacksonTypeRef<TelemetryDestinationStateParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateParams)
            .isEqualTo(telemetryDestinationStateParams)
    }

    @Test
    fun ofDisabled() {
        val disabled = TelemetryDestinationStateDisabledParams.builder().build()

        val telemetryDestinationStateParams = TelemetryDestinationStateParams.ofDisabled(disabled)

        assertThat(presentVariants(telemetryDestinationStateParams))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateParams =
            TelemetryDestinationStateParams.ofDisabled(
                TelemetryDestinationStateDisabledParams.builder().build()
            )

        val roundtrippedTelemetryDestinationStateParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateParams),
                jacksonTypeRef<TelemetryDestinationStateParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateParams)
            .isEqualTo(telemetryDestinationStateParams)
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
        val telemetryDestinationStateParams =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<TelemetryDestinationStateParams>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationStateParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        telemetryDestinationStateParams: TelemetryDestinationStateParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to telemetryDestinationStateParams.enabled(),
                "disabled" to telemetryDestinationStateParams.disabled(),
            )
            .filterValues { it.isPresent }
}
