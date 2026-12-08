package com.anthropic.services.async.beta.organization

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockDeleteParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockRetrieveParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockSetParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorRequestBlockServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorRequestBlockServiceAsync =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestBlockFuture =
            connectorRequestBlockServiceAsync.retrieve(
                ConnectorRequestBlockRetrieveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaConnectorRequestBlock = betaConnectorRequestBlockFuture.get()
        betaConnectorRequestBlock.validate()
    }

    @Test
    fun list() {
        val connectorRequestBlockServiceAsync =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = connectorRequestBlockServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }

    @Test
    fun delete() {
        val connectorRequestBlockServiceAsync =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaDeletedConnectorRequestBlockFuture =
            connectorRequestBlockServiceAsync.delete(
                ConnectorRequestBlockDeleteParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaDeletedConnectorRequestBlock = betaDeletedConnectorRequestBlockFuture.get()
        betaDeletedConnectorRequestBlock.validate()
    }

    @Test
    fun set() {
        val connectorRequestBlockServiceAsync =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestBlockFuture =
            connectorRequestBlockServiceAsync.set(
                ConnectorRequestBlockSetParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaConnectorRequestBlock = betaConnectorRequestBlockFuture.get()
        betaConnectorRequestBlock.validate()
    }
}
