package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSystemMessageEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSystemMessageEvent =
            BetaManagedAgentsBedrockSystemMessageEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        assertThat(betaManagedAgentsBedrockSystemMessageEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockSystemMessageEvent.content())
            .containsExactly(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
        assertThat(betaManagedAgentsBedrockSystemMessageEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockSystemMessageEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSystemMessageEvent =
            BetaManagedAgentsBedrockSystemMessageEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockSystemMessageEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSystemMessageEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockSystemMessageEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSystemMessageEvent)
            .isEqualTo(betaManagedAgentsBedrockSystemMessageEvent)
    }
}
