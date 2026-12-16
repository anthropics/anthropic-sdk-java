package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationUpdateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun pathParams() {
        val params =
            TelemetryDestinationUpdateParams.builder().destinationId("destination_id").build()

        assertThat(params._pathParam(0)).isEqualTo("destination_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.displayName()).contains("display_name")
        assertThat(body.endpointUrl()).contains("endpoint_url")
        assertThat(body.headers())
            .contains(
                TelemetryDestinationUpdateParams.DestinationHeaders.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
            )
        assertThat(body.state())
            .contains(
                TelemetryDestinationStateParams.ofEnabled(
                    TelemetryDestinationStateEnabledParams.builder().build()
                )
            )
        assertThat(body.traces())
            .contains(
                TelemetryDestinationTracesParams.builder()
                    .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                    .enabled(true)
                    .endpointUrl("endpoint_url")
                    .maxContentBytes(0)
                    .build()
            )
        assertThat(body.workspaces())
            .contains(
                TelemetryDestinationWorkspacesParams.ofAll(
                    TelemetryDestinationWorkspacesAllParams.builder().build()
                )
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TelemetryDestinationUpdateParams.builder().destinationId("destination_id").build()

        val body = params._body()
    }
}
