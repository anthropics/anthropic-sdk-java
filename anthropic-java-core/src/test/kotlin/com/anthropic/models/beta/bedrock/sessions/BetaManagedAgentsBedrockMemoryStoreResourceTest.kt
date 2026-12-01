package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsBedrockMemoryStoreResourceTest {

    @Test
    fun create() {
        val betaManagedAgentsBedrockMemoryStoreResource =
            BetaManagedAgentsBedrockMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .access(BetaManagedAgentsBedrockMemoryStoreResource.Access.READ_WRITE)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Per-user preferences and project context.")
                .instructions("Check the formatting preferences before you write a report.")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .name("User Preferences")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsBedrockMemoryStoreResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.access())
            .isEqualTo(BetaManagedAgentsBedrockMemoryStoreResource.Access.READ_WRITE)
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.description())
            .isEqualTo("Per-user preferences and project context.")
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.instructions())
            .contains("Check the formatting preferences before you write a report.")
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.memoryStoreId())
            .isEqualTo("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.name()).isEqualTo("User Preferences")
        assertThat(betaManagedAgentsBedrockMemoryStoreResource.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsBedrockMemoryStoreResource =
            BetaManagedAgentsBedrockMemoryStoreResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .access(BetaManagedAgentsBedrockMemoryStoreResource.Access.READ_WRITE)
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Per-user preferences and project context.")
                .instructions("Check the formatting preferences before you write a report.")
                .memoryStoreId("memstore_01Wf3kQ8tZxB2mVr7HcJ4aNd")
                .name("User Preferences")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsBedrockMemoryStoreResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsBedrockMemoryStoreResource),
                jacksonTypeRef<BetaManagedAgentsBedrockMemoryStoreResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsBedrockMemoryStoreResource)
            .isEqualTo(betaManagedAgentsBedrockMemoryStoreResource)
    }
}
