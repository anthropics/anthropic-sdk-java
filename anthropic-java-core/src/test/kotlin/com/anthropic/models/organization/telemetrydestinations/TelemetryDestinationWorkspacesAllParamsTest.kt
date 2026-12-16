package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesAllParamsTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesAllParams =
            TelemetryDestinationWorkspacesAllParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesAllParams =
            TelemetryDestinationWorkspacesAllParams.builder().build()

        val roundtrippedTelemetryDestinationWorkspacesAllParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesAllParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesAllParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesAllParams)
            .isEqualTo(telemetryDestinationWorkspacesAllParams)
    }
}
