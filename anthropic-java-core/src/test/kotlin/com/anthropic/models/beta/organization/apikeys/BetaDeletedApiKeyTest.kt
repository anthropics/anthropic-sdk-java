package com.anthropic.models.beta.organization.apikeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedApiKeyTest {

    @Test
    fun create() {
        val betaDeletedApiKey = BetaDeletedApiKey.of("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")

        assertThat(betaDeletedApiKey.apiKeyId()).isEqualTo("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedApiKey = BetaDeletedApiKey.of("admin_api_key_01BcDeFgHjKmNpQrStUvWxYz")

        val roundtrippedBetaDeletedApiKey =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedApiKey),
                jacksonTypeRef<BetaDeletedApiKey>(),
            )

        assertThat(roundtrippedBetaDeletedApiKey).isEqualTo(betaDeletedApiKey)
    }
}
