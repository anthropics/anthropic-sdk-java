package com.anthropic.core

import com.anthropic.core.auth.AccessToken
import com.anthropic.core.auth.AccessTokenProvider
import com.anthropic.core.auth.CredentialResult
import com.anthropic.core.auth.InMemoryAccessTokenProvider
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpClient
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.Interceptor
import com.anthropic.core.opentelemetry.OpenTelemetryOptions
import java.io.ByteArrayInputStream
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.io.PrintStream
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CountDownLatch
import java.util.concurrent.Executor
import java.util.concurrent.RejectedExecutionException
import java.util.concurrent.TimeUnit
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.api.parallel.Resources
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify

@ExtendWith(MockitoExtension::class)
internal class ClientOptionsTest {

    private val httpClient = mock<HttpClient>()

    @Test
    fun putHeader_canOverwriteDefaultHeader() {
        val clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .putHeader("User-Agent", "My User Agent")
                .build()

        assertThat(clientOptions.headers.values("User-Agent")).containsExactly("My User Agent")
    }

    @Test
    fun openTelemetry_defaultsToNone() {
        val clientOptions = ClientOptions.builder().httpClient(httpClient).build()

        assertThat(clientOptions.openTelemetry).isEqualTo(OpenTelemetryOptions.none())
        assertThat(clientOptions.openTelemetryProviderName).isEqualTo("anthropic")
        assertThat(clientOptions.openTelemetryPlatform()).isEmpty()
    }

    @Test
    fun toBuilder_openTelemetryIsPreserved() {
        val openTelemetry = OpenTelemetryOptions.ofEnabled(false)
        var clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .openTelemetry(openTelemetry)
                .openTelemetryProviderName("aws.bedrock")
                .openTelemetryPlatform("bedrock")
                .build()

        clientOptions = clientOptions.toBuilder().build()

        assertThat(clientOptions.openTelemetry).isEqualTo(openTelemetry)
        assertThat(clientOptions.openTelemetryProviderName).isEqualTo("aws.bedrock")
        assertThat(clientOptions.openTelemetryPlatform()).contains("bedrock")
    }

    @Test
    fun addInterceptor_appendsToInterceptors() {
        val first = Interceptor { it }
        val second = Interceptor { it }

        val clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .addInterceptor(first)
                .addInterceptor(second)
                .build()

        assertThat(clientOptions.interceptors).containsExactly(first, second)
    }

    @Test
    fun completionExecutor_whenNotSetAndAllThreadsAreBusy_runsTaskInSubmittingThread() {
        val clientOptions = ClientOptions.builder().httpClient(httpClient).build()
        val unblock = CountDownLatch(1)
        repeat(64) {
            clientOptions.completionExecutor.execute { unblock.await(1, TimeUnit.MINUTES) }
        }
        var taskThread: Thread? = null

        clientOptions.completionExecutor.execute { taskThread = Thread.currentThread() }

        assertThat(taskThread).isSameAs(Thread.currentThread())
        unblock.countDown()
    }

    @ParameterizedTest
    @CsvSource("OFF,0", "INFO,1", "DEBUG,1")
    @ResourceLock(Resources.SYSTEM_ERR)
    fun completionExecutor_whenNotSetAndAllThreadsAreBusyTwice_logsOnceUnlessLogLevelIsOff(
        logLevel: LogLevel,
        expectedLogCount: Int,
    ) {
        val clientOptions =
            ClientOptions.builder().httpClient(httpClient).logLevel(logLevel).build()
        val unblock = CountDownLatch(1)
        repeat(64) {
            clientOptions.completionExecutor.execute { unblock.await(1, TimeUnit.MINUTES) }
        }
        val originalErr = System.err
        val errContent = ByteArrayOutputStream()
        System.setErr(PrintStream(errContent))

        try {
            clientOptions.completionExecutor.execute {}
            clientOptions.completionExecutor.execute {}
        } finally {
            System.setErr(originalErr)
        }

        assertThat(errContent.toString("UTF-8").lines().filter { "completionExecutor" in it })
            .hasSize(expectedLogCount)
        unblock.countDown()
    }

