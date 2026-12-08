package com.anthropic.models

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class RequestJsonValuesLimitExceededErrorDetailsTest {

    @Test
    fun create() {
        val requestJsonValuesLimitExceededErrorDetails =
            RequestJsonValuesLimitExceededErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val requestJsonValuesLimitExceededErrorDetails =
            RequestJsonValuesLimitExceededErrorDetails.builder().build()

        val roundtrippedRequestJsonValuesLimitExceededErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(requestJsonValuesLimitExceededErrorDetails),
                jacksonTypeRef<RequestJsonValuesLimitExceededErrorDetails>(),
            )

        assertThat(roundtrippedRequestJsonValuesLimitExceededErrorDetails)
            .isEqualTo(requestJsonValuesLimitExceededErrorDetails)
    }
}
