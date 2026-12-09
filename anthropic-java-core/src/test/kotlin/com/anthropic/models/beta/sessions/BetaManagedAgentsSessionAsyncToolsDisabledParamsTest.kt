package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionAsyncToolsDisabledParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsSessionAsyncToolsDisabledParams =
            BetaManagedAgentsSessionAsyncToolsDisabledParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsDisabledParams =
            BetaManagedAgentsSessionAsyncToolsDisabledParams.builder().build()

        val roundtrippedBetaManagedAgentsSessionAsyncToolsDisabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsDisabledParams),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsDisabledParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsDisabledParams)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsDisabledParams)
    }
}
