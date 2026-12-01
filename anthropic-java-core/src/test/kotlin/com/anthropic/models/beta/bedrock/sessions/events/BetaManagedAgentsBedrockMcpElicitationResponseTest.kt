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

internal class BetaManagedAgentsBedrockMcpElicitationResponseTest {

    @Test
    fun ofAccept() {
        val accept = BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()

        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(accept)

        assertThat(presentVariants(betaManagedAgentsBedrockMcpElicitationResponse))
            .isEqualTo(mapOf("accept" to Optional.of(accept)))
    }

    @Test
    fun ofAcceptRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofAccept(
                BetaManagedAgentsBedrockMcpElicitationAccept.builder().build()
            )

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationResponse),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationResponse>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationResponse)
    }

    @Test
    fun ofDecline() {
        val decline = BetaManagedAgentsBedrockMcpElicitationDecline.builder().build()

        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofDecline(decline)

        assertThat(presentVariants(betaManagedAgentsBedrockMcpElicitationResponse))
            .isEqualTo(mapOf("decline" to Optional.of(decline)))
    }

    @Test
    fun ofDeclineRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofDecline(
                BetaManagedAgentsBedrockMcpElicitationDecline.builder().build()
            )

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationResponse),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationResponse>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationResponse)
    }

    @Test
    fun ofCancel() {
        val cancel = BetaManagedAgentsBedrockMcpElicitationCancel.builder().build()

        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofCancel(cancel)

        assertThat(presentVariants(betaManagedAgentsBedrockMcpElicitationResponse))
            .isEqualTo(mapOf("cancel" to Optional.of(cancel)))
    }

    @Test
    fun ofCancelRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMcpElicitationResponse =
            BetaManagedAgentsBedrockMcpElicitationResponse.ofCancel(
                BetaManagedAgentsBedrockMcpElicitationCancel.builder().build()
            )

        val roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMcpElicitationResponse),
                jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationResponse>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMcpElicitationResponse)
            .isEqualTo(betaManagedAgentsBedrockMcpElicitationResponse)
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
        val betaManagedAgentsBedrockMcpElicitationResponse =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockMcpElicitationResponse>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockMcpElicitationResponse.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockMcpElicitationResponse:
            BetaManagedAgentsBedrockMcpElicitationResponse
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "accept" to betaManagedAgentsBedrockMcpElicitationResponse.accept(),
                "decline" to betaManagedAgentsBedrockMcpElicitationResponse.decline(),
                "cancel" to betaManagedAgentsBedrockMcpElicitationResponse.cancel(),
            )
            .filterValues { it.isPresent }
}
