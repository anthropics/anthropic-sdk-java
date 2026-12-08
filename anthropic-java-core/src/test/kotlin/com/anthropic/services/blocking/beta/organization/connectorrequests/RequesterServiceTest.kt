package com.anthropic.services.blocking.beta.organization.connectorrequests

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RequesterServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val requesterService =
            client.beta().organization().connectorRequests().requesters().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = requesterService.list("directory_connector_id")

        page.response().validate()
    }
}
