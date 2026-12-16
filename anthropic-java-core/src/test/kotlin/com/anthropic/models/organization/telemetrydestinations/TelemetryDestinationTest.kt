package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationTest {

    @Test
    fun create() {
        val telemetryDestination =
            TelemetryDestination.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .deliveryHealth(
                    TelemetryDestinationDeliveryHealth.of(
                        TelemetryDestinationSignalDeliveryHealth.builder()
                            .lastError("last_error")
                            .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                )
                .displayName("display_name")
                .endpointUrl("endpoint_url")
                .addHeaderName("string")
                .state(TelemetryDestinationStateEnabled.builder().build())
                .traces(
                    TelemetryDestinationTraces.builder()
                        .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                        .enabled(true)
                        .endpointUrl("endpoint_url")
                        .maxContentBytes(0)
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .workspaces(TelemetryDestinationWorkspacesAll.builder().build())
                .build()

        assertThat(telemetryDestination.id()).isEqualTo("id")
        assertThat(telemetryDestination.createdAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(telemetryDestination.deliveryHealth())
            .isEqualTo(
                TelemetryDestinationDeliveryHealth.of(
                    TelemetryDestinationSignalDeliveryHealth.builder()
                        .lastError("last_error")
                        .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                        .build()
                )
            )
        assertThat(telemetryDestination.displayName()).contains("display_name")
        assertThat(telemetryDestination.endpointUrl()).isEqualTo("endpoint_url")
        assertThat(telemetryDestination.headerNames()).containsExactly("string")
        assertThat(telemetryDestination.state())
            .isEqualTo(
                TelemetryDestinationState.ofEnabled(
                    TelemetryDestinationStateEnabled.builder().build()
                )
            )
        assertThat(telemetryDestination.traces())
            .isEqualTo(
                TelemetryDestinationTraces.builder()
                    .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                    .enabled(true)
                    .endpointUrl("endpoint_url")
                    .maxContentBytes(0)
                    .build()
            )
        assertThat(telemetryDestination.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(telemetryDestination.workspaces())
            .isEqualTo(
                TelemetryDestinationWorkspaces.ofAll(
                    TelemetryDestinationWorkspacesAll.builder().build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val telemetryDestination =
            TelemetryDestination.builder()
                .id("id")
                .createdAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .deliveryHealth(
                    TelemetryDestinationDeliveryHealth.of(
                        TelemetryDestinationSignalDeliveryHealth.builder()
                            .lastError("last_error")
                            .lastErrorAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .lastSuccessAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                )
                .displayName("display_name")
                .endpointUrl("endpoint_url")
                .addHeaderName("string")
                .state(TelemetryDestinationStateEnabled.builder().build())
                .traces(
                    TelemetryDestinationTraces.builder()
                        .contentMode(TelemetryDestinationContentMode.METADATA_ONLY)
                        .enabled(true)
                        .endpointUrl("endpoint_url")
                        .maxContentBytes(0)
                        .build()
                )
                .updatedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .workspaces(TelemetryDestinationWorkspacesAll.builder().build())
                .build()

        val roundtrippedTelemetryDestination =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(telemetryDestination),
                jacksonTypeRef<TelemetryDestination>(),
            )

        assertThat(roundtrippedTelemetryDestination).isEqualTo(telemetryDestination)
    }
}
