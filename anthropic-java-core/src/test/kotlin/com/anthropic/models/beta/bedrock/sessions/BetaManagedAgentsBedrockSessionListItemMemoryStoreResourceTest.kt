package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockSessionListItemMemoryStoreResourceTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockSessionListItemMemoryStoreResource =
            BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .build()

        assertThat(betaManagedAgentsBedrockSessionListItemMemoryStoreResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
        assertThat(betaManagedAgentsBedrockSessionListItemMemoryStoreResource.memoryStoreId())
            .isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockSessionListItemMemoryStoreResource =
            BetaManagedAgentsBedrockSessionListItemMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .build()

        val roundtrippedBetaManagedAgentsBedrockSessionListItemMemoryStoreResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(
                    betaManagedAgentsBedrockSessionListItemMemoryStoreResource
                ),
                jacksonTypeRef<BetaManagedAgentsBedrockSessionListItemMemoryStoreResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockSessionListItemMemoryStoreResource)
            .isEqualTo(betaManagedAgentsBedrockSessionListItemMemoryStoreResource)
    }
}
