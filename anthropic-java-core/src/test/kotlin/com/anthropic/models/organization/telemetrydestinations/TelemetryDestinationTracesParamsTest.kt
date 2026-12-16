package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTracesParamsTest {

    @Test
    fun create() {
        val telemetryDestinationTracesParams =
            TelemetryDestinationTracesParams.builder()
                .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                .enabled(true)
                .endpointUrl("endpoint_url")
                .maxContentBytes(0)
                .build()

        assertThat(telemetryDestinationTracesParams.contentMode())
            .contains(TelemetryDestinationContentMode.METADATA_ONLY)
        assertThat(telemetryDestinationTracesParams.enabled()).contains(true)
        assertThat(telemetryDestinationTracesParams.endpointUrl()).contains("endpoint_url")
        assertThat(telemetryDestinationTracesParams.maxContentBytes()).contains(0)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTracesParams =
            TelemetryDestinationTracesParams.builder()
                .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                .enabled(true)
                .endpointUrl("endpoint_url")
                .maxContentBytes(0)
                .build()

        val roundtrippedTelemetryDestinationTracesParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTracesParams),
                jacksonTypeRef<TelemetryDestinationTracesParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationTracesParams)
            .isEqualTo(telemetryDestinationTracesParams)
    }
}
