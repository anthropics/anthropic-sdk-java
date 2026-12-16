package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationDisabledReasonSustainedFailureTest {

    @Test
    fun create() {
        val telemetryDestinationDisabledReasonSustainedFailure =
            TelemetryDestinationDisabledReasonSustainedFailure.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReasonSustainedFailure =
            TelemetryDestinationDisabledReasonSustainedFailure.builder().build()

        val roundtrippedTelemetryDestinationDisabledReasonSustainedFailure =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReasonSustainedFailure),
                jacksonTypeRef<TelemetryDestinationDisabledReasonSustainedFailure>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReasonSustainedFailure)
            .isEqualTo(telemetryDestinationDisabledReasonSustainedFailure)
    }
}
