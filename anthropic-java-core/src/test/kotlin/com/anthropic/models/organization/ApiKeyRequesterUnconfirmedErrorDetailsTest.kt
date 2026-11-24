package com.anthropic.models.organization

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ApiKeyRequesterUnconfirmedErrorDetailsTest {

    @Test
    fun create() {
        val apiKeyRequesterUnconfirmedErrorDetails =
            ApiKeyRequesterUnconfirmedErrorDetails.builder().build()
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val apiKeyRequesterUnconfirmedErrorDetails =
            ApiKeyRequesterUnconfirmedErrorDetails.builder().build()

        val roundtrippedApiKeyRequesterUnconfirmedErrorDetails =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(apiKeyRequesterUnconfirmedErrorDetails),
                jacksonTypeRef<ApiKeyRequesterUnconfirmedErrorDetails>(),
            )

        assertThat(roundtrippedApiKeyRequesterUnconfirmedErrorDetails)
            .isEqualTo(apiKeyRequesterUnconfirmedErrorDetails)
    }
}
