package com.anthropic.services.async.beta.organization.apps

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ProjectTagKeyServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val projectTagKeyServiceAsync =
            client.beta().organization().apps().projectTagKeys().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagKeyFuture =
            projectTagKeyServiceAsync.retrieve(
                ProjectTagKeyRetrieveParams.builder()
                    .projectTagKeyId("project_tag_key_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaProjectTagKey = betaProjectTagKeyFuture.get()
        betaProjectTagKey.validate()
    }

    @Test
    fun list() {
        val projectTagKeyServiceAsync =
            client.beta().organization().apps().projectTagKeys().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = projectTagKeyServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
