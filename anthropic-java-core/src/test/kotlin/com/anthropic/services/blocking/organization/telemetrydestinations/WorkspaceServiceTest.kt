package com.anthropic.services.blocking.organization.telemetrydestinations

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.organization.telemetrydestinations.workspaces.WorkspaceAddParams
import com.anthropic.models.organization.telemetrydestinations.workspaces.WorkspaceRemoveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class WorkspaceServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val workspaceService = client.organization().telemetryDestinations().workspaces()

        val page = workspaceService.list("destination_id")

        page.response().validate()
    }

    @Test
    fun add() {
        val workspaceService = client.organization().telemetryDestinations().workspaces()

        val telemetryDestinationWorkspace =
            workspaceService.add(
                WorkspaceAddParams.builder()
                    .destinationId("destination_id")
                    .workspaceId("workspace_id")
                    .build()
            )

        telemetryDestinationWorkspace.validate()
    }

    @Test
    fun remove() {
        val workspaceService = client.organization().telemetryDestinations().workspaces()

        val deletedTelemetryDestinationWorkspace =
            workspaceService.remove(
                WorkspaceRemoveParams.builder()
                    .destinationId("destination_id")
                    .workspaceId("workspace_id")
                    .build()
            )

        deletedTelemetryDestinationWorkspace.validate()
    }
}
