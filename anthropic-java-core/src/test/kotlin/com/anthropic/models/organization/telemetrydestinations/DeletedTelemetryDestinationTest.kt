package com.anthropic.models.organization.telemetrydestinations

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedTelemetryDestinationTest {

    @Test
    fun create() {
        val deletedTelemetryDestination = DeletedTelemetryDestination.of("telemetry_destination_id")

        assertThat(deletedTelemetryDestination.telemetryDestinationId())
            .isEqualTo("telemetry_destination_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedTelemetryDestination = DeletedTelemetryDestination.of("telemetry_destination_id")

        val roundtrippedDeletedTelemetryDestination =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedTelemetryDestination),
                jacksonTypeRef<DeletedTelemetryDestination>(),
            )

        assertThat(roundtrippedDeletedTelemetryDestination).isEqualTo(deletedTelemetryDestination)
    }
}
