package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesAllTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesAll = TelemetryDestinationWorkspacesAll.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesAll = TelemetryDestinationWorkspacesAll.builder().build()

        val roundtrippedTelemetryDestinationWorkspacesAll =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesAll),
                jacksonTypeRef<TelemetryDestinationWorkspacesAll>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesAll)
            .isEqualTo(telemetryDestinationWorkspacesAll)
    }
}
