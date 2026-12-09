package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestApproveParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestDenyParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorRequestServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorRequestService =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequest =
            connectorRequestService.retrieve(
                ConnectorRequestRetrieveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaConnectorRequest.validate()
    }

    @Test
    fun list() {
        val connectorRequestService =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = connectorRequestService.list()

        page.response().validate()
    }

    @Test
    fun approve() {
        val connectorRequestService =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequest =
            connectorRequestService.approve(
                ConnectorRequestApproveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaConnectorRequest.validate()
    }

    @Test
    fun deny() {
        val connectorRequestService =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequest =
            connectorRequestService.deny(
                ConnectorRequestDenyParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .block(true)
                    .build()
            )

        betaConnectorRequest.validate()
    }
}
