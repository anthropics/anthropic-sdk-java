package com.anthropic.services.async.beta.organization.connectors

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class RbacRoleServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val rbacRoleServiceAsync =
            client.beta().organization().connectors().rbacRoles().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = rbacRoleServiceAsync.list("connector_id")

        val page = pageFuture.get()
        page.response().validate()
    }
}
