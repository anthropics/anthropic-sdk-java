package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockImageSourceTest {

    @Test
    fun ofBase64() {
        val base64 = BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()

        val betaManagedAgentsBedrockImageSource =
            BetaManagedAgentsBedrockImageSource.ofBase64(base64)

        assertThat(presentVariants(betaManagedAgentsBedrockImageSource))
            .isEqualTo(mapOf("base64" to Optional.of(base64)))
    }

    @Test
    fun ofBase64Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockImageSource =
            BetaManagedAgentsBedrockImageSource.ofBase64(
                BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()
            )

        val roundtrippedBetaManagedAgentsBedrockImageSource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockImageSource),
                jacksonTypeRef<BetaManagedAgentsBedrockImageSource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockImageSource)
            .isEqualTo(betaManagedAgentsBedrockImageSource)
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
        val betaManagedAgentsBedrockImageSource =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaManagedAgentsBedrockImageSource>())

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockImageSource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockImageSource: BetaManagedAgentsBedrockImageSource
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>("base64" to betaManagedAgentsBedrockImageSource.base64())
            .filterValues { it.isPresent }
}
