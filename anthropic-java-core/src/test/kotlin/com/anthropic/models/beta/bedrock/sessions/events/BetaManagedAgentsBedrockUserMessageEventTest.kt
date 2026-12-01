package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserMessageEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserMessageEvent =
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

        assertThat(betaManagedAgentsBedrockUserMessageEvent.id())
            .isEqualTo("sevt_011CZkZGPp1iBcp4kaQSihUm")
        assertThat(betaManagedAgentsBedrockUserMessageEvent.content())
            .containsExactly(
                BetaManagedAgentsBedrockUserMessageEvent.Content.ofText("Summarize claim 2291.")
            )
        assertThat(betaManagedAgentsBedrockUserMessageEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockUserMessageEvent.processedAt())
            .contains(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserMessageEvent =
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

        val roundtrippedBetaManagedAgentsBedrockUserMessageEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserMessageEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockUserMessageEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserMessageEvent)
            .isEqualTo(betaManagedAgentsBedrockUserMessageEvent)
    }
}
