package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class UnsupportedCharsetErrorDetailsTest {

    @Test
    fun create() {
        val unsupportedCharsetErrorDetails = UnsupportedCharsetErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val unsupportedCharsetErrorDetails = UnsupportedCharsetErrorDetails.builder().build()

        val roundtrippedUnsupportedCharsetErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(unsupportedCharsetErrorDetails),
                jacksonTypeRef<UnsupportedCharsetErrorDetails>(),
            )

        assertThat(roundtrippedUnsupportedCharsetErrorDetails)
            .isEqualTo(unsupportedCharsetErrorDetails)
    }
}
