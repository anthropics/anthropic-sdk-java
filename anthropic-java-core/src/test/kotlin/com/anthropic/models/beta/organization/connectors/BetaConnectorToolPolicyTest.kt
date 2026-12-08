package com.anthropic.models.beta.organization.connectors

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaConnectorToolPolicyTest {

    @Test
    fun create() {
        val betaConnectorToolPolicy =
            BetaConnectorToolPolicy.builder()
                .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                .toolName("tool_name")
                .build()

        assertThat(betaConnectorToolPolicy.maxPermission())
            .isEqualTo(BetaConnectorToolPolicy.MaxPermission.ALLOW)
        assertThat(betaConnectorToolPolicy.toolName()).isEqualTo("tool_name")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaConnectorToolPolicy =
            BetaConnectorToolPolicy.builder()
                .maxPermission(BetaConnectorToolPolicy.MaxPermission.ALLOW)
                .toolName("tool_name")
                .build()

        val roundtrippedBetaConnectorToolPolicy =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaConnectorToolPolicy),
                jacksonTypeRef<BetaConnectorToolPolicy>(),
            )

        assertThat(roundtrippedBetaConnectorToolPolicy).isEqualTo(betaConnectorToolPolicy)
    }
}
