package com.anthropic.models.organization.telemetrydestinations.workspaces

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedTelemetryDestinationWorkspaceTest {

    @Test
    fun create() {
        val deletedTelemetryDestinationWorkspace =
            DeletedTelemetryDestinationWorkspace.builder()
                .telemetryDestinationId("telemetry_destination_id")
                .workspaceId("workspace_id")
                .build()

        assertThat(deletedTelemetryDestinationWorkspace.telemetryDestinationId())
            .isEqualTo("telemetry_destination_id")
        assertThat(deletedTelemetryDestinationWorkspace.workspaceId()).isEqualTo("workspace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedTelemetryDestinationWorkspace =
            DeletedTelemetryDestinationWorkspace.builder()
                .telemetryDestinationId("telemetry_destination_id")
                .workspaceId("workspace_id")
                .build()

        val roundtrippedDeletedTelemetryDestinationWorkspace =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedTelemetryDestinationWorkspace),
                jacksonTypeRef<DeletedTelemetryDestinationWorkspace>(),
            )

        assertThat(roundtrippedDeletedTelemetryDestinationWorkspace)
            .isEqualTo(deletedTelemetryDestinationWorkspace)
    }
}
