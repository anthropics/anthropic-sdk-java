package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationStateEnabledTest {

    @Test
    fun create() {
        val telemetryDestinationStateEnabled = TelemetryDestinationStateEnabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationStateEnabled = TelemetryDestinationStateEnabled.builder().build()

        val roundtrippedTelemetryDestinationStateEnabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationStateEnabled),
                jacksonTypeRef<TelemetryDestinationStateEnabled>(),
            )

        assertThat(roundtrippedTelemetryDestinationStateEnabled)
            .isEqualTo(telemetryDestinationStateEnabled)
    }
}
