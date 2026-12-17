package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAgentToolEvaluationAskOnceTest {

    @Test
    fun create() {
        val betaManagedAgentsAgentToolEvaluationAskOnce =
            BetaManagedAgentsAgentToolEvaluationAskOnce.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAgentToolEvaluationAskOnce =
            BetaManagedAgentsAgentToolEvaluationAskOnce.builder().build()

        val roundtrippedBetaManagedAgentsAgentToolEvaluationAskOnce =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsAgentToolEvaluationAskOnce),
                jacksonTypeRef<BetaManagedAgentsAgentToolEvaluationAskOnce>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAgentToolEvaluationAskOnce)
            .isEqualTo(betaManagedAgentsAgentToolEvaluationAskOnce)
    }
}
