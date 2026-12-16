package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesIncludeParamsTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesIncludeParams =
            TelemetryDestinationWorkspacesIncludeParams.builder().addWorkspaceId("string").build()

        assertThat(telemetryDestinationWorkspacesIncludeParams.workspaceIds().getOrNull())
            .containsExactly("string")
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseTelemetryDestinationWorkspacesIncludeParams =
            TelemetryDestinationWorkspacesIncludeParams.builder().build()

        val telemetryDestinationWorkspacesIncludeParams =
            baseTelemetryDestinationWorkspacesIncludeParams
                .toBuilder()
                .addWorkspaceId("string")
                .build()

        assertThat(telemetryDestinationWorkspacesIncludeParams.workspaceIds().getOrNull())
            .containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesIncludeParams =
            TelemetryDestinationWorkspacesIncludeParams.builder().addWorkspaceId("string").build()

        val roundtrippedTelemetryDestinationWorkspacesIncludeParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesIncludeParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesIncludeParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesIncludeParams)
            .isEqualTo(telemetryDestinationWorkspacesIncludeParams)
    }
}
