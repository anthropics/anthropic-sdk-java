package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaAdvisorRedactedResultBlockTest {

    @Test
    fun create() {
        val betaAdvisorRedactedResultBlock =
            BetaAdvisorRedactedResultBlock.builder()
                .encryptedContent("EqQBCkYIBRgCIiQ5ZjE0N2M2OC0yYWIxLTRkZTktYjA3ZC1hZTUyMzkxYjhkMmU")
                .stopReason("end_turn")
                .build()

        assertThat(betaAdvisorRedactedResultBlock.encryptedContent())
            .isEqualTo("EqQBCkYIBRgCIiQ5ZjE0N2M2OC0yYWIxLTRkZTktYjA3ZC1hZTUyMzkxYjhkMmU")
        assertThat(betaAdvisorRedactedResultBlock.stopReason()).contains("end_turn")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaAdvisorRedactedResultBlock =
            BetaAdvisorRedactedResultBlock.builder()
                .encryptedContent("EqQBCkYIBRgCIiQ5ZjE0N2M2OC0yYWIxLTRkZTktYjA3ZC1hZTUyMzkxYjhkMmU")
                .stopReason("end_turn")
                .build()

        val roundtrippedBetaAdvisorRedactedResultBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaAdvisorRedactedResultBlock),
                jacksonTypeRef<BetaAdvisorRedactedResultBlock>(),
            )

        assertThat(roundtrippedBetaAdvisorRedactedResultBlock)
            .isEqualTo(betaAdvisorRedactedResultBlock)
    }
}
