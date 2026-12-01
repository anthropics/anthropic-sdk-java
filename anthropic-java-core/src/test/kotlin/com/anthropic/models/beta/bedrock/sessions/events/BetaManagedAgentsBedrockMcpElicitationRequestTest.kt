package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockMcpElicitationRequestTest {

    @Test
    fun ofUrl() {
        val url =
            BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                .message("message")
                .url("url")
                .build()

        val betaManagedAgentsBedrockMcpElicitationRequest =
            BetaManagedAgentsBedrockMcpElicitationRequest.ofUrl(url)

        assertThat(presentVariants(betaManagedAgentsBedrockMcpElicitationRequest))
            .isEqualTo(mapOf("url" to Optional.of(url)))
    }

    @Test
    fun ofUrlRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationRequest =
            BetaManagedAgentsBedrockMcpElicitationRequest.ofUrl(
                BetaManagedAgentsBedrockMcpElicitationUrlRequest.builder()
                    .message("message")
                    .url("url")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationRequest =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationRequest),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationRequest>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationRequest)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationRequest)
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
        val betaManagedAgentsBedrockMcpElicitationRequest =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationRequest>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMcpElicitationRequest.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMcpElicitationRequest: BetaManagedAgentsBedrockMcpElicitationRequest
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("url" to betaManagedAgentsBedrockMcpElicitationRequest.url())
            .filterValues { it.isPresent }
}
