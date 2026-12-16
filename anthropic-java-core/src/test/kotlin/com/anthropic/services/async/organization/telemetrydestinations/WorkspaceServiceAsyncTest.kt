package com.anthropic.services.async.organization.telemetrydestinations

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.organization.telemetrydestinations.workspaces.WorkspaceAddParams
import com.anthropic.models.organization.telemetrydestinations.workspaces.WorkspaceRemoveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class WorkspaceServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val workspaceServiceAsync = client.organization().telemetryDestinations().workspaces()

        val pageFuture = workspaceServiceAsync.list("destination_id")

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun add() {
        val workspaceServiceAsync = client.organization().telemetryDestinations().workspaces()

        val telemetryDestinationWorkspaceFuture =
            workspaceServiceAsync.add(
                WorkspaceAddParams.builder()
                    .destinationId("destination_id")
                    .workspaceId("workspace_id")
                    .build()
            )

        val telemetryDestinationWorkspace = telemetryDestinationWorkspaceFuture.get()
        telemetryDestinationWorkspace.validate()
    }

    @Test
    fun remove() {
        val workspaceServiceAsync = client.organization().telemetryDestinations().workspaces()

        val deletedTelemetryDestinationWorkspaceFuture =
            workspaceServiceAsync.remove(
                WorkspaceRemoveParams.builder()
                    .destinationId("destination_id")
                    .workspaceId("workspace_id")
                    .build()
            )

        val deletedTelemetryDestinationWorkspace = deletedTelemetryDestinationWorkspaceFuture.get()
        deletedTelemetryDestinationWorkspace.validate()
    }
}
