package com.anthropic.models.organization.telemetrydestinations.workspaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspaceTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspace =
            TelemetryDestinationWorkspace.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .telemetryDestinationId("telemetry_destination_id")
                .workspaceId("workspace_id")
                .build()

        assertThat(telemetryDestinationWorkspace.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(telemetryDestinationWorkspace.telemetryDestinationId())
            .isEqualTo("telemetry_destination_id")
        assertThat(telemetryDestinationWorkspace.workspaceId()).isEqualTo("workspace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspace =
            TelemetryDestinationWorkspace.builder()
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .telemetryDestinationId("telemetry_destination_id")
                .workspaceId("workspace_id")
                .build()

        val roundtrippedTelemetryDestinationWorkspace =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspace),
                jacksonTypeRef<TelemetryDestinationWorkspace>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspace)
            .isEqualTo(telemetryDestinationWorkspace)
    }
}
