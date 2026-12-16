package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesExcludeTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesExclude =
            TelemetryDestinationWorkspacesExclude.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesExclude =
            TelemetryDestinationWorkspacesExclude.builder().build()

        val roundtrippedTelemetryDestinationWorkspacesExclude =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesExclude),
                jacksonTypeRef<TelemetryDestinationWorkspacesExclude>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesExclude)
            .isEqualTo(telemetryDestinationWorkspacesExclude)
    }
}
