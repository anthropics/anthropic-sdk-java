package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationDisabledReasonRedirectTest {

    @Test
    fun create() {
        val telemetryDestinationDisabledReasonRedirect =
            TelemetryDestinationDisabledReasonRedirect.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationDisabledReasonRedirect =
            TelemetryDestinationDisabledReasonRedirect.builder().build()

        val roundtrippedTelemetryDestinationDisabledReasonRedirect =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationDisabledReasonRedirect),
                jacksonTypeRef<TelemetryDestinationDisabledReasonRedirect>(),
            )

        assertThat(roundtrippedTelemetryDestinationDisabledReasonRedirect)
            .isEqualTo(telemetryDestinationDisabledReasonRedirect)
    }
}
