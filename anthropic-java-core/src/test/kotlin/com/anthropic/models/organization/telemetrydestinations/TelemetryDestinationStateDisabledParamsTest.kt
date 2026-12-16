package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationStateDisabledParamsTest {

    @Test
    fun create() {
        val telemetryDestinationStateDisabledParams =
            TelemetryDestinationStateDisabledParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateDisabledParams =
            TelemetryDestinationStateDisabledParams.builder().build()

        val roundtrippedTelemetryDestinationStateDisabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateDisabledParams),
                jacksonTypeRef<TelemetryDestinationStateDisabledParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateDisabledParams)
            .isEqualTo(telemetryDestinationStateDisabledParams)
    }
}
