package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3ObjectResourceParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsS3ObjectResourceParams =
            BetaManagedAgentsS3ObjectResourceParams.builder()
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .description("description")
                .instructions("instructions")
                .build()

        assertThat(betaManagedAgentsS3ObjectResourceParams.mountPath())
            .isEqualTo("/mnt/workspace/report.xlsx")
        assertThat(betaManagedAgentsS3ObjectResourceParams.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3ObjectResourceParams.s3Uri())
            .isEqualTo("s3://acme-agents/templates/report.xlsx")
        assertThat(betaManagedAgentsS3ObjectResourceParams.description()).contains("description")
        assertThat(betaManagedAgentsS3ObjectResourceParams.instructions()).contains("instructions")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3ObjectResourceParams =
            BetaManagedAgentsS3ObjectResourceParams.builder()
                .mountPath("/mnt/workspace/report.xlsx")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/templates/report.xlsx")
                .description("description")
                .instructions("instructions")
                .build()

        val roundtrippedBetaManagedAgentsS3ObjectResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3ObjectResourceParams),
                jacksonTypeRef<BetaManagedAgentsS3ObjectResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3ObjectResourceParams)
            .isEqualTo(betaManagedAgentsS3ObjectResourceParams)
    }
}
