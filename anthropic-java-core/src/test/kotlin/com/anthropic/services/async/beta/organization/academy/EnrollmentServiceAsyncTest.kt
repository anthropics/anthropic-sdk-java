package com.anthropic.services.async.beta.organization.academy

import com.anthropic.CompletionExecutorAssertingInterceptor
import com.anthropic.TestServerExtension
import com.anthropic.client.okhttp.AnthropicOkHttpClientAsync
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith

@ExtendWith(TestServerExtension::class)
internal class EnrollmentServiceAsyncTest {

    private val client =
        AnthropicOkHttpClientAsync.builder()
            .baseUrl(TestServerExtension.BASE_URL)
            .addInterceptor(CompletionExecutorAssertingInterceptor())
            .apiKey("my-anthropic-api-key")
            .build()

    @Test
    fun list() {
        val enrollmentServiceAsync =
            client.beta().organization().academy().enrollments().withOptions {
                it.putQueryParam("beta", "true")
            }

        val pageFuture = enrollmentServiceAsync.list()

        val page = pageFuture.get()
        page.response().validate()
    }
}
