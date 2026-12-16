package com.anthropic.models.organization.telemetrydestinations

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class TelemetryDestinationRetrieveParamsTest {

    @Test
    fun create() {
        TelemetryDestinationRetrieveParams.builder().destinationId("destination_id").build()
    }

    @Test
    fun pathParams() {
        val params =
            TelemetryDestinationRetrieveParams.builder().destinationId("destination_id").build()

        assertThat(params._pathParam(0)).isEqualTo("destination_id")
        // out-of-bound path param
        assertThat(params._pathParam(1)).isEqualTo("")
    }
}
