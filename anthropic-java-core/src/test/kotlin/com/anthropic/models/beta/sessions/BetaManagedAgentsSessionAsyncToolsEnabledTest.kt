package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionAsyncToolsEnabledTest {

    @Test
    fun create() {
        val betaManagedAgentsSessionAsyncToolsEnabled =
            BetaManagedAgentsSessionAsyncToolsEnabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsEnabled =
            BetaManagedAgentsSessionAsyncToolsEnabled.builder().build()

        val roundtrippedBetaManagedAgentsSessionAsyncToolsEnabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsEnabled),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsEnabled>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsEnabled)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsEnabled)
    }
}
