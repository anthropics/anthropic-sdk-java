package com.anthropic.services.blocking.beta.organization.apps

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ProjectTagKeyServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun retrieve() {
        val projectTagKeyService =
            client.beta().organization().apps().projectTagKeys().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagKey =
            projectTagKeyService.retrieve(
                ProjectTagKeyRetrieveParams.builder()
                    .projectTagKeyId("project_tag_key_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .build()
            )

        betaProjectTagKey.validate()
    }

    @Test
    fun list() {
        val projectTagKeyService =
            client.beta().organization().apps().projectTagKeys().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = projectTagKeyService.list()

        page.response().validate()
    }
}
