package com.anthropic.services.async.beta.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorServiceAsync =
            client.beta().organization().connectors().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorFuture =
            connectorServiceAsync.retrieve(
                ConnectorRetrieveParams.builder()
                    .connectorId("connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaConnector = betaConnectorFuture.get()
        betaConnector.validate()
    }

    @Test
    fun list() {
        val connectorServiceAsync =
            client.beta().organization().connectors().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = connectorServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
