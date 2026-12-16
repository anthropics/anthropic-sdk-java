package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationSignalDeliveryHealthTest {

    @Test
    fun create() {
        val telemetryDestinationSignalDeliveryHealth =
            TelemetryDestinationSignalDeliveryHealth.builder()
                .lastError("last_error")
                .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(telemetryDestinationSignalDeliveryHealth.lastError()).contains("last_error")
        assertThat(telemetryDestinationSignalDeliveryHealth.lastErrorAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(telemetryDestinationSignalDeliveryHealth.lastSuccessAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationSignalDeliveryHealth =
            TelemetryDestinationSignalDeliveryHealth.builder()
                .lastError("last_error")
                .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedTelemetryDestinationSignalDeliveryHealth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationSignalDeliveryHealth),
                jacksonTypeRef<TelemetryDestinationSignalDeliveryHealth>(),
            )

        assertThat(roundtrippedTelemetryDestinationSignalDeliveryHealth)
            .isEqualTo(telemetryDestinationSignalDeliveryHealth)
    }
}
