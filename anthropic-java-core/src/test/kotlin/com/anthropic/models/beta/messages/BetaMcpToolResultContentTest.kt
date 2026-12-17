package com.anthropic.models.beta.messages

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

internal class BetaMcpToolResultContentTest {

    @Test
    fun ofText() {
        val text =
            BetaTextBlock.builder()
                .addCitation(
                    BetaCitationCharLocation.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("My Document")
                        .endCharIndex(36L)
                        .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                        .startCharIndex(0L)
                        .build()
                )
                .text("text")
                .build()

        val betaMcpToolResultContent = BetaMcpToolResultContent.ofText(text)

        assertThat(presentVariants(betaMcpToolResultContent))
            .isEqualTo(mapOf("text" to Optional.of(text)))
    }

    @Test
    fun ofTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultContent =
            BetaMcpToolResultContent.ofText(
                BetaTextBlock.builder()
                    .addCitation(
                        BetaCitationCharLocation.builder()
                            .citedText("The grass is green. The sky is blue.")
                            .documentIndex(0L)
                            .documentTitle("My Document")
                            .endCharIndex(36L)
                            .fileId("file_011CNha8iCJcU1wXNR6q4V8w")
                            .startCharIndex(0L)
                            .build()
                    )
                    .text("text")
                    .build()
            )

        val roundtrippedBetaMcpToolResultContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultContent),
                jacksonTypeRef<BetaMcpToolResultContent>(),
            )

        assertThat(roundtrippedBetaMcpToolResultContent).isEqualTo(betaMcpToolResultContent)
    }

    @Test
    fun ofImage() {
        val image =
            BetaMcpToolResultImageBlock.builder()
                .source(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
                .build()

        val betaMcpToolResultContent = BetaMcpToolResultContent.ofImage(image)

        assertThat(presentVariants(betaMcpToolResultContent))
            .isEqualTo(mapOf("image" to Optional.of(image)))
    }

    @Test
    fun ofImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultContent =
            BetaMcpToolResultContent.ofImage(
                BetaMcpToolResultImageBlock.builder()
                    .source(
                        BetaBase64ImageSource.builder()
                            .data("U3RhaW5sZXNzIHJvY2tz")
                            .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaMcpToolResultContent =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultContent),
                jacksonTypeRef<BetaMcpToolResultContent>(),
            )

        assertThat(roundtrippedBetaMcpToolResultContent).isEqualTo(betaMcpToolResultContent)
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
        val betaMcpToolResultContent =
            jsonMapper().convertValue(testCase.value, jacksonTypeRef<BetaMcpToolResultContent>())

        val e = assertThrows<AnthropicInvalidDataException> { betaMcpToolResultContent.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaMcpToolResultContent: BetaMcpToolResultContent
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "text" to betaMcpToolResultContent.text(),
                "image" to betaMcpToolResultContent.image(),
            )
            .filterValues { it.isPresent }
}