    @Test
    fun completionExecutor_whenNotSetAndClosed_rejectsTask() {
        val clientOptions = ClientOptions.builder().httpClient(httpClient).build()
        clientOptions.close()

        assertThatThrownBy { clientOptions.completionExecutor.execute {} }
            .isInstanceOf(RejectedExecutionException::class.java)
    }

    @Test
    fun toBuilder_interceptorsArePreserved() {
        val interceptor = Interceptor { it }
        var clientOptions =
            ClientOptions.builder().httpClient(httpClient).addInterceptor(interceptor).build()

        clientOptions = clientOptions.toBuilder().build()

        assertThat(clientOptions.interceptors).containsExactly(interceptor)
    }

    @Test
    fun toBuilder_whenOriginalClientOptionsGarbageCollected_doesNotCloseOriginalClient() {
        var clientOptions = ClientOptions.builder().httpClient(httpClient).build()
        verify(httpClient, never()).close()

        // Overwrite the `clientOptions` variable so that the original `ClientOptions` is GC'd.
        clientOptions = clientOptions.toBuilder().build()
        System.gc()
        Thread.sleep(100)

        verify(httpClient, never()).close()
        // This exists so that `clientOptions` is still reachable.
        assertThat(clientOptions).isEqualTo(clientOptions)
    }

