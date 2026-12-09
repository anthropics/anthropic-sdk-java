package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionAsyncToolsDisabledTest {

    @Test
    fun create() {
        val betaManagedAgentsSessionAsyncToolsDisabled =
            BetaManagedAgentsSessionAsyncToolsDisabled.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsDisabled =
            BetaManagedAgentsSessionAsyncToolsDisabled.builder().build()

        val roundtrippedBetaManagedAgentsSessionAsyncToolsDisabled =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsDisabled),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsDisabled>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsDisabled)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsDisabled)
    }
}
