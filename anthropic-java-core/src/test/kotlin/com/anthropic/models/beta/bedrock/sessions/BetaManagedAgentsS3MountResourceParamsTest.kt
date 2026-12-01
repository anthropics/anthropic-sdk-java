package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsS3MountResourceParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsS3MountResourceParams =
            BetaManagedAgentsS3MountResourceParams.builder()
                .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(true)
                .build()

        assertThat(betaManagedAgentsS3MountResourceParams.mountAs())
            .isEqualTo(BetaManagedAgentsS3MountResourceParams.MountAs.READ_ONLY)
        assertThat(betaManagedAgentsS3MountResourceParams.mountPath()).isEqualTo("/mnt/claim")
        assertThat(betaManagedAgentsS3MountResourceParams.region()).isEqualTo("us-east-1")
        assertThat(betaManagedAgentsS3MountResourceParams.s3Uri())
            .isEqualTo("s3://acme-agents/claims/2291/")
        assertThat(betaManagedAgentsS3MountResourceParams.description())
            .contains("The documents filed with claim 2291")
        assertThat(betaManagedAgentsS3MountResourceParams.instructions())
            .contains("Cite the file and page for every fact you take from these.")
        assertThat(betaManagedAgentsS3MountResourceParams.isOutput()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsS3MountResourceParams =
            BetaManagedAgentsS3MountResourceParams.builder()
                .mountAs(BetaManagedAgentsS3MountResourceParams.MountAs.READ_ONLY)
                .mountPath("/mnt/claim")
                .region("us-east-1")
                .s3Uri("s3://acme-agents/claims/2291/")
                .description("The documents filed with claim 2291")
                .instructions("Cite the file and page for every fact you take from these.")
                .isOutput(true)
                .build()

        val roundtrippedBetaManagedAgentsS3MountResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsS3MountResourceParams),
                jacksonTypeRef<BetaManagedAgentsS3MountResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsS3MountResourceParams)
            .isEqualTo(betaManagedAgentsS3MountResourceParams)
    }
}
