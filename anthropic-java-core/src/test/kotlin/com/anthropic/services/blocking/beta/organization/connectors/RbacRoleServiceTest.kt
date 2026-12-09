package com.anthropic.services.blocking.beta.organization.connectors

import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClient
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RbacRoleServiceTest {

    private val client =
        AnthropicOkHttpClient.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val rbacRoleService =
            client.beta().organization().connectors().rbacRoles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val page = rbacRoleService.list("connector_id")

        page.response().validate()
    }
}
