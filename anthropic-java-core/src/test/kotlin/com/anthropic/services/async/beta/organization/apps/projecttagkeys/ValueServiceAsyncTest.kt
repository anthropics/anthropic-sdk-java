package com.anthropic.services.async.beta.organization.apps.projecttagkeys

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueCreateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ValueServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val valueServiceAsync =
            client.beta().organization().apps().projectTagKeys().values().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagValueFuture =
            valueServiceAsync.create(
                ValueCreateParams.builder()
                    .projectTagKeyId("project_tag_key_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .value("x")
                    .build()
            )

        val betaProjectTagValue = betaProjectTagValueFuture.get()
        betaProjectTagValue.validate()
    }

    @Test
    fun list() {
        val valueServiceAsync =
            client.beta().organization().apps().projectTagKeys().values().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = valueServiceAsync.list("project_tag_key_id")

        val page = pageFuture.get()
        page.response().validate()
    }
}
