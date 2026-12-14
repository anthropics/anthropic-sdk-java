package com.anthropic.models.beta.organization.externalkeys

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ExternalKeyDeleteResponseTest {

    @Test
    fun create() {
        val externalKeyDeleteResponse =
            ExternalKeyDeleteResponse.builder()
                .id("ekey_01AbCdEfGhIjKlMnOpQrStUv")
                .externalKeyId("ekey_01AbCdEfGhIjKlMnOpQrStUv")
                .build()

        assertThat(externalKeyDeleteResponse.id()).isEqualTo("ekey_01AbCdEfGhIjKlMnOpQrStUv")
        assertThat(externalKeyDeleteResponse.externalKeyId())
            .isEqualTo("ekey_01AbCdEfGhIjKlMnOpQrStUv")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val externalKeyDeleteResponse =
            ExternalKeyDeleteResponse.builder()
                .id("ekey_01AbCdEfGhIjKlMnOpQrStUv")
                .externalKeyId("ekey_01AbCdEfGhIjKlMnOpQrStUv")
                .build()

        val roundtrippedExternalKeyDeleteResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(externalKeyDeleteResponse),
                jacksonTypeRef<ExternalKeyDeleteResponse>(),
            )

        assertThat(roundtrippedExternalKeyDeleteResponse).isEqualTo(externalKeyDeleteResponse)
    }
}
