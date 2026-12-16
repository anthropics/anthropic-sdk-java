package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationDeliveryHealthTest {

    @Test
    fun create() {
        val telemetryDestinationDeliveryHealth =
            TelemetryDestinationDeliveryHealth.of(
                TelemetryDestinationSignalDeliveryHealth.builder()
                    .lastError("last_error")
                    .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        assertThat(telemetryDestinationDeliveryHealth.traces())
            .isEqualTo(
                TelemetryDestinationSignalDeliveryHealth.builder()
                    .lastError("last_error")
                    .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDeliveryHealth =
            TelemetryDestinationDeliveryHealth.of(
                TelemetryDestinationSignalDeliveryHealth.builder()
                    .lastError("last_error")
                    .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .build()
            )

        val roundtrippedTelemetryDestinationDeliveryHealth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDeliveryHealth),
                jacksonTypeRef<TelemetryDestinationDeliveryHealth>(),
            )

        assertThat(roundtrippedTelemetryDestinationDeliveryHealth)
            .isEqualTo(telemetryDestinationDeliveryHealth)
    }
}
