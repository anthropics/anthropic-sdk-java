package com.anthropic.services.async.beta.organization.connectorrequests

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RequesterServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val requesterServiceAsync =
            client.beta().organization().connectorRequests().requesters().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = requesterServiceAsync.list("directory_connector_id")

        val page = pageFuture.get()
        page.response().validate()
    }
}
