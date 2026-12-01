package com.anthropic.models.beta.bedrock.sessions

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaManagedAgentsSandboxPathResourceParamsTest {

    @Test
    fun create() {
        val betaManagedAgentsSandboxPathResourceParams =
            BetaManagedAgentsSandboxPathResourceParams.builder()
                .path("/opt/reference-data")
                .description("Rate tables for 2026")
                .instructions("instructions")
                .isOutput(true)
                .build()

        assertThat(betaManagedAgentsSandboxPathResourceParams.path())
            .isEqualTo("/opt/reference-data")
        assertThat(betaManagedAgentsSandboxPathResourceParams.description())
            .contains("Rate tables for 2026")
        assertThat(betaManagedAgentsSandboxPathResourceParams.instructions())
            .contains("instructions")
        assertThat(betaManagedAgentsSandboxPathResourceParams.isOutput()).contains(true)
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaManagedAgentsSandboxPathResourceParams =
            BetaManagedAgentsSandboxPathResourceParams.builder()
                .path("/opt/reference-data")
                .description("Rate tables for 2026")
                .instructions("instructions")
                .isOutput(true)
                .build()

        val roundtrippedBetaManagedAgentsSandboxPathResourceParams =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaManagedAgentsSandboxPathResourceParams),
                jacksonTypeRef<BetaManagedAgentsSandboxPathResourceParams>(),
            )

        assertThat(roundtrippedBetaManagedAgentsSandboxPathResourceParams)
            .isEqualTo(betaManagedAgentsSandboxPathResourceParams)
    }
}
