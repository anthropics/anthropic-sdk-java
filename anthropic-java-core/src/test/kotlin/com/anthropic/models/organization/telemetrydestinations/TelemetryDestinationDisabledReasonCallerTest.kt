package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationDisabledReasonCallerTest {

    @Test
    fun create() {
        val telemetryDestinationDisabledReasonCaller =
            TelemetryDestinationDisabledReasonCaller.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReasonCaller =
            TelemetryDestinationDisabledReasonCaller.builder().build()

        val roundtrippedTelemetryDestinationDisabledReasonCaller =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReasonCaller),
                jacksonTypeRef<TelemetryDestinationDisabledReasonCaller>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReasonCaller)
            .isEqualTo(telemetryDestinationDisabledReasonCaller)
    }
}
