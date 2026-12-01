package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3ObjectResourceTest {

    @Test
    fun create() {
        val betaManagedAgentsS3ObjectResource =
            BetaManagedAgentsS3ObjectResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1c")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description(null)
                .instructions(null)
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        assertThat(betaManagedAgentsS3ObjectResource.id())
            .isEqualTo("sesrsc_011CZkZB2nPq8yVxKdE4wQ1c")
        assertThat(betaManagedAgentsS3ObjectResource.createdAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
        assertThat(betaManagedAgentsS3ObjectResource.description()).isEmpty
        assertThat(betaManagedAgentsS3ObjectResource.instructions()).isEmpty
        assertThat(betaManagedAgentsS3ObjectResource.mountPath())
            .isEqualTo("/mnt/workspace/report.xlsx")
        assertThat(betaManagedAgentsS3ObjectResource.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3ObjectResource.s3Uri())
            .isEqualTo("s3://acme-agents/templates/report.xlsx")
        assertThat(betaManagedAgentsS3ObjectResource.updatedAt())
            .isEqualTo(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3ObjectResource =
            BetaManagedAgentsS3ObjectResource.builder()
                .id("sesrsc_011CZkZB2nPq8yVxKdE4wQ1c")
                .createdAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .description(null)
                .instructions(null)
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .updatedAt(OffsetDateTime.parse("2026-03-15T10:00:00Z"))
                .build()

        val roundtrippedBetaManagedAgentsS3ObjectResource =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3ObjectResource),
                jacksonTypeRef<BetaManagedAgentsS3ObjectResource>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3ObjectResource)
            .isEqualTo(betaManagedAgentsS3ObjectResource)
    }
}
