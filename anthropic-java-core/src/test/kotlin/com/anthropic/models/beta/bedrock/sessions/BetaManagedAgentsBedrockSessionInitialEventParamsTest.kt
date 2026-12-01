package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsBedrockUserMessageEventParams
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockSessionInitialEventParamsTest {

    @Test
    fun ofUserMessage() {
        val userMessage =
            BetaManagedAgentsBedrockUserMessageEventParams.builder()
                .addTextContent("Where is my order #1234?")
                .build()

        val betaManagedAgentsBedrockSessionInitialEventParams =
            BetaManagedAgentsBedrockSessionInitialEventParams.ofUserMessage(userMessage)

        assertThat(presentVariants(betaManagedAgentsBedrockSessionInitialEventParams))
            .isEqualTo(mapOf("userMessage" to Optional.of(userMessage)))
    }

    @Test
    fun ofUserMessageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionInitialEventParams =
            BetaManagedAgentsBedrockSessionInitialEventParams.ofUserMessage(
                BetaManagedAgentsBedrockUserMessageEventParams.builder()
                    .addTextContent("Where is my order #1234?")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockSessionInitialEventParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockSessionInitialEventParams),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionInitialEventParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionInitialEventParams)
            .isEqualTo(betaManagedAgentsBedrockSessionInitialEventParams)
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
        val betaManagedAgentsBedrockSessionInitialEventParams =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockSessionInitialEventParams>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockSessionInitialEventParams.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockSessionInitialEventParams:
            BetaManagedAgentsBedrockSessionInitialEventParams
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "userMessage" to betaManagedAgentsBedrockSessionInitialEventParams.userMessage()
            )
            .filterValues { it.isPresent }
}
