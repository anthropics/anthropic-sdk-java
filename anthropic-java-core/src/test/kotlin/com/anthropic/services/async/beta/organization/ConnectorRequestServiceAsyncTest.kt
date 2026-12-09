package com.anthropic.services.async.beta.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestApproveParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestDenyParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorRequestServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorRequestServiceAsync =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestFuture =
            connectorRequestServiceAsync.retrieve(
                ConnectorRequestRetrieveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaConnectorRequest = betaConnectorRequestFuture.get()
        betaConnectorRequest.validate()
    }

    @Test
    fun list() {
        val connectorRequestServiceAsync =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = connectorRequestServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun approve() {
        val connectorRequestServiceAsync =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestFuture =
            connectorRequestServiceAsync.approve(
                ConnectorRequestApproveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaConnectorRequest = betaConnectorRequestFuture.get()
        betaConnectorRequest.validate()
    }

    @Test
    fun deny() {
        val connectorRequestServiceAsync =
            client.beta().organization().connectorRequests().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestFuture =
            connectorRequestServiceAsync.deny(
                ConnectorRequestDenyParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .block(true)
                    .build()
            )

        val betaConnectorRequest = betaConnectorRequestFuture.get()
        betaConnectorRequest.validate()
    }
}