    @Test
    fun interceptorObservesStaticCredentials() {
        // The 1p auth layer wraps the interceptors, so they see the logical credentials.
        val rawHttpClient = FakeHttpClient()
        val interceptedRequests = mutableListOf<HttpRequest>()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .addInterceptor(recordingInterceptor(interceptedRequests))
                .credentials(CredentialResult.Static("sk-test-key"))
                .build()

        clientOptions.httpClient.execute(simpleGetRequest(), RequestOptions.none()).close()

        assertThat(interceptedRequests).hasSize(1)
        assertThat(interceptedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer sk-test-key")
        assertThat(rawHttpClient.requests).hasSize(1)
        assertThat(rawHttpClient.requests[0].headers.values("Authorization"))
            .containsExactly("Bearer sk-test-key")
    }

    @Test
    fun interceptorObservesTokenCredentials() {
        val rawHttpClient = FakeHttpClient()
        val interceptedRequests = mutableListOf<HttpRequest>()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .addInterceptor(recordingInterceptor(interceptedRequests))
                .credentials(CredentialResult.Token(InMemoryAccessTokenProvider("oauth-token-123")))
                .build()

        clientOptions.httpClient.execute(simpleGetRequest(), RequestOptions.none()).close()

        assertThat(interceptedRequests).hasSize(1)
        assertThat(interceptedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer oauth-token-123")
        assertThat(interceptedRequests[0].headers.values("anthropic-beta"))
            .containsExactly("oauth-2025-04-20")
    }

    @Test
    fun tokenProviderReceivesCompletionExecutor() {
        val executors = mutableListOf<Executor>()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(FakeHttpClient())
                .credentials(
                    CredentialResult.Token(
                        object : AccessTokenProvider {
                            override fun get(baseUrl: String, forceRefresh: Boolean): AccessToken =
                                throw UnsupportedOperationException()

                            override fun getAsync(
                                baseUrl: String,
                                forceRefresh: Boolean,
                                executor: Executor,
                            ): CompletableFuture<AccessToken> {
                                executors += executor
                                return CompletableFuture.completedFuture(
                                    AccessToken("oauth-token-123")
                                )
                            }
                        }
                    )
                )
                .build()

        clientOptions.httpClient
            .executeAsync(simpleGetRequest(), RequestOptions.none())
            .get(1, TimeUnit.MINUTES)
            .close()

        assertThat(executors).containsExactly(clientOptions.completionExecutor)
    }

    @Test
    fun interceptorObservesNoAuthHeadersWithoutCredentials() {
        val rawHttpClient = FakeHttpClient()
        val interceptedRequests = mutableListOf<HttpRequest>()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .addInterceptor(recordingInterceptor(interceptedRequests))
                .build()

        clientOptions.httpClient.execute(simpleGetRequest(), RequestOptions.none()).close()

        assertThat(interceptedRequests).hasSize(1)
        assertThat(interceptedRequests[0].headers.names()).doesNotContain("X-Api-Key")
        assertThat(interceptedRequests[0].headers.names()).doesNotContain("Authorization")
    }

    @Test
    fun interceptorCanReplaceCredentials() {
        val rawHttpClient = FakeHttpClient()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .addInterceptor(
                    requestMappingInterceptor {
                        it.toBuilder()
                            .replaceHeaders("Authorization", "Bearer custom-token")
                            .build()
                    }
                )
                .credentials(CredentialResult.Static("original-token"))
                .build()

        clientOptions.httpClient.execute(simpleGetRequest(), RequestOptions.none()).close()

        assertThat(rawHttpClient.requests).hasSize(1)
        assertThat(rawHttpClient.requests[0].headers.values("Authorization"))
            .containsExactly("Bearer custom-token")
    }

    @Test
    fun requestWithAuthHeaderSkipsCredentials() {
        // Headers set at the client or request level are merged before the auth layer, which
        // must not override them.
        val rawHttpClient = FakeHttpClient()
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .credentials(CredentialResult.Static("sk-test-key"))
                .build()

        val request =
            simpleGetRequest().toBuilder().putHeader("X-Api-Key", "sk-existing-key").build()
        clientOptions.httpClient.execute(request, RequestOptions.none()).close()

        assertThat(rawHttpClient.requests).hasSize(1)
        assertThat(rawHttpClient.requests[0].headers.values("X-Api-Key"))
            .containsExactly("sk-existing-key")
        assertThat(rawHttpClient.requests[0].headers.names()).doesNotContain("Authorization")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun toBuilder_credentialsReplaceOriginalCredentials(originalIsStatic: Boolean) {
        val rawHttpClient = FakeHttpClient()
        val original =
            if (originalIsStatic) CredentialResult.Static("sk-test-key")
            else CredentialResult.Token(InMemoryAccessTokenProvider("oauth-token-123"))
        val clientOptions =
            ClientOptions.builder()
                .httpClient(rawHttpClient)
                .credentials(original)
                .build()
                .toBuilder()
                .credentials(CredentialResult.Static("test-token"))
                .build()

        clientOptions.httpClient.execute(simpleGetRequest(), RequestOptions.none()).close()

        assertThat(rawHttpClient.requests).hasSize(1)
        assertThat(rawHttpClient.requests[0].headers.values("Authorization"))
            .containsExactly("Bearer test-token")
    }

    @Test
    fun fromEnv_customHeadersSkipsEmptyHeaderNames() {
        val env =
            mapOf(
                "ANTHROPIC_CUSTOM_HEADERS" to
                    ": empty-name\n   : whitespace-name\nno-colon\nX-Custom-One: first\r\nX-Custom-Two: second"
            )
        val clientOptions = ClientOptions.builder().httpClient(httpClient).fromEnv(env::get).build()

        assertThat(clientOptions.headers.names()).doesNotContain("")
        assertThat(clientOptions.headers.values("X-Custom-One")).containsExactly("first")
        assertThat(clientOptions.headers.values("X-Custom-Two")).containsExactly("second")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun explicitBackendCredentialIgnoresEnvCustomAuthHeaders(fromEnvFirst: Boolean) {
        val rawHttpClient = FakeHttpClient()
        val env =
            mapOf(
                "ANTHROPIC_CUSTOM_HEADERS" to
                    "Authorization: Bearer env-custom-token\nx-api-key: env-custom-key\nX-Trace-Id: trace-123"
            )
        val backendBuilder = com.anthropic.backends.AnthropicBackend.builder()
        val optionsBuilder = ClientOptions.builder().httpClient(rawHttpClient)

        if (fromEnvFirst) {
            optionsBuilder.fromEnv(env::get)
            backendBuilder.apiKey("explicit-api-key")
        } else {
            backendBuilder.apiKey("explicit-api-key")
            optionsBuilder.fromEnv(env::get)
        }

        val backend = backendBuilder.build()
        backend.applyCredentials(rawHttpClient, optionsBuilder)
        val clientOptions = optionsBuilder.build()

        val request = simpleGetRequest().toBuilder().putAllHeaders(clientOptions.headers).build()
        clientOptions.httpClient.execute(request, RequestOptions.none()).close()

        assertThat(rawHttpClient.requests).hasSize(1)
        val sentHeaders = rawHttpClient.requests[0].headers
        assertThat(sentHeaders.values("Authorization")).containsExactly("Bearer explicit-api-key")
        assertThat(sentHeaders.names()).doesNotContain("x-api-key", "X-Api-Key")
        assertThat(sentHeaders.values("X-Trace-Id")).containsExactly("trace-123")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun explicitBuilderPutHeaderStillWinsOverExplicitCredentialAndFromEnv(
        putHeaderBeforeFromEnv: Boolean
    ) {
        val rawHttpClient = FakeHttpClient()
        val env = mapOf("ANTHROPIC_CUSTOM_HEADERS" to "Authorization: Bearer env-custom-token")
        val optionsBuilder = ClientOptions.builder().httpClient(rawHttpClient)

        if (putHeaderBeforeFromEnv) {
            optionsBuilder.putHeader("Authorization", "Bearer caller-header-token")
            optionsBuilder.fromEnv(env::get)
        } else {
            optionsBuilder.fromEnv(env::get)
            optionsBuilder.putHeader("Authorization", "Bearer caller-header-token")
        }

        val backend =
            com.anthropic.backends.AnthropicBackend.builder().apiKey("explicit-key").build()
        backend.applyCredentials(rawHttpClient, optionsBuilder)
        val clientOptions = optionsBuilder.build()

        val request = simpleGetRequest().toBuilder().putAllHeaders(clientOptions.headers).build()
        clientOptions.httpClient.execute(request, RequestOptions.none()).close()

        assertThat(rawHttpClient.requests).hasSize(1)
        assertThat(rawHttpClient.requests[0].headers.values("Authorization"))
            .containsExactly("Bearer caller-header-token")
    }

    private fun recordingInterceptor(requests: MutableList<HttpRequest>): Interceptor =
        requestMappingInterceptor {
            requests.add(it)
            it
        }

    private fun requestMappingInterceptor(onRequest: (HttpRequest) -> HttpRequest): Interceptor =
        Interceptor { client ->
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = client.execute(onRequest(request), requestOptions)

                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> =
                    client.executeAsync(onRequest(request), requestOptions)

                override fun close() = client.close()
            }
        }

    private fun simpleGetRequest(): HttpRequest =
        HttpRequest.builder()
            .method(HttpMethod.GET)
            .baseUrl("https://api.anthropic.com")
            .addPathSegment("v1")
            .addPathSegment("models")
            .build()

    private class FakeHttpClient : HttpClient {
        val requests = mutableListOf<HttpRequest>()

        override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
            requests.add(request)
            return object : HttpResponse {
                override fun statusCode(): Int = 200

                override fun headers(): Headers = Headers.builder().build()

                override fun body(): InputStream = ByteArrayInputStream(ByteArray(0))

                override fun close() {}
            }
        }

        override fun executeAsync(
            request: HttpRequest,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            CompletableFuture.completedFuture(execute(request, requestOptions))

        override fun close() {}
    }
}
