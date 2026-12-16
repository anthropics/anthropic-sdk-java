package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTestSuccessTest {

    @Test
    fun create() {
        val telemetryDestinationTestSuccess = TelemetryDestinationTestSuccess.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationTestSuccess = TelemetryDestinationTestSuccess.builder().build()

        val roundtrippedTelemetryDestinationTestSuccess =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationTestSuccess),
                jacksonTypeRef<TelemetryDestinationTestSuccess>(),
            )

        assertThat(roundtrippedTelemetryDestinationTestSuccess)
            .isEqualTo(telemetryDestinationTestSuccess)
    }
}
