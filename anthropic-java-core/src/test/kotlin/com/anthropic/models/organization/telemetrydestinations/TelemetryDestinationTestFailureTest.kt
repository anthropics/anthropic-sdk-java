package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTestFailureTest {

    @Test
    fun create() {
        val telemetryDestinationTestFailure =
            TelemetryDestinationTestFailure.of("HTTP error (status 403)")

        assertThat(telemetryDestinationTestFailure.error()).isEqualTo("HTTP error (status 403)")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTestFailure =
            TelemetryDestinationTestFailure.of("HTTP error (status 403)")

        val roundtrippedTelemetryDestinationTestFailure =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTestFailure),
                jacksonTypeRef<TelemetryDestinationTestFailure>(),
            )

        assertThat(roundtrippedTelemetryDestinationTestFailure)
            .isEqualTo(telemetryDestinationTestFailure)
    }
}
