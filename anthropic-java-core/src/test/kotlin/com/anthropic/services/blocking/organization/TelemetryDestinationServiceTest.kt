package com.anthropic.services.blocking.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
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
internal class TelemetryDestinationServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val telemetryDestination =
            telemetryDestinationService.create(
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

        telemetryDestination.validate()
    }

    @Test
    fun retrieve() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val telemetryDestination = telemetryDestinationService.retrieve("destination_id")

        telemetryDestination.validate()
    }

    @Test
    fun update() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val telemetryDestination =
            telemetryDestinationService.update(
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

        telemetryDestination.validate()
    }

    @Test
    fun list() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val page = telemetryDestinationService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val deletedTelemetryDestination = telemetryDestinationService.delete("destination_id")

        deletedTelemetryDestination.validate()
    }

    @Test
    fun test() {
        val telemetryDestinationService = client.organization().telemetryDestinations()

        val telemetryDestinationTestResponse = telemetryDestinationService.test("destination_id")

        telemetryDestinationTestResponse.validate()
    }
}
