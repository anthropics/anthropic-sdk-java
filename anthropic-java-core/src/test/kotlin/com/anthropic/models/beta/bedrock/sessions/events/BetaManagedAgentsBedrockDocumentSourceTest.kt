package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsPlainTextDocumentSource
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockDocumentSourceTest {

    @Test
    fun ofBase64() {
        val base64 =
            BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()

        val betaManagedAgentsBedrockDocumentSource =
            BetaManagedAgentsBedrockDocumentSource.ofBase64(base64)

        assertThat(presentVariants(betaManagedAgentsBedrockDocumentSource))
            .isEqualTo(mapOf("base64" to Optional.of(base64)))
    }

    @Test
    fun ofBase64Roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockDocumentSource =
            BetaManagedAgentsBedrockDocumentSource.ofBase64(
                BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()
            )

        val roundtrippedBetaManagedAgentsBedrockDocumentSource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockDocumentSource),
                jacksonTypeRef<BetaManagedAgentsBedrockDocumentSource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockDocumentSource)
            .isEqualTo(betaManagedAgentsBedrockDocumentSource)
    }

    @Test
    fun ofText() {
        val text = BetaManagedAgentsPlainTextDocumentSource.of("x")

        val betaManagedAgentsBedrockDocumentSource =
            BetaManagedAgentsBedrockDocumentSource.ofText(text)

        assertThat(presentVariants(betaManagedAgentsBedrockDocumentSource))
            .isEqualTo(mapOf("text" to Optional.of(text)))

        assertThat(betaManagedAgentsBedrockDocumentSource.mediaType()).isEqualTo("text/plain")
    }

    @Test
    fun ofTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockDocumentSource =
            BetaManagedAgentsBedrockDocumentSource.ofText(
                BetaManagedAgentsPlainTextDocumentSource.of("x")
            )

        val roundtrippedBetaManagedAgentsBedrockDocumentSource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockDocumentSource),
                jacksonTypeRef<BetaManagedAgentsBedrockDocumentSource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockDocumentSource)
            .isEqualTo(betaManagedAgentsBedrockDocumentSource)
    }

    @Test
    fun unknownVariantCommonProperties() {
        val betaManagedAgentsBedrockDocumentSource =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf("type" to "unknown_variant", "data" to "x", "media_type" to "x")
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockDocumentSource>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockDocumentSource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThat(betaManagedAgentsBedrockDocumentSource.data()).isEqualTo("x")
        assertThat(betaManagedAgentsBedrockDocumentSource.mediaType()).isEqualTo("x")

        val mismatchedBetaManagedAgentsBedrockDocumentSource =
            jsonMapper()
                .convertValue(
                    JsonValue.from(
                        mapOf(
                            "type" to "unknown_variant",
                            "data" to listOf("invalid"),
                            "media_type" to listOf("invalid"),
                        )
                    ),
                    jacksonTypeRef<BetaManagedAgentsBedrockDocumentSource>(),
                )

        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockDocumentSource.data()
        }
        assertThrows<AnthropicInvalidDataException> {
            mismatchedBetaManagedAgentsBedrockDocumentSource.mediaType()
        }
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
        val betaManagedAgentsBedrockDocumentSource =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockDocumentSource>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockDocumentSource.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")

        assertThrows<AnthropicInvalidDataException> {
            betaManagedAgentsBedrockDocumentSource.data()
        }
        assertThrows<AnthropicInvalidDataException> {
            betaManagedAgentsBedrockDocumentSource.mediaType()
        }
    }

    private fun presentVariants(
        betaManagedAgentsBedrockDocumentSource: BetaManagedAgentsBedrockDocumentSource
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "base64" to betaManagedAgentsBedrockDocumentSource.base64(),
                "text" to betaManagedAgentsBedrockDocumentSource.text(),
            )
            .filterValues { it.isPresent }
}
