package com.anthropic.models.beta.organization.plugins

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaPluginContentScanTest {

    @Test
    fun create() {
        val betaPluginContentScan =
            BetaPluginContentScan.builder()
                .assessment(BetaPluginContentScan.Assessment.WARN)
                .reason(BetaPluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                .status(BetaPluginContentScan.Status.COMPLETED)
                .build()

        assertThat(betaPluginContentScan.assessment())
            .contains(BetaPluginContentScan.Assessment.WARN)
        assertThat(betaPluginContentScan.reason())
            .contains(BetaPluginContentScan.Reason.CREDENTIAL_EXPOSURE)
        assertThat(betaPluginContentScan.status()).isEqualTo(BetaPluginContentScan.Status.COMPLETED)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginContentScan =
            BetaPluginContentScan.builder()
                .assessment(BetaPluginContentScan.Assessment.WARN)
                .reason(BetaPluginContentScan.Reason.CREDENTIAL_EXPOSURE)
                .status(BetaPluginContentScan.Status.COMPLETED)
                .build()

        val roundtrippedBetaPluginContentScan =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginContentScan),
                jacksonTypeRef<BetaPluginContentScan>(),
            )

        assertThat(roundtrippedBetaPluginContentScan).isEqualTo(betaPluginContentScan)
    }
}
