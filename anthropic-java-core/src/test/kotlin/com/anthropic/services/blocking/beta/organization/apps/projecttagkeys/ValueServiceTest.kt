package com.anthropic.services.blocking.beta.organization.apps.projecttagkeys

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueCreateParams
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class ValueServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun create() {
        val valueService =
            client.beta().organization().apps().projectTagKeys().values().withOptions {
                it.putQueryParam("beta", "true")
            }

        val betaProjectTagValue =
            valueService.create(
                ValueCreateParams.builder()
                    .projectTagKeyId("project_tag_key_id")
                    .addBeta(AnthropicBeta.COMPUTER_USE_2024_10_22)
                    .value("x")
                    .build()
            )

        betaProjectTagValue.validate()
    }

    @Test
    fun list() {
        val valueService =
            client.beta().organization().apps().projectTagKeys().values().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = valueService.list("project_tag_key_id")

        page.response().validate()
    }
}
