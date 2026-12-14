package com.anthropic.services.blocking.beta.organization

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.organization.apikeys.ApiKeyUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ApiKeyServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val apiKeyService =
            client.beta().organization().apiKeys().withOptions { it.putQueryParam("beta", "true") }

        val betaApiKey = apiKeyService.retrieve("api_key_id")

        betaApiKey.validate()
    }

    @Test
    fun update() {
        val apiKeyService =
            client.beta().organization().apiKeys().withOptions { it.putQueryParam("beta", "true") }

        val betaApiKey =
            apiKeyService.update(
                ApiKeyUpdateParams.builder()
                    .apiKeyId("api_key_id")
                    .name("x")
                    .status(ApiKeyUpdateParams.Status.ACTIVE)
                    .build()
            )

        betaApiKey.validate()
    }

    @Test
    fun list() {
        val apiKeyService =
            client.beta().organization().apiKeys().withOptions { it.putQueryParam("beta", "true") }

        val page = apiKeyService.list()

        page.response().validate()
    }

    @Test
    fun delete() {
        val apiKeyService =
            client.beta().organization().apiKeys().withOptions { it.putQueryParam("beta", "true") }

        val betaDeletedApiKey = apiKeyService.delete("api_key_id")

        betaDeletedApiKey.validate()
    }
}
