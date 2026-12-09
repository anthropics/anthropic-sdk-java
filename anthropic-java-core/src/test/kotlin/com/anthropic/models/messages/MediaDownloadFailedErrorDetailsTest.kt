package com.anthropic.models.messages

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class MediaDownloadFailedErrorDetailsTest {

    @Test
    fun create() {
        val mediaDownloadFailedErrorDetails =
            MediaDownloadFailedErrorDetails.builder().addPath("string").build()

        assertThat(mediaDownloadFailedErrorDetails.paths()).containsExactly("string")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val mediaDownloadFailedErrorDetails =
            MediaDownloadFailedErrorDetails.builder().addPath("string").build()

        val roundtrippedMediaDownloadFailedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(mediaDownloadFailedErrorDetails),
                jacksonTypeRef<MediaDownloadFailedErrorDetails>(),
            )

        assertThat(roundtrippedMediaDownloadFailedErrorDetails)
            .isEqualTo(mediaDownloadFailedErrorDetails)
    }
}
