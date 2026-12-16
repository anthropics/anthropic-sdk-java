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

internal class TelemetryDestinationDisabledReasonTest {

    @Test
    fun ofCaller() {
        val caller = TelemetryDestinationDisabledReasonCaller.builder().build()

        val telemetryDestinationDisabledReason = TelemetryDestinationDisabledReason.ofCaller(caller)

        assertThat(presentVariants(telemetryDestinationDisabledReason))
            .isEqualTo(mapOf("caller" to Optional.of(caller)))
    }

    @Test
    fun ofCallerRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofCaller(
                TelemetryDestinationDisabledReasonCaller.builder().build()
            )

        val roundtrippedTelemetryDestinationDisabledReason =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReason),
                jacksonTypeRef<TelemetryDestinationDisabledReason>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReason)
            .isEqualTo(telemetryDestinationDisabledReason)
    }

    @Test
    fun ofSustainedFailure() {
        val sustainedFailure = TelemetryDestinationDisabledReasonSustainedFailure.builder().build()

        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofSustainedFailure(sustainedFailure)

        assertThat(presentVariants(telemetryDestinationDisabledReason))
            .isEqualTo(mapOf("sustainedFailure" to Optional.of(sustainedFailure)))
    }

    @Test
    fun ofSustainedFailureRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofSustainedFailure(
                TelemetryDestinationDisabledReasonSustainedFailure.builder().build()
            )

        val roundtrippedTelemetryDestinationDisabledReason =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReason),
                jacksonTypeRef<TelemetryDestinationDisabledReason>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReason)
            .isEqualTo(telemetryDestinationDisabledReason)
    }

    @Test
    fun ofInvalidAddress() {
        val invalidAddress = TelemetryDestinationDisabledReasonInvalidAddress.builder().build()

        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofInvalidAddress(invalidAddress)

        assertThat(presentVariants(telemetryDestinationDisabledReason))
            .isEqualTo(mapOf("invalidAddress" to Optional.of(invalidAddress)))
    }

    @Test
    fun ofInvalidAddressRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofInvalidAddress(
                TelemetryDestinationDisabledReasonInvalidAddress.builder().build()
            )

        val roundtrippedTelemetryDestinationDisabledReason =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReason),
                jacksonTypeRef<TelemetryDestinationDisabledReason>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReason)
            .isEqualTo(telemetryDestinationDisabledReason)
    }

    @Test
    fun ofRedirect() {
        val redirect = TelemetryDestinationDisabledReasonRedirect.builder().build()

        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofRedirect(redirect)

        assertThat(presentVariants(telemetryDestinationDisabledReason))
            .isEqualTo(mapOf("redirect" to Optional.of(redirect)))
    }

    @Test
    fun ofRedirectRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReason =
            TelemetryDestinationDisabledReason.ofRedirect(
                TelemetryDestinationDisabledReasonRedirect.builder().build()
            )

        val roundtrippedTelemetryDestinationDisabledReason =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReason),
                jacksonTypeRef<TelemetryDestinationDisabledReason>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReason)
            .isEqualTo(telemetryDestinationDisabledReason)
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
        val telemetryDestinationDisabledReason =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<TelemetryDestinationDisabledReason>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationDisabledReason.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        telemetryDestinationDisabledReason: TelemetryDestinationDisabledReason
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "caller" to telemetryDestinationDisabledReason.caller(),
                "sustainedFailure" to telemetryDestinationDisabledReason.sustainedFailure(),
                "invalidAddress" to telemetryDestinationDisabledReason.invalidAddress(),
                "redirect" to telemetryDestinationDisabledReason.redirect(),
            )
            .filterValues { it.isPresent }
}
