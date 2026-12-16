package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTestResponseTest {

    @Test
    fun create() {
        val telemetryDestinationTestResponse =
            TelemetryDestinationTestResponse.builder()
                .result(TelemetryDestinationTestSuccess.builder().build())
                .build()

        assertThat(telemetryDestinationTestResponse.result())
            .isEqualTo(
                TelemetryDestinationTestResult.ofSuccess(
                    TelemetryDestinationTestSuccess.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTestResponse =
            TelemetryDestinationTestResponse.builder()
                .result(TelemetryDestinationTestSuccess.builder().build())
                .build()

        val roundtrippedTelemetryDestinationTestResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTestResponse),
                jacksonTypeRef<TelemetryDestinationTestResponse>(),
            )

        assertThat(roundtrippedTelemetryDestinationTestResponse)
            .isEqualTo(telemetryDestinationTestResponse)
    }
}
