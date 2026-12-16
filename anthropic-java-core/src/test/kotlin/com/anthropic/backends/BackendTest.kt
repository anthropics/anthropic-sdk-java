package com.anthropic.backends

import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import java.io.ByteArrayInputStream
import java.io.InputStream
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class BackendTest {

    private class TestResponse : HttpResponse {
        override fun statusCode(): Int = 200

        override fun headers(): Headers = Headers.builder().build()

        override fun body(): InputStream = ByteArrayInputStream(ByteArray(0))

        override fun close() {}
    }

    @Test
    fun prepareResponse_withRequest_callsAnOverrideThatTakesOnlyTheResponse() {
        val response = TestResponse()
        val preparedResponse = TestResponse()
        val responses = mutableListOf<HttpResponse>()
        val backend =
            object : Backend {
                override fun baseUrl(): String = "https://example.com"

                override fun prepareResponse(response: HttpResponse): HttpResponse =
                    preparedResponse.also { responses += response }

                override fun close() {}
            }
        val request =
            HttpRequest.builder().method(HttpMethod.POST).baseUrl(backend.baseUrl()).build()

        assertThat(backend.prepareResponse(request, response)).isSameAs(preparedResponse)
        assertThat(responses).containsExactly(response)
    }
}
