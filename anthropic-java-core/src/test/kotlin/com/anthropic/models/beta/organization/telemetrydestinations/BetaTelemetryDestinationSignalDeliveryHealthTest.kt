package com.anthropic.models.beta.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaTelemetryDestinationSignalDeliveryHealthTest {

    @Test
    fun create() {
        val betaTelemetryDestinationSignalDeliveryHealth =
            BetaTelemetryDestinationSignalDeliveryHealth.builder()
                .lastError("last_error")
                .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(betaTelemetryDestinationSignalDeliveryHealth.lastError()).contains("last_error")
        assertThat(betaTelemetryDestinationSignalDeliveryHealth.lastErrorAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaTelemetryDestinationSignalDeliveryHealth.lastSuccessAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaTelemetryDestinationSignalDeliveryHealth =
            BetaTelemetryDestinationSignalDeliveryHealth.builder()
                .lastError("last_error")
                .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBetaTelemetryDestinationSignalDeliveryHealth =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaTelemetryDestinationSignalDeliveryHealth),
                jacksonTypeRef<BetaTelemetryDestinationSignalDeliveryHealth>(),
            )

        assertThat(roundtrippedBetaTelemetryDestinationSignalDeliveryHealth)
            .isEqualTo(betaTelemetryDestinationSignalDeliveryHealth)
    }
}
