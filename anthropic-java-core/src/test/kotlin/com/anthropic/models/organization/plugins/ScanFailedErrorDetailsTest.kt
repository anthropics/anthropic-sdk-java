package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ScanFailedErrorDetailsTest {

    @Test
    fun create() {
        val scanFailedErrorDetails = ScanFailedErrorDetails.of("plugin_version_id")

        assertThat(scanFailedErrorDetails.pluginVersionId()).isEqualTo("plugin_version_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val scanFailedErrorDetails = ScanFailedErrorDetails.of("plugin_version_id")

        val roundtrippedScanFailedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(scanFailedErrorDetails),
                jacksonTypeRef<ScanFailedErrorDetails>(),
            )

        assertThat(roundtrippedScanFailedErrorDetails).isEqualTo(scanFailedErrorDetails)
    }
}
