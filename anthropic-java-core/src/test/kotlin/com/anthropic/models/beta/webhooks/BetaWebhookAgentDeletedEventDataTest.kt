package com.anthropic.models.beta.webhooks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebhookAgentDeletedEventDataTest {

    @Test
    fun create() {
        val betaWebhookAgentDeletedEventData =
            BetaWebhookAgentDeletedEventData.builder()
                .id("id")
                .agentId("agent_id")
                .organizationId("organization_id")
                .workspaceId("workspace_id")
                .build()

        assertThat(betaWebhookAgentDeletedEventData.id()).isEqualTo("id")
        assertThat(betaWebhookAgentDeletedEventData.agentId()).isEqualTo("agent_id")
        assertThat(betaWebhookAgentDeletedEventData.organizationId()).isEqualTo("organization_id")
        assertThat(betaWebhookAgentDeletedEventData.workspaceId()).isEqualTo("workspace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWebhookAgentDeletedEventData =
            BetaWebhookAgentDeletedEventData.builder()
                .id("id")
                .agentId("agent_id")
                .organizationId("organization_id")
                .workspaceId("workspace_id")
                .build()

        val roundtrippedBetaWebhookAgentDeletedEventData =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebhookAgentDeletedEventData),
                jacksonTypeRef<BetaWebhookAgentDeletedEventData>(),
            )

        assertThat(roundtrippedBetaWebhookAgentDeletedEventData)
            .isEqualTo(betaWebhookAgentDeletedEventData)
    }
}
