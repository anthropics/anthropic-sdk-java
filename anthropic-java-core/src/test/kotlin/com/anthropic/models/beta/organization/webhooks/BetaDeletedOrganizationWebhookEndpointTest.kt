package com.anthropic.models.beta.organization.webhooks

import com.anthropic.core.jsonMapper
import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BetaDeletedOrganizationWebhookEndpointTest {

    @Test
    fun create() {
        val betaDeletedOrganizationWebhookEndpoint =
            BetaDeletedOrganizationWebhookEndpoint.builder()
                .id("id")
                .webhookEndpointId("webhook_endpoint_id")
                .build()

        assertThat(betaDeletedOrganizationWebhookEndpoint.id()).isEqualTo("id")
        assertThat(betaDeletedOrganizationWebhookEndpoint.webhookEndpointId())
            .isEqualTo("webhook_endpoint_id")
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val betaDeletedOrganizationWebhookEndpoint =
            BetaDeletedOrganizationWebhookEndpoint.builder()
                .id("id")
                .webhookEndpointId("webhook_endpoint_id")
                .build()

        val roundtrippedBetaDeletedOrganizationWebhookEndpoint =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(betaDeletedOrganizationWebhookEndpoint),
                jacksonTypeRef<BetaDeletedOrganizationWebhookEndpoint>(),
            )

        assertThat(roundtrippedBetaDeletedOrganizationWebhookEndpoint)
            .isEqualTo(betaDeletedOrganizationWebhookEndpoint)
    }
}
