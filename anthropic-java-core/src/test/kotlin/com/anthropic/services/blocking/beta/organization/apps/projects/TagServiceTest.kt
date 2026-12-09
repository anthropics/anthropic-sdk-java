package com.anthropic.services.blocking.beta.organization.apps.projects

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.core.JsonValue
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projects.tags.TagRetrieveParams
import com.anthropic.models.beta.organization.apps.projects.tags.TagUpdateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class TagServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val tagService =
            client.beta().organization().apps().projects().tags().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTags =
            tagService.retrieve(
                TagRetrieveParams.builder()
                    .claudeProjectId("claude_project_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaProjectTags.validate()
    }

    @Test
    fun update() {
        val tagService =
            client.beta().organization().apps().projects().tags().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTags =
            tagService.update(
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

        betaProjectTags.validate()
    }
}
