package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationStateEnabledParamsTest {

    @Test
    fun create() {
        val telemetryDestinationStateEnabledParams =
            TelemetryDestinationStateEnabledParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateEnabledParams =
            TelemetryDestinationStateEnabledParams.builder().build()

        val roundtrippedTelemetryDestinationStateEnabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateEnabledParams),
                jacksonTypeRef<TelemetryDestinationStateEnabledParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateEnabledParams)
            .isEqualTo(telemetryDestinationStateEnabledParams)
    }
}
