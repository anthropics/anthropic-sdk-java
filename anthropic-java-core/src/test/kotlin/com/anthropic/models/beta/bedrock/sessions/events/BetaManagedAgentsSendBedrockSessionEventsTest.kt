package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSendBedrockSessionEventsTest {

    @Test
    fun create() {
        val betaManagedAgentsSendBedrockSessionEvents =
            BetaManagedAgentsSendBedrockSessionEvents.builder()
                .addData(
                    BetaManagedAgentsBedrockUserMessageEvent.builder()
                        .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                        .addTextContent("Summarize claim 2291.")
                        .sentBy(
                            BetaManagedAgentsRoleActor.builder()
                                .arn("arn:aws:iam::111122223333:role/ExampleRole")
                                .roleId("AROAEXAMPLEID")
                                .build()
                        )
                        .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .build()

        assertThat(betaManagedAgentsSendBedrockSessionEvents.data())
            .containsExactly(
                BetaManagedAgentsBedrockInputEvent.ofUserMessage(
                    BetaManagedAgentsBedrockUserMessageEvent.builder()
                        .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                        .addTextContent("Summarize claim 2291.")
                        .sentBy(
                            BetaManagedAgentsRoleActor.builder()
                                .arn("arn:aws:iam::111122223333:role/ExampleRole")
                                .roleId("AROAEXAMPLEID")
                                .build()
                        )
                        .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSendBedrockSessionEvents =
            BetaManagedAgentsSendBedrockSessionEvents.builder()
                .addData(
                    BetaManagedAgentsBedrockUserMessageEvent.builder()
                        .id("sevt_011CZkZGPp1iBcp4kaQSihUm")
                        .addTextContent("Summarize claim 2291.")
                        .sentBy(
                            BetaManagedAgentsRoleActor.builder()
                                .arn("arn:aws:iam::111122223333:role/ExampleRole")
                                .roleId("AROAEXAMPLEID")
                                .build()
                        )
                        .processedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                        .build()
                )
                .build()

        val roundtrippedBetaManagedAgentsSendBedrockSessionEvents =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSendBedrockSessionEvents),
                jacksonTypeRef<BetaManagedAgentsSendBedrockSessionEvents>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSendBedrockSessionEvents)
            .isEqualTo(betaManagedAgentsSendBedrockSessionEvents)
    }
}
