package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationWorkspacesExcludeParamsTest {

    @Test
    fun create() {
        val telemetryDestinationWorkspacesExcludeParams =
            TelemetryDestinationWorkspacesExcludeParams.builder().addWorkspaceId("string").build()

        assertThat(telemetryDestinationWorkspacesExcludeParams.workspaceIds().getOrNull())
            .containsExactly("string")
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseTelemetryDestinationWorkspacesExcludeParams =
            TelemetryDestinationWorkspacesExcludeParams.builder().build()

        val telemetryDestinationWorkspacesExcludeParams =
            baseTelemetryDestinationWorkspacesExcludeParams
                .toBuilder()
                .addWorkspaceId("string")
                .build()

        assertThat(telemetryDestinationWorkspacesExcludeParams.workspaceIds().getOrNull())
            .containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestinationWorkspacesExcludeParams =
            TelemetryDestinationWorkspacesExcludeParams.builder().addWorkspaceId("string").build()

        val roundtrippedTelemetryDestinationWorkspacesExcludeParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestinationWorkspacesExcludeParams),
                jacksonTypeRef<TelemetryDestinationWorkspacesExcludeParams>(),
            )

        assertThat(roundtrippedTelemetryDestinationWorkspacesExcludeParams)
            .isEqualTo(telemetryDestinationWorkspacesExcludeParams)
    }
}
