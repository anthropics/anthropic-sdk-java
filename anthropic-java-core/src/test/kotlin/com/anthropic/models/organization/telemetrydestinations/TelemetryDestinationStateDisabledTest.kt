package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationStateDisabledTest {

    @Test
    fun create() {
        val telemetryDestinationStateDisabled =
            TelemetryDestinationStateDisabled.builder()
                .reason(TelemetryDestinationDisabledReasonCaller.builder().build())
                .build()

        assertThat(telemetryDestinationStateDisabled.reason())
            .isEqualTo(
                TelemetryDestinationDisabledReason.ofCaller(
                    TelemetryDestinationDisabledReasonCaller.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateDisabled =
            TelemetryDestinationStateDisabled.builder()
                .reason(TelemetryDestinationDisabledReasonCaller.builder().build())
                .build()

        val roundtrippedTelemetryDestinationStateDisabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateDisabled),
                jacksonTypeRef<TelemetryDestinationStateDisabled>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateDisabled)
            .isEqualTo(telemetryDestinationStateDisabled)
    }
}
