package com.anthropic.models.beta.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmedTest {

    @Test
    fun create() {
        val betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed =
            BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.of("confirmation_id")

        assertThat(betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.confirmationId())
            .isEqualTo("confirmation_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed =
            BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed.of("confirmation_id")

        val roundtrippedBetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed
                ),
                jacksonTypeRef<BetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed>(),
            )

        assertThat(roundtrippedBetaManagedAgentsAgentToolEvaluationPreviouslyConfirmed)
            .isEqualTo(betaManagedAgentsAgentToolEvaluationPreviouslyConfirmed)
    }
}
