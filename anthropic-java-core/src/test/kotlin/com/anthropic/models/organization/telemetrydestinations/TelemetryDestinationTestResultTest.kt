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

internal class TelemetryDestinationTestResultTest {

    @Test
    fun ofSuccess() {
        val success = TelemetryDestinationTestSuccess.builder().build()

        val telemetryDestinationTestResult = TelemetryDestinationTestResult.ofSuccess(success)

        assertThat(presentVariants(telemetryDestinationTestResult))
            .isEqualTo(mapOf("success" to Optional.of(success)))
    }

    @Test
    fun ofSuccessRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTestResult =
            TelemetryDestinationTestResult.ofSuccess(
                TelemetryDestinationTestSuccess.builder().build()
            )

        val roundtrippedTelemetryDestinationTestResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTestResult),
                jacksonTypeRef<TelemetryDestinationTestResult>(),
            )

        assertThat(roundtrippedTelemetryDestinationTestResult)
            .isEqualTo(telemetryDestinationTestResult)
    }

    @Test
    fun ofFailure() {
        val failure = TelemetryDestinationTestFailure.of("HTTP error (status 403)")

        val telemetryDestinationTestResult = TelemetryDestinationTestResult.ofFailure(failure)

        assertThat(presentVariants(telemetryDestinationTestResult))
            .isEqualTo(mapOf("failure" to Optional.of(failure)))
    }

    @Test
    fun ofFailureRoundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTestResult =
            TelemetryDestinationTestResult.ofFailure(
                TelemetryDestinationTestFailure.of("HTTP error (status 403)")
            )

        val roundtrippedTelemetryDestinationTestResult =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTestResult),
                jacksonTypeRef<TelemetryDestinationTestResult>(),
            )

        assertThat(roundtrippedTelemetryDestinationTestResult)
            .isEqualTo(telemetryDestinationTestResult)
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
        val telemetryDestinationTestResult =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<TelemetryDestinationTestResult>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                telemetryDestinationTestResult.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        telemetryDestinationTestResult: TelemetryDestinationTestResult
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "success" to telemetryDestinationTestResult.success(),
                "failure" to telemetryDestinationTestResult.failure(),
            )
            .filterValues { it.isPresent }
}
