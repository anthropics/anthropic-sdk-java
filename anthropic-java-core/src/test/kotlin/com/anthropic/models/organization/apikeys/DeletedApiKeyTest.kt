package com.anthropic.models.organization.apikeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class DeletedApiKeyTest {

    @Test
    fun create() {
        val deletedApiKey = DeletedApiKey.of("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")

        assertThat(deletedApiKey.apiKeyId()).isEqualTo("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val deletedApiKey = DeletedApiKey.of("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")

        val roundtrippedDeletedApiKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(deletedApiKey),
                jacksonTypeRef<DeletedApiKey>(),
            )

        assertThat(roundtrippedDeletedApiKey).isEqualTo(deletedApiKey)
    }
}
