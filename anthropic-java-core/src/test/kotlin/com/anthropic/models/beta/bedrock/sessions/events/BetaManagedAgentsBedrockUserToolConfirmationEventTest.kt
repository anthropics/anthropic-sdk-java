package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserToolConfirmationEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserToolConfirmationEvent =
            BetaManagedAgentsBedrockUserToolConfirmationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .result(BetaManagedAgentsBedrockUserToolConfirmationEvent.Result.ALLOW)
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .toolUseId("sevt_c")
                .denyMessage("deny_message")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.result())
            .isEqualTo(BetaManagedAgentsBedrockUserToolConfirmationEvent.Result.ALLOW)
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.toolUseId())
            .isEqualTo("sevt_c")
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.denyMessage())
            .contains("deny_message")
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsBedrockUserToolConfirmationEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserToolConfirmationEvent =
            BetaManagedAgentsBedrockUserToolConfirmationEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .result(BetaManagedAgentsBedrockUserToolConfirmationEvent.Result.ALLOW)
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .toolUseId("sevt_c")
                .denyMessage("deny_message")
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserToolConfirmationEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserToolConfirmationEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockUserToolConfirmationEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserToolConfirmationEvent)
            .isEqualTo(betaManagedAgentsBedrockUserToolConfirmationEvent)
    }
}
