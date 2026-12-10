package com.anthropic.services.async.beta.organization.apps.projects

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projects.tags.TagRetrieveParams
import com.anthropic.models.beta.organization.apps.projects.tags.TagUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TagServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val tagServiceAsync =
            client.beta().organization().apps().projects().tags().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagsFuture =
            tagServiceAsync.retrieve(
                TagRetrieveParams.builder()
                    .claudeProjectId("claude_project_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        val betaProjectTags = betaProjectTagsFuture.get()
        betaProjectTags.validate()
    }

    @Test
    fun update() {
        val tagServiceAsync =
            client.beta().organization().apps().projects().tags().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagsFuture =
            tagServiceAsync.update(
                TagUpdateParams.builder()
                    .claudeProjectId("claude_project_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .tags(
                        TagUpdateParams.Tags.builder()
                            .putAdditionalProperty("foo", JsonValue.from("x"))
                            .build()
                    )
                    .build()
            )

        val betaProjectTags = betaProjectTagsFuture.get()
        betaProjectTags.validate()
    }
}
