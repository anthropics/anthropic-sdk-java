package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTracesTest {

    @Test
    fun create() {
        val telemetryDestinationTraces =
            TelemetryDestinationTraces.builder()
                .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                .enabled(true)
                .endpointUrl("endpoint_url")
                .maxContentBytes(0)
                .build()

        assertThat(telemetryDestinationTraces.contentMode())
            .isEqualTo(TelemetryDestinationContentMode.METADATA_ONLY)
        assertThat(telemetryDestinationTraces.enabled()).isEqualTo(true)
        assertThat(telemetryDestinationTraces.endpointUrl()).contains("endpoint_url")
        assertThat(telemetryDestinationTraces.maxContentBytes()).contains(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTraces =
            TelemetryDestinationTraces.builder()
                .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                .enabled(true)
                .endpointUrl("endpoint_url")
                .maxContentBytes(0)
                .build()

        val roundtrippedTelemetryDestinationTraces =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTraces),
                jacksonTypeRef<TelemetryDestinationTraces>(),
            )

        assertThat(roundtrippedTelemetryDestinationTraces).isEqualTo(telemetryDestinationTraces)
    }
}
