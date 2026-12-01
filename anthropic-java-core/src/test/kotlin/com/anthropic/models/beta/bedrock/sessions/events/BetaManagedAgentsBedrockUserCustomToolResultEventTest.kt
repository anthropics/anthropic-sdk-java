package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.jsonMapper
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockUserCustomToolResultEventTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockUserCustomToolResultEvent =
            BetaManagedAgentsBedrockUserCustomToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .customToolUseId("custom_tool_use_id")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.id())
            .isEqualTo("sevt_012LX7dNApLCnCkFdLAa4pCh")
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.customToolUseId())
            .isEqualTo("custom_tool_use_id")
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.content().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockUserCustomToolResultEvent.Content.ofText(
                    "Where is my order #1234?"
                )
            )
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.isError()).contains(true)
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.processedAt())
            .contains(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")
    }

    @Test
    fun addToUnsetListsOnToBuilder() {
        val baseBetaManagedAgentsBedrockUserCustomToolResultEvent =
            BetaManagedAgentsBedrockUserCustomToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .customToolUseId("custom_tool_use_id")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .build()

        val betaManagedAgentsBedrockUserCustomToolResultEvent =
            baseBetaManagedAgentsBedrockUserCustomToolResultEvent
                .toBuilder()
                .addContent(
                    BetaManagedAgentsBedrockUserCustomToolResultEvent.Content.ofText(
                        "Where is my order #1234?"
                    )
                )
                .build()

        assertThat(betaManagedAgentsBedrockUserCustomToolResultEvent.content().getOrNull())
            .containsExactly(
                BetaManagedAgentsBedrockUserCustomToolResultEvent.Content.ofText(
                    "Where is my order #1234?"
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserCustomToolResultEvent =
            BetaManagedAgentsBedrockUserCustomToolResultEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .customToolUseId("custom_tool_use_id")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val roundtrippedBetaManagedAgentsBedrockUserCustomToolResultEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserCustomToolResultEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockUserCustomToolResultEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserCustomToolResultEvent)
            .isEqualTo(betaManagedAgentsBedrockUserCustomToolResultEvent)
    }
}
