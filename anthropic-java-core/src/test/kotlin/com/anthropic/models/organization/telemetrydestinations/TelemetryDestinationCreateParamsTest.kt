package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.JsonValue
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationCreateParamsTest {

    @Test
    fun create() {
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
    }

    @Test
    fun body() {
        val params =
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

        val body = params._body()

        assertThat(body.endpointUrl()).isEqualTo("https://gateway.example.com")
        assertThat(body.workspaces())
            .isEqualTo(
                TelemetryDestinationWorkspacesParams.ofAll(
                    TelemetryDestinationWorkspacesAllParams.builder().build()
                )
            )
        assertThat(body.displayName()).contains("display_name")
        assertThat(body.headers())
            .contains(
                TelemetryDestinationCreateParams.DestinationHeaders.builder()
                    .putAdditionalProperty("foo", JsonValue.from("string"))
                    .build()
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
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            TelemetryDestinationCreateParams.builder()
                .endpointUrl("https://gateway.example.com")
                .workspaces(TelemetryDestinationWorkspacesAllParams.builder().build())
                .build()

        val body = params._body()

        assertThat(body.endpointUrl()).isEqualTo("https://gateway.example.com")
        assertThat(body.workspaces())
            .isEqualTo(
                TelemetryDestinationWorkspacesParams.ofAll(
                    TelemetryDestinationWorkspacesAllParams.builder().build()
                )
            )
    }
}
