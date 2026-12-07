package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class InferenceGeoRequiredErrorDetailsTest {

    @Test
    fun create() {
        val inferenceGeoRequiredErrorDetails = InferenceGeoRequiredErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val inferenceGeoRequiredErrorDetails = InferenceGeoRequiredErrorDetails.builder().build()

        val roundtrippedInferenceGeoRequiredErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(inferenceGeoRequiredErrorDetails),
                jacksonTypeRef<InferenceGeoRequiredErrorDetails>(),
            )

        assertThat(roundtrippedInferenceGeoRequiredErrorDetails)
            .isEqualTo(inferenceGeoRequiredErrorDetails)
    }
}
