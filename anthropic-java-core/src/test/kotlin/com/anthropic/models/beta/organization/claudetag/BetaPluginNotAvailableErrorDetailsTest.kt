package com.anthropic.models.beta.organization.claudetag

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaPluginNotAvailableErrorDetailsTest {

    @Test
    fun create() {
        val betaPluginNotAvailableErrorDetails =
            BetaPluginNotAvailableErrorDetails.builder().addPluginId("string").build()

        assertThat(betaPluginNotAvailableErrorDetails.pluginIds()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaPluginNotAvailableErrorDetails =
            BetaPluginNotAvailableErrorDetails.builder().addPluginId("string").build()

        val roundtrippedBetaPluginNotAvailableErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaPluginNotAvailableErrorDetails),
                jacksonTypeRef<BetaPluginNotAvailableErrorDetails>(),
            )

        assertThat(roundtrippedBetaPluginNotAvailableErrorDetails)
            .isEqualTo(betaPluginNotAvailableErrorDetails)
    }
}
