package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserMcpElicitationResponseEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserMcpElicitationResponseEvent =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpElicitationId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.mcpElicitationId())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.response())
            .isEqualTo(
                BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(
                    BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()
                )
            )
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockUserMcpElicitationResponseEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserMcpElicitationResponseEvent =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .mcpElicitationId("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserMcpElicitationResponseEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaManagedAgentsBedrockUserMcpElicitationResponseEvent
                ),
                jacksonTypeRef<BetaManagedAgentsBedrockUserMcpElicitationResponseEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserMcpElicitationResponseEvent)
            .isEqualTo(betaManagedAgentsBedrockUserMcpElicitationResponseEvent)
    }
}
