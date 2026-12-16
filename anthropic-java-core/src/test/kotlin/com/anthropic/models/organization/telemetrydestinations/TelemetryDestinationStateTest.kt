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

internal class TelemetryDestinationStateTest {

    @Test
    fun ofEnabled() {
        val enabled = TelemetryDestinationStateEnabled.builder().build()

        val telemetryDestinationState = TelemetryDestinationState.ofEnabled(enabled)

        assertThat(presentVariants(telemetryDestinationState))
            .isEqualTo(mapOf("enabled" to Optional.of(enabled)))
    }

    @Test
    fun ofEnabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationState =
            TelemetryDestinationState.ofEnabled(TelemetryDestinationStateEnabled.builder().build())

        val roundtrippedTelemetryDestinationState =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationState),
                jacksonTypeRef<TelemetryDestinationState>(),
            )

        assertThat(roundtrippedTelemetryDestinationState).isEqualTo(telemetryDestinationState)
    }

    @Test
    fun ofDisabled() {
        val disabled =
            TelemetryDestinationStateDisabled.builder()
                .reason(TelemetryDestinationDisabledReasonCaller.builder().build())
                .build()

        val telemetryDestinationState = TelemetryDestinationState.ofDisabled(disabled)

        assertThat(presentVariants(telemetryDestinationState))
            .isEqualTo(mapOf("disabled" to Optional.of(disabled)))
    }

    @Test
    fun ofDisabledRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationState =
            TelemetryDestinationState.ofDisabled(
                TelemetryDestinationStateDisabled.builder()
                    .reason(TelemetryDestinationDisabledReasonCaller.builder().build())
                    .build()
            )

        val roundtrippedTelemetryDestinationState =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationState),
                jacksonTypeRef<TelemetryDestinationState>(),
            )

        assertThat(roundtrippedTelemetryDestinationState).isEqualTo(telemetryDestinationState)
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
        val telemetryDestinationState =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<TelemetryDestinationState>())

        val e = assertThrows<AnthropicInvalidDataException> { telemetryDestinationState.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        telemetryDestinationState: TelemetryDestinationState
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "enabled" to telemetryDestinationState.enabled(),
                "disabled" to telemetryDestinationState.disabled(),
            )
            .filterValues { it.isPresent }
}
