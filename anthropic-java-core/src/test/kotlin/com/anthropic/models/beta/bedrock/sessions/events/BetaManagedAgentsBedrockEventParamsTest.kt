package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.BetaManagedAgentsSystemContentBlock
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsSystemMessageEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserCustomToolResultEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserInterruptEventParams
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsUserToolConfirmationEventParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockEventParamsTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaManagedAgentsBedrockUserMessageEventParams.builder()
                .addTextContent("Where is my order #1234?")
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserMessage(
                BetaManagedAgentsBedrockUserMessageEventParams.builder()
                    .addTextContent("Where is my order #1234?")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
    }

    @Test
    fun ofUserInterrupt() {
        val userInterrupt =
            BetaManagedAgentsUserInterruptEventParams.builder()
                .sessionThreadId("session_thread_id")
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserInterrupt(userInterrupt)

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(mapOf("userInterrupt" to Optional.of(userInterrupt)))
    }

    @Test
    fun ofUserInterruptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserInterrupt(
                BetaManagedAgentsUserInterruptEventParams.builder()
                    .sessionThreadId("session_thread_id")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
    }

    @Test
    fun ofUserToolConfirmation() {
        val userToolConfirmation =
            BetaManagedAgentsUserToolConfirmationEventParams.builder()
                .result(BetaManagedAgentsUserToolConfirmationEventParams.Result.ALLOW)
                .toolUseId("x")
                .denyMessage("deny_message")
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserToolConfirmation(userToolConfirmation)

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(mapOf("userToolConfirmation" to Optional.of(userToolConfirmation)))
    }

    @Test
    fun ofUserToolConfirmationRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserToolConfirmation(
                BetaManagedAgentsUserToolConfirmationEventParams.builder()
                    .result(BetaManagedAgentsUserToolConfirmationEventParams.Result.ALLOW)
                    .toolUseId("x")
                    .denyMessage("deny_message")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
    }

    @Test
    fun ofUserCustomToolResult() {
        val userCustomToolResult =
            BetaManagedAgentsUserCustomToolResultEventParams.builder()
                .customToolUseId("x")
                .addTextContent("Where is my order #1234?")
                .isError(true)
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserCustomToolResult(userCustomToolResult)

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(mapOf("userCustomToolResult" to Optional.of(userCustomToolResult)))
    }

    @Test
    fun ofUserCustomToolResultRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserCustomToolResult(
                BetaManagedAgentsUserCustomToolResultEventParams.builder()
                    .customToolUseId("x")
                    .addTextContent("Where is my order #1234?")
                    .isError(true)
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
    }

    @Test
    fun ofSystemMessage() {
        val systemMessage =
            BetaManagedAgentsSystemMessageEventParams.builder()
                .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofSystemMessage(systemMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(mapOf("systemMessage" to Optional.of(systemMessage)))
    }

    @Test
    fun ofSystemMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofSystemMessage(
                BetaManagedAgentsSystemMessageEventParams.builder()
                    .addContent(BetaManagedAgentsSystemContentBlock.of("Where is my order #1234?"))
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
    }

    @Test
    fun ofUserMcpElicitationResponse() {
        val userMcpElicitationResponse =
            BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams.builder()
                .mcpElicitationId("sevt_")
                .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                .build()

        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserMcpElicitationResponse(
                userMcpElicitationResponse
            )

        assertThat(presentVariants(betaManagedAgentsBedrockEventParams))
            .isEqualTo(
                mapOf("userMcpElicitationResponse" to Optional.of(userMcpElicitationResponse))
            )
    }

    @Test
    fun ofUserMcpElicitationResponseRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockEventParams =
            BetaManagedAgentsBedrockEventParams.ofUserMcpElicitationResponse(
                BetaManagedAgentsBedrockUserMcpElicitationResponseEventParams.builder()
                    .mcpElicitationId("sevt_")
                    .response(BetaManagedAgentsBedrockMcpElicitationAccept.builder().build())
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockEventParams)
            .isEqualTo(betaManagedAgentsBedrockEventParams)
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
        val betaManagedAgentsBedrockEventParams =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockEventParams>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockEventParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockEventParams: BetaManagedAgentsBedrockEventParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsBedrockEventParams.userMessage(),
                "userInterrupt" to betaManagedAgentsBedrockEventParams.userInterrupt(),
                "userToolConfirmation" to
                    betaManagedAgentsBedrockEventParams.userToolConfirmation(),
                "userCustomToolResult" to
                    betaManagedAgentsBedrockEventParams.userCustomToolResult(),
                "systemMessage" to betaManagedAgentsBedrockEventParams.systemMessage(),
                "userMcpElicitationResponse" to
                    betaManagedAgentsBedrockEventParams.userMcpElicitationResponse(),
            )
            .filterValues { it.isPresent }
}
