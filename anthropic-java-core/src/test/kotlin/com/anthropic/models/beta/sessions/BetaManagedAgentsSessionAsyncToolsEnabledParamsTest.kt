package com.anthropic.models.beta.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSessionAsyncToolsEnabledParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsSessionAsyncToolsEnabledParams =
            BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSessionAsyncToolsEnabledParams =
            BetaManagedAgentsSessionAsyncToolsEnabledParams.builder().build()

        val roundtrippedBetaManagedAgentsSessionAsyncToolsEnabledParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSessionAsyncToolsEnabledParams),
                jacksonTypeRef<BetaManagedAgentsSessionAsyncToolsEnabledParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSessionAsyncToolsEnabledParams)
            .isEqualTo(betaManagedAgentsSessionAsyncToolsEnabledParams)
    }
}
