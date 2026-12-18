package com.anthropic.models.beta.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaMcpToolResultImageBlockTest {

    @Test
    fun create() {
        val betaMcpToolResultImageBlock =
            BetaMcpToolResultImageBlock.builder()
                .source(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
                .build()

        assertThat(betaMcpToolResultImageBlock.source())
            .isEqualTo(
                BetaMcpToolResultImageBlock.Source.ofBase64(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaMcpToolResultImageBlock =
            BetaMcpToolResultImageBlock.builder()
                .source(
                    BetaBase64ImageSource.builder()
                        .data("U3RhaW5sZXNzIHJvY2tz")
                        .mediaType(BetaBase64ImageSource.MediaType.IMAGE_JPEG)
                        .build()
                )
                .build()

        val roundtrippedBetaMcpToolResultImageBlock =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaMcpToolResultImageBlock),
                jacksonTypeRef<BetaMcpToolResultImageBlock>(),
            )

        assertThat(roundtrippedBetaMcpToolResultImageBlock).isEqualTo(betaMcpToolResultImageBlock)
    }
}
