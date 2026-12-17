package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaMcpToolResultImageBlockParamTest {

    @Test
    fun create() {
        val betaMcpToolResultImageBlockParam =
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

        assertThat(betaMcpToolResultImageBlockParam.source())
            .isEqualTo(
                BetaMcpToolResultImageBlockParam.Source.ofBase64(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
            )
        assertThat(betaMcpToolResultImageBlockParam.transformations())
            .contains(
                BetaImageTransformationsParam.builder()
                    .oversizedImage(BetaImageTransformationsParam.OversizedImage.DOWNSIZE)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultImageBlockParam =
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

        val roundtrippedBetaMcpToolResultImageBlockParam =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultImageBlockParam),
                jacksonTypeRef<BetaMcpToolResultImageBlockParam>(),
            )

        assertThat(roundtrippedBetaMcpToolResultImageBlockParam)
            .isEqualTo(betaMcpToolResultImageBlockParam)
    }
}
