package com.anthropic.models.beta.webhooks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaWebhookDeploymentPausedEventDataTest {

    @Test
    fun create() {
        val betaWebhookDeploymentPausedEventData =
            BetaWebhookDeploymentPausedEventData.builder()
                .id("id")
                .deploymentId("deployment_id")
                .organizationId("organization_id")
                .workspaceId("workspace_id")
                .build()

        assertThat(betaWebhookDeploymentPausedEventData.id()).isEqualTo("id")
        assertThat(betaWebhookDeploymentPausedEventData.deploymentId()).isEqualTo("deployment_id")
        assertThat(betaWebhookDeploymentPausedEventData.organizationId())
            .isEqualTo("organization_id")
        assertThat(betaWebhookDeploymentPausedEventData.workspaceId()).isEqualTo("workspace_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaWebhookDeploymentPausedEventData =
            BetaWebhookDeploymentPausedEventData.builder()
                .id("id")
                .deploymentId("deployment_id")
                .organizationId("organization_id")
                .workspaceId("workspace_id")
                .build()

        val roundtrippedBetaWebhookDeploymentPausedEventData =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaWebhookDeploymentPausedEventData),
                jacksonTypeRef<BetaWebhookDeploymentPausedEventData>(),
            )

        assertThat(roundtrippedBetaWebhookDeploymentPausedEventData)
            .isEqualTo(betaWebhookDeploymentPausedEventData)
    }
}
