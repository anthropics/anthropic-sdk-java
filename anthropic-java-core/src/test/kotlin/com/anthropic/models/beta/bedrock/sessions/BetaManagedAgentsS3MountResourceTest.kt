package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3MountResourceTest {

    @Test
    fun create() {
        val betaManagedAgentsS3MountResource =
            BetaManagedAgentsS3MountResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(false)
                .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsS3MountResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
        assertThat(betaManagedAgentsS3MountResource.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsS3MountResource.description())
            .contains("The documents filed with claim 2291")
        assertThat(betaManagedAgentsS3MountResource.instructions())
            .contains("Cite the file and page for every fact you take from these.")
        assertThat(betaManagedAgentsS3MountResource.isOutput()).isEqualTo(false)
        assertThat(betaManagedAgentsS3MountResource.mountAs())
            .isEqualTo(BetaManagedAgentsS3MountResource.MountAs.READ_ONLY)
        assertThat(betaManagedAgentsS3MountResource.mountPath()).isEqualTo("/mnt/claim")
        assertThat(betaManagedAgentsS3MountResource.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3MountResource.s3Uri())
            .isEqualTo("s3://acme-agents/claims/2291/")
        assertThat(betaManagedAgentsS3MountResource.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3MountResource =
            BetaManagedAgentsS3MountResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1a")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(false)
                .mountAs(BetaManagedAgentsS3MountResource.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsS3MountResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3MountResource),
                jacksonTypeRef<BetaManagedAgentsS3MountResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3MountResource)
            .isEqualTo(betaManagedAgentsS3MountResource)
    }
}
