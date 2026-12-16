package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesIncludeTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesInclude =
            TelemetryDestinationWorkspacesInclude.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesInclude =
            TelemetryDestinationWorkspacesInclude.builder().build()

        val roundtrippedTelemetryDestinationWorkspacesInclude =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesInclude),
                jacksonTypeRef<TelemetryDestinationWorkspacesInclude>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesInclude)
            .isEqualTo(telemetryDestinationWorkspacesInclude)
    }
}
