package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorService =
            client.beta().organization().connectors().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnector =
            connectorService.retrieve(
                ConnectorRetrieveParams.builder()
                    .connectorId("connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaConnector.validate()
    }

    @Test
    fun list() {
        val connectorService =
            client.beta().organization().connectors().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = connectorService.list()

        page.response().validate()
    }
}
