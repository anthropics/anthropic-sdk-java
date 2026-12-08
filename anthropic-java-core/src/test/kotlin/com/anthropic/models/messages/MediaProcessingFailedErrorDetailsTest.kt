package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MediaProcessingFailedErrorDetailsTest {

    @Test
    fun create() {
        val mediaProcessingFailedErrorDetails =
            MediaProcessingFailedErrorDetails.builder().addPath("string").build()

        assertThat(mediaProcessingFailedErrorDetails.paths()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val mediaProcessingFailedErrorDetails =
            MediaProcessingFailedErrorDetails.builder().addPath("string").build()

        val roundtrippedMediaProcessingFailedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(mediaProcessingFailedErrorDetails),
                jacksonTypeRef<MediaProcessingFailedErrorDetails>(),
            )

        assertThat(roundtrippedMediaProcessingFailedErrorDetails)
            .isEqualTo(mediaProcessingFailedErrorDetails)
    }
}
