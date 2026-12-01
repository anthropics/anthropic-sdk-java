package com.anthropic.models.beta.bedrock.sessions.threads.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockSessionEvent
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEvent
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BedrockEventListPageResponseTest {

    @Test
    fun create() {
        val bedrockEventListPageResponse =
            BedrockEventListPageResponse.builder()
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
                .nextPage("page_N")
                .build()

        assertThat(bedrockEventListPageResponse.data())
            .containsExactly(
                BetaManagedAgentsBedrockSessionEvent.ofUserMessage(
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
        assertThat(bedrockEventListPageResponse.nextPage()).contains("page_N")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val bedrockEventListPageResponse =
            BedrockEventListPageResponse.builder()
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
                .nextPage("page_N")
                .build()

        val roundtrippedBedrockEventListPageResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(bedrockEventListPageResponse),
                jacksonTypeRef<BedrockEventListPageResponse>(),
            )

        assertThat(roundtrippedBedrockEventListPageResponse).isEqualTo(bedrockEventListPageResponse)
    }
}
