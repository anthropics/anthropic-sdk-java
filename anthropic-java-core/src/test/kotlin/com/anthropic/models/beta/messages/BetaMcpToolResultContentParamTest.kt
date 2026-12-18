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

internal class BetaMcpToolResultContentParamTest {

    @Test
    fun ofText() {
        val text =
            BetaTextBlockParam.builder()
                .text("x")
                .cacheControl(
                    BetaCacheControlEphemeral.builder()
                        .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                        .build()
                )
                .addCitation(
                    BetaCitationCharLocationParam.builder()
                        .citedText("The grass is green. The sky is blue.")
                        .documentIndex(0L)
                        .documentTitle("x")
                        .endCharIndex(0L)
                        .startCharIndex(0L)
                        .build()
                )
                .build()

        val betaMcpToolResultContentParam = BetaMcpToolResultContentParam.ofText(text)

        assertThat(presentVariants(betaMcpToolResultContentParam))
            .isEqualTo(mapOf("text" to Optional.of(text)))
    }

    @Test
    fun ofTextRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultContentParam =
            BetaMcpToolResultContentParam.ofText(
                BetaTextBlockParam.builder()
                    .text("x")
                    .cacheControl(
                        BetaCacheControlEphemeral.builder()
                            .ttl(BetaCacheControlEphemeral.Ttl.TTL_5M)
                            .build()
                    )
                    .addCitation(
                        BetaCitationCharLocationParam.builder()
                            .citedText("The grass is green. The sky is blue.")
                            .documentIndex(0L)
                            .documentTitle("x")
                            .endCharIndex(0L)
                            .startCharIndex(0L)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaMcpToolResultContentParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultContentParam),
                jacksonTypeRef<BetaMcpToolResultContentParam>(),
            )

        assertThat(roundtrippedBetaMcpToolResultContentParam)
            .isEqualTo(betaMcpToolResultContentParam)
    }

    @Test
    fun ofImage() {
        val image =
            BetaMcpToolResultImageBlockParam.builder()
                .source(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
                .transformations(
                    BetaImageTransformationsParam.builder()
                        .oversizedImage(BetaImageTransformationsParam.OversizedImage.DOWNSIZE)
                        .build()
                )
                .build()

        val betaMcpToolResultContentParam = BetaMcpToolResultContentParam.ofImage(image)

        assertThat(presentVariants(betaMcpToolResultContentParam))
            .isEqualTo(mapOf("image" to Optional.of(image)))
    }

    @Test
    fun ofImageRoundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultContentParam =
            BetaMcpToolResultContentParam.ofImage(
                BetaMcpToolResultImageBlockParam.builder()
                    .source(
                        BetaBase64ImageSource.builder()
                            .data("U3RhaW5sZXNzIHJvY2tz")
                            .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                            .build()
                    )
                    .transformations(
                        BetaImageTransformationsParam.builder()
                            .oversizedImage(BetaImageTransformationsParam.OversizedImage.DOWNSIZE)
                            .build()
                    )
                    .build()
            )

        val roundtrippedBetaMcpToolResultContentParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultContentParam),
                jacksonTypeRef<BetaMcpToolResultContentParam>(),
            )

        assertThat(roundtrippedBetaMcpToolResultContentParam)
            .isEqualTo(betaMcpToolResultContentParam)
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
        val betaMcpToolResultContentParam =
            jsonMapper()
                .convertValue(testCase.value, jacksonTypeRef<BetaMcpToolResultContentParam>())

        val e =
            assertThrows<AnthropicInvalidDataException> { betaMcpToolResultContentParam.validate() }
        assertThat(e).hasMessageStartingWith("Unknown ")
    }

    private fun presentVariants(
        betaMcpToolResultContentParam: BetaMcpToolResultContentParam
    ): Map<String, Optional<*>> =
        mapOf<String, Optional<*>>(
                "text" to betaMcpToolResultContentParam.text(),
                "image" to betaMcpToolResultContentParam.image(),
            )
            .filterValues { it.isPresent }
}
