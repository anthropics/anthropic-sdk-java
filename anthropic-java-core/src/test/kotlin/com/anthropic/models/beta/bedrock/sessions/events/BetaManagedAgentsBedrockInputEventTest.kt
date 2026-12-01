package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsCallerIdentity
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsRoleActor
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSystemMessageEvent
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockInputEventTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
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

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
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

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun ofUserInterrupt() {
        val userInterrupt =
            BetaManagedAgentsBedrockUserInterruptEvent.builder()
                .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                .sentBy(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
                .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                .build()

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserInterrupt(userInterrupt)

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(mapOf("userInterrupt" to Optional.of(userInterrupt)))
    }

    @Test
    fun ofUserInterruptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserInterrupt(
                BetaManagedAgentsBedrockUserInterruptEvent.builder()
                    .id("sevt_012LX7dNApLCnCkFdLAa4pCh")
                    .sentBy(
                        BetaManagedAgentsRoleActor.builder()
                            .arn("arn:aws:iam::111122223333:role/ExampleRole")
                            .roleId("AROAEXAMPLEID")
                            .build()
                    )
                    .processedAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                    .sessionThreadId("sthr_012LX7dNApLCnCkFdLAa4pCh")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun ofUserToolConfirmation() {
        val userToolConfirmation =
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

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserToolConfirmation(userToolConfirmation)

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(mapOf("userToolConfirmation" to Optional.of(userToolConfirmation)))
    }

    @Test
    fun ofUserToolConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserToolConfirmation(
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
            )

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun ofUserCustomToolResult() {
        val userCustomToolResult =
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

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserCustomToolResult(userCustomToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(mapOf("userCustomToolResult" to Optional.of(userCustomToolResult)))
    }

    @Test
    fun ofUserCustomToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserCustomToolResult(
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
            )

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun ofSystemMessage() {
        val systemMessage =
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

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofSystemMessage(systemMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(mapOf("systemMessage" to Optional.of(systemMessage)))
    }

    @Test
    fun ofSystemMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofSystemMessage(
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
            )

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun ofUserMcpElicitationResponse() {
        val userMcpElicitationResponse =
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

        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserMcpElicitationResponse(
                userMcpElicitationResponse
            )

        assertThat(presentVariants(betaManagedAgentsBedrockInputEvent))
            .isEqualTo(
                mapOf("userMcpElicitationResponse" to Optional.of(userMcpElicitationResponse))
            )
    }

    @Test
    fun ofUserMcpElicitationResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockInputEvent =
            BetaManagedAgentsBedrockInputEvent.ofUserMcpElicitationResponse(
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
            )

        val roundtrippedBetaManagedAgentsBedrockInputEvent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockInputEvent),
                jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockInputEvent)
            .isEqualTo(betaManagedAgentsBedrockInputEvent)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsBedrockInputEvent =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to "sevt_011CZkZGPp1iBcp4kaQSihUm",
                            "sent_by" to
                                mapOf(
                                    "arn" to "arn:aws:iam::111122223333:role/ExampleRole",
                                    "role_id" to "AROAEXAMPLEID",
                                    "type" to "role_actor",
                                ),
                            "processed_at" to "2026-03-15T10:00:00Z",
                            "session_thread_id" to "sthr_012LX7dNApLCnCkFdLAa4pCh",
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockInputEvent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockInputEvent.id())
            .isEqualTo("sevt_011CZkZGPp1iBcp4kaQSihUm")
        assertThat(betaManagedAgentsBedrockInputEvent.sentBy())
            .contains(
                BetaManagedAgentsCallerIdentity.ofRoleActor(
                    BetaManagedAgentsRoleActor.builder()
                        .arn("arn:aws:iam::111122223333:role/ExampleRole")
                        .roleId("AROAEXAMPLEID")
                        .build()
                )
            )
        assertThat(betaManagedAgentsBedrockInputEvent.processedAt())
            .contains(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockInputEvent.sessionThreadId())
            .contains("sthr_012LX7dNApLCnCkFdLAa4pCh")

        val mismatchedBetaManagedAgentsBedrockInputEvent =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "id" to listOf("invalid"),
                            "processed_at" to listOf("invalid"),
                            "session_thread_id" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>(),
                )

        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockInputEvent.id()
        }
        assertThat(mismatchedBetaManagedAgentsBedrockInputEvent.processedAt()).isEmpty
        assertThat(mismatchedBetaManagedAgentsBedrockInputEvent.sessionThreadId()).isEmpty
    }

    enum class IncompatibleJsonShapeTestCase(val value: JsonValue) {
        BOOLEAN(JsonValue.from(false)),
        STRING(JsonValue.from("invalid")),
        INTEGER(JsonValue.from(-1)),
        FLOAT(JsonValue.from(3.14)),
        ARRAY(JsonValue.from(listOf("invalid", "array"))),
    }

    @ParameterizedTest
    @EnumSource
    fun incompatibleJsonShapeDeserializesToUnknown(testCase: IncompatibleJsonShapeTestCase) {
        val betaManagedAgentsBedrockInputEvent =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockInputEvent>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockInputEvent.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThrows<AnthropicInvalidDataException> { betaManagedAgentsBedrockInputEvent.id() }
        assertThat(betaManagedAgentsBedrockInputEvent.sentBy()).isEmpty
        assertThat(betaManagedAgentsBedrockInputEvent.processedAt()).isEmpty
        assertThat(betaManagedAgentsBedrockInputEvent.sessionThreadId()).isEmpty
    }

    private fun presentVariants(
        betaManagedAgentsBedrockInputEvent: BetaManagedAgentsBedrockInputEvent
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsBedrockInputEvent.userMessage(),
                "userInterrupt" to betaManagedAgentsBedrockInputEvent.userInterrupt(),
                "userToolConfirmation" to betaManagedAgentsBedrockInputEvent.userToolConfirmation(),
                "userCustomToolResult" to betaManagedAgentsBedrockInputEvent.userCustomToolResult(),
                "systemMessage" to betaManagedAgentsBedrockInputEvent.systemMessage(),
                "userMcpElicitationResponse" to
                    betaManagedAgentsBedrockInputEvent.userMcpElicitationResponse(),
            )
            .filterValues { it.isPresent }
}
