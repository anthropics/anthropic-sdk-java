package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockDeleteParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockRetrieveParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockSetParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ConnectorRequestBlockServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val connectorRequestBlockService =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestBlock =
            connectorRequestBlockService.retrieve(
                ConnectorRequestBlockRetrieveParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .organizationId("organization_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaConnectorRequestBlock.validate()
    }

    @Test
    fun list() {
        val connectorRequestBlockService =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = connectorRequestBlockService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val connectorRequestBlockService =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaDeletedConnectorRequestBlock =
            connectorRequestBlockService.delete(
                ConnectorRequestBlockDeleteParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaDeletedConnectorRequestBlock.validate()
    }

    @Test
    fun set() {
        val connectorRequestBlockService =
            client.beta().organization().connectorRequestBlocks().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaConnectorRequestBlock =
            connectorRequestBlockService.set(
                ConnectorRequestBlockSetParams.builder()
                    .directoryConnectorId("directory_connector_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaConnectorRequestBlock.validate()
    }
}
