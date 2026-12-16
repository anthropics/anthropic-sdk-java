package com.anthropic.services.async.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.core.JsonValue
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationContentMode
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationCreateParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationStateEnabledParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationTracesParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationUpdateParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationWorkspacesAllParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TelemetryDestinationServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val telemetryDestinationFuture =
            telemetryDestinationServiceAsync.create(
                TelemetryDestinationCreateParams.builder()
                    .endpointUrl("https://gateway.example.com")
                    .workspaces(TelemetryDestinationWorkspacesAllParams.builder().build())
                    .displayName("display_name")
                    .headers(
                        TelemetryDestinationCreateParams.DestinationHeaders.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .traces(
                        TelemetryDestinationTracesParams.builder()
                            .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                            .enabled(true)
                            .endpointUrl("endpoint_url")
                            .maxContentBytes(0)
                            .build()
                    )
                    .build()
            )

        val telemetryDestination = telemetryDestinationFuture.get()
        telemetryDestination.validate()
    }

    @Test
    fun retrieve() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val telemetryDestinationFuture = telemetryDestinationServiceAsync.retrieve("destination_id")

        val telemetryDestination = telemetryDestinationFuture.get()
        telemetryDestination.validate()
    }

    @Test
    fun update() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val telemetryDestinationFuture =
            telemetryDestinationServiceAsync.update(
                TelemetryDestinationUpdateParams.builder()
                    .destinationId("destination_id")
                    .displayName("display_name")
                    .endpointUrl("endpoint_url")
                    .headers(
                        TelemetryDestinationUpdateParams.DestinationHeaders.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .state(TelemetryDestinationStateEnabledParams.builder().build())
                    .traces(
                        TelemetryDestinationTracesParams.builder()
                            .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                            .enabled(true)
                            .endpointUrl("endpoint_url")
                            .maxContentBytes(0)
                            .build()
                    )
                    .workspaces(TelemetryDestinationWorkspacesAllParams.builder().build())
                    .build()
            )

        val telemetryDestination = telemetryDestinationFuture.get()
        telemetryDestination.validate()
    }

    @Test
    fun list() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val pageFuture = telemetryDestinationServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val deletedTelemetryDestinationFuture =
            telemetryDestinationServiceAsync.delete("destination_id")

        val deletedTelemetryDestination = deletedTelemetryDestinationFuture.get()
        deletedTelemetryDestination.validate()
    }

    @Test
    fun test() {
        val telemetryDestinationServiceAsync = client.organization().telemetryDestinations()

        val telemetryDestinationTestResponseFuture =
            telemetryDestinationServiceAsync.test("destination_id")

        val telemetryDestinationTestResponse = telemetryDestinationTestResponseFuture.get()
        telemetryDestinationTestResponse.validate()
    }
}
