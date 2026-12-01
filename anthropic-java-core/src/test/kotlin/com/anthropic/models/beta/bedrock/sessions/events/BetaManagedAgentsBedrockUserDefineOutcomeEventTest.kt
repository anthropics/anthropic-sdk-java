package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserDefineOutcomeEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserDefineOutcomeEvent =
            BetaManagedAgentsBedrockUserDefineOutcomeEvent.builder()
                .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                .description("Produce a 2-page summary as summary.md")
                .maxIterations(3)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .textRubric("Must cover all five sections; cite sources inline.")
                .sentBy(null)
                .build()

        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.id())
            .isEqualTo("sevt_011CZkZSTx3mFgt7odUWmkyq")
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.description())
            .isEqualTo("Produce a 2-page summary as summary.md")
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.maxIterations()).contains(3)
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.outcomeId())
            .isEqualTo("outc_011CZkZRSw2kEfs6ncTVmjxP")
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.processedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.rubric())
            .isEqualTo(
                BetaManagedAgentsBedrockUserDefineOutcomeEvent.Rubric.ofText(
                    "Must cover all five sections; cite sources inline."
                )
            )
        assertThat(betaManagedAgentsBedrockUserDefineOutcomeEvent.sentBy()).isEmpty
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserDefineOutcomeEvent =
            BetaManagedAgentsBedrockUserDefineOutcomeEvent.builder()
                .id("sevt_011CZkZSTx3mFgt7odUWmkyq")
                .description("Produce a 2-page summary as summary.md")
                .maxIterations(3)
                .outcomeId("outc_011CZkZRSw2kEfs6ncTVmjxP")
                .processedAt(OffsetDateTime.parse("2026-03-15T10:02:14Z"))
                .textRubric("Must cover all five sections; cite sources inline.")
                .sentBy(null)
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserDefineOutcomeEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserDefineOutcomeEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockUserDefineOutcomeEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserDefineOutcomeEvent)
            .isEqualTo(betaManagedAgentsBedrockUserDefineOutcomeEvent)
    }
}
