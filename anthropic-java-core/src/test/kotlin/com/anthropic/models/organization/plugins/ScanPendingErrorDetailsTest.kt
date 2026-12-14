package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScanPendingErrorDetailsTest {

    @Test
    fun create() {
        val scanPendingErrorDetails = ScanPendingErrorDetails.of("plugin_version_id")

        assertThat(scanPendingErrorDetails.pluginVersionId()).isEqualTo("plugin_version_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val scanPendingErrorDetails = ScanPendingErrorDetails.of("plugin_version_id")

        val roundtrippedScanPendingErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(scanPendingErrorDetails),
                jacksonTypeRef<ScanPendingErrorDetails>(),
            )

        assertThat(roundtrippedScanPendingErrorDetails).isEqualTo(scanPendingErrorDetails)
    }
}
