package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationDisabledReasonInvalidAddressTest {

    @Test
    fun create() {
        val telemetryDestinationDisabledReasonInvalidAddress =
            TelemetryDestinationDisabledReasonInvalidAddress.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReasonInvalidAddress =
            TelemetryDestinationDisabledReasonInvalidAddress.builder().build()

        val roundtrippedTelemetryDestinationDisabledReasonInvalidAddress =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReasonInvalidAddress),
                jacksonTypeRef<TelemetryDestinationDisabledReasonInvalidAddress>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReasonInvalidAddress)
            .isEqualTo(telemetryDestinationDisabledReasonInvalidAddress)
    }
}
