package com.anthropic.models.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class PluginContentScanTest {

    @Test
    fun create() {
        val pluginContentScan =
            PluginContentScan.builder()
                .assessment(PluginContentScan.Assessment.WARN)
                .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                .status(PluginContentScan.Status.COMPLETED)
                .build()

        assertThat(pluginContentScan.assessment()).contains(PluginContentScan.Assessment.WARN)
        assertThat(pluginContentScan.reason())
            .contains(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
        assertThat(pluginContentScan.status()).isEqualTo(PluginContentScan.Status.COMPLETED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val pluginContentScan =
            PluginContentScan.builder()
                .assessment(PluginContentScan.Assessment.WARN)
                .reason(PluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                .status(PluginContentScan.Status.COMPLETED)
                .build()

        val roundtrippedPluginContentScan =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(pluginContentScan),
                jacksonTypeRef<PluginContentScan>(),
            )

        assertThat(roundtrippedPluginContentScan).isEqualTo(pluginContentScan)
    }
}
