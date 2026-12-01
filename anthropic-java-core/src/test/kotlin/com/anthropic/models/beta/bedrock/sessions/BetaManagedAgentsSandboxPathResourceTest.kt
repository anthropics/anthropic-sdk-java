package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSandboxPathResourceTest {

    @Test
    fun create() {
        val betaManagedAgentsSandboxPathResource =
            BetaManagedAgentsSandboxPathResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1d")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Rate tables for 2026")
                .instructions(null)
                .isOutput(false)
                .path("/opt/reference-data")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsSandboxPathResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1d")
        assertThat(betaManagedAgentsSandboxPathResource.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsSandboxPathResource.description())
            .contains("Rate tables for 2026")
        assertThat(betaManagedAgentsSandboxPathResource.instructions()).isEmpty
        assertThat(betaManagedAgentsSandboxPathResource.isOutput()).isEqualTo(false)
        assertThat(betaManagedAgentsSandboxPathResource.path()).isEqualTo("/opt/reference-data")
        assertThat(betaManagedAgentsSandboxPathResource.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxPathResource =
            BetaManagedAgentsSandboxPathResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1d")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("Rate tables for 2026")
                .instructions(null)
                .isOutput(false)
                .path("/opt/reference-data")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsSandboxPathResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxPathResource),
                jacksonTypeRef<BetaManagedAgentsSandboxPathResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxPathResource)
            .isEqualTo(betaManagedAgentsSandboxPathResource)
    }
}
