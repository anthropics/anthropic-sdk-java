package com.anthropic.models.beta.bedrock.sessions.events

import com.anthropic.core.JsonValue
import com.anthropic.core.jsonMapper
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64DocumentSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsBase64ImageSource
import com.anthropic.models.beta.sessions.events.BetaManagedAgentsTextBlock
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.util.Optional
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.EnumSource

internal class BetaManagedAgentsBedrockUserContentBlockTest {

    @Test
    fun ofText() {
        val text = BetaManagedAgentsTextBlock.of("Where is my order #1234?")

        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofText(text)

        assertThat(presentVariants(betaManagedAgentsBedrockUserContentBlock))
            .isEqualTo(mapOf("text" to Optional.of(text)))
    }

    @Test
    fun ofTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofText(
                BetaManagedAgentsTextBlock.of("Where is my order #1234?")
            )

        val roundtrippedBetaManagedAgentsBedrockUserContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserContentBlock),
                jacksonTypeRef<BetaManagedAgentsBedrockUserContentBlock>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserContentBlock)
            .isEqualTo(betaManagedAgentsBedrockUserContentBlock)
    }

    @Test
    fun ofImage() {
        val image =
            BetaManagedAgentsBedrockImageBlock.builder()
                .source(
                    BetaManagedAgentsBase64ImageSource.builder().data("x").mediaType("x").build()
                )
                .build()

        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofImage(image)

        assertThat(presentVariants(betaManagedAgentsBedrockUserContentBlock))
            .isEqualTo(mapOf("image" to Optional.of(image)))
    }

    @Test
    fun ofImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofImage(
                BetaManagedAgentsBedrockImageBlock.builder()
                    .source(
                        BetaManagedAgentsBase64ImageSource.builder()
                            .data("x")
                            .mediaType("x")
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockUserContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserContentBlock),
                jacksonTypeRef<BetaManagedAgentsBedrockUserContentBlock>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserContentBlock)
            .isEqualTo(betaManagedAgentsBedrockUserContentBlock)
    }

    @Test
    fun ofDocument() {
        val document =
            BetaManagedAgentsBedrockDocumentBlock.builder()
                .source(
                    BetaManagedAgentsBase64DocumentSource.builder().data("x").mediaType("x").build()
                )
                .context("context")
                .title("title")
                .build()

        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofDocument(document)

        assertThat(presentVariants(betaManagedAgentsBedrockUserContentBlock))
            .isEqualTo(mapOf("document" to Optional.of(document)))
    }

    @Test
    fun ofDocumentRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockUserContentBlock =
            BetaManagedAgentsBedrockUserContentBlock.ofDocument(
                BetaManagedAgentsBedrockDocumentBlock.builder()
                    .source(
                        BetaManagedAgentsBase64DocumentSource.builder()
                            .data("x")
                            .mediaType("x")
                            .build()
                    )
                    .context("context")
                    .title("title")
                    .build()
            )

        val roundtrippedBetaManagedAgentsBedrockUserContentBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockUserContentBlock),
                jacksonTypeRef<BetaManagedAgentsBedrockUserContentBlock>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockUserContentBlock)
            .isEqualTo(betaManagedAgentsBedrockUserContentBlock)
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
        val betaManagedAgentsBedrockUserContentBlock =
            jsonMapper()
                .convertValue(
                    testCase.value,
                    jacksonTypeRef<BetaManagedAgentsBedrockUserContentBlock>(),
                )

        val e =
            assertThrows<AnthropicInvalidDataException> {
                betaManagedAgentsBedrockUserContentBlock.validate()
            }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaManagedAgentsBedrockUserContentBlock: BetaManagedAgentsBedrockUserContentBlock
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "text" to betaManagedAgentsBedrockUserContentBlock.text(),
                "image" to betaManagedAgentsBedrockUserContentBlock.image(),
                "document" to betaManagedAgentsBedrockUserContentBlock.document(),
            )
            .filterValues { it.isPresent }
}
