package com.anthropic.core.http

import com.anthropic.core.RequestOptions
import com.anthropic.core.auth.AccessToken
import com.anthropic.core.auth.AccessTokenProvider
import com.anthropic.core.auth.CachingAccessTokenProvider
import com.anthropic.core.jsonMapper
import com.anthropic.internal.config.CachedTokenData
import com.anthropic.internal.config.CredentialsCache
import com.anthropic.internal.core.http.AuthorizingHttpClient
import com.anthropic.internal.credentials.UserOAuthCredentials
import java.io.ByteArrayInputStream
import java.io.IOException
import java.io.InputStream
import java.io.OutputStream
import java.nio.file.Path
import java.time.Instant
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.Executor
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.atomic.AtomicBoolean
import java.util.concurrent.atomic.AtomicInteger
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.io.TempDir
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

internal class AuthorizingHttpClientTest {

    private val sameThreadExecutor = Executor { it.run() }
    private var openResponseCount = 0

    @BeforeEach
    fun beforeEach() {
        openResponseCount = 0
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestWithAuthorizationHeaderPassesThrough(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider = createTokenProvider("test-token") { requestedForceRefresh.add(it) }
        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = createMockHttpClient(200, executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .putHeader("Authorization", "Bearer existing-token")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(1)
        assertThat(executedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer existing-token")
        assertThat(executedRequests[0].headers.names()).doesNotContain("anthropic-beta")
        assertThat(requestedForceRefresh).isEmpty()
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestWithApiKeyHeaderPassesThrough(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider = createTokenProvider("test-token") { requestedForceRefresh.add(it) }
        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = createMockHttpClient(200, executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .putHeader("X-Api-Key", "sk-existing-key")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(1)
        assertThat(executedRequests[0].headers.values("X-Api-Key"))
            .containsExactly("sk-existing-key")
        assertThat(executedRequests[0].headers.names()).doesNotContain("Authorization")
        assertThat(executedRequests[0].headers.names()).doesNotContain("anthropic-beta")
        assertThat(requestedForceRefresh).isEmpty()
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestWithoutAuthHeadersGetsAuthorizationAdded(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider = createTokenProvider("oauth-token-123") { requestedForceRefresh.add(it) }
        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = createMockHttpClient(200, executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(1)
        assertThat(executedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer oauth-token-123")
        assertThat(executedRequests[0].headers.values("anthropic-beta"))
            .containsExactly("oauth-2025-04-20")
        assertThat(executedRequests[0].headers.names()).doesNotContain("anthropic-workspace-id")
        assertThat(requestedForceRefresh).containsExactly(false)
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun workspaceIdAddedWhenRequestHasNone(async: Boolean) {
        val executedRequests = mutableListOf<HttpRequest>()
        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(createMockHttpClient(200, executedRequests))
                .tokenProvider(createTokenProvider("oauth-token-123"))
                .workspaceId("wrkspc_client")
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(executedRequests[0].headers.values("anthropic-workspace-id"))
            .containsExactly("wrkspc_client")
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestWorkspaceIdWinsOverClientWorkspaceId(async: Boolean) {
        val executedRequests = mutableListOf<HttpRequest>()
        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(createMockHttpClient(200, executedRequests))
                .tokenProvider(createTokenProvider("oauth-token-123"))
                .workspaceId("wrkspc_client")
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .putHeader("anthropic-workspace-id", "wrkspc_request")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(executedRequests[0].headers.values("anthropic-workspace-id"))
            .containsExactly("wrkspc_request")
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401ResponseRetriesWithFreshToken(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider =
            createCountingTokenProvider(listOf("expired-token", "fresh-token")) {
                requestedForceRefresh.add(it)
            }

        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = create401ThenOkHttpClient(executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(2)
        assertThat(executedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer expired-token")
        assertThat(executedRequests[1].headers.values("Authorization"))
            .containsExactly("Bearer fresh-token")
        assertThat(requestedForceRefresh).containsExactly(false, true)
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401UsesTokenAnotherProcessStored(async: Boolean, @TempDir tempDir: Path) {
        val login = SharedLogin(tempDir)
        val client = login.authorizingClient()
        client.execute(login.request, async).close()

        login.renew()
        client.execute(login.request, async).close()

        assertThat(login.calls).containsExactly("200 token-0", "401 token-0", "200 token-1")

        login.revoke()
        client.execute(login.request, async).close()

        assertThat(login.calls.drop(3)).containsExactly("401 token-1", "refresh", "200 token-2")
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401ForStoredTokenTooReturns401AndNextCallRefreshes(
        async: Boolean,
        @TempDir tempDir: Path,
    ) {
        val login = SharedLogin(tempDir)
        val client = login.authorizingClient()
        client.execute(login.request, async).close()
        login.renew()
        login.revoke()

        val statusCodes = List(2) { client.execute(login.request, async).use { it.statusCode() } }

        assertThat(statusCodes).containsExactly(401, 200)
        assertThat(login.calls.drop(1))
            .containsExactly("401 token-0", "401 token-1", "401 token-1", "refresh", "200 token-2")
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun late401ForReplacedTokenDoesNotRefreshAgain(async: Boolean, @TempDir tempDir: Path) {
        val login = SharedLogin(tempDir)
        val client = login.authorizingClient()
        login.revoke()
        login.beforeNextResponse = { client.execute(login.request, async).close() }

        client.execute(login.request, async).close()

        assertThat(login.calls)
            .containsExactly("401 token-0", "refresh", "200 token-1", "401 token-0", "200 token-1")
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun clientsSharingProviderRefreshOnce(async: Boolean, @TempDir tempDir: Path) {
        val login = SharedLogin(tempDir)
        val clients = List(2) { login.authorizingClient() }
        clients.forEach { it.execute(login.request, async).close() }

        login.revoke()
        clients.forEach { it.execute(login.request, async).close() }

        assertThat(login.calls.drop(2))
            .containsExactly("401 token-0", "refresh", "200 token-1", "401 token-0", "200 token-1")
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401WithNonRepeatableBodyDoesNotRetry(async: Boolean) {
        val tokenProvider = createTokenProvider("test-token")
        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = createMockHttpClient(401, executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val nonRepeatableBody =
            object : HttpRequestBody {
                override fun writeTo(outputStream: OutputStream) {}

                override fun contentType(): String = "application/json"

                override fun contentLength(): Long = 0L

                override fun repeatable(): Boolean = false

                override fun close() {}
            }

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .body(nonRepeatableBody)
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(401)
        assertThat(executedRequests).hasSize(1)
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on200ResponseDoesNotRetry(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider = createTokenProvider("test-token") { requestedForceRefresh.add(it) }

        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = createMockHttpClient(200, executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(1)
        assertThat(requestedForceRefresh).containsExactly(false)
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401ResponseRetriesThroughInterceptors(async: Boolean) {
        // The auth layer wraps the interceptors, so its 401-refresh retry re-runs them and they
        // observe the refreshed token.
        val tokenProvider = createCountingTokenProvider(listOf("expired-token", "fresh-token"))
        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = create401ThenOkHttpClient(executedRequests)

        val interceptedRequests = mutableListOf<HttpRequest>()
        val interceptor = Interceptor { client ->
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse {
                    interceptedRequests.add(request)
                    return client.execute(request, requestOptions)
                }

                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> {
                    interceptedRequests.add(request)
                    return client.executeAsync(request, requestOptions)
                }

                override fun close() = client.close()
            }
        }

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(listOf(interceptor).intercept(httpClient))
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(interceptedRequests).hasSize(2)
        assertThat(interceptedRequests[0].headers.values("Authorization"))
            .containsExactly("Bearer expired-token")
        assertThat(interceptedRequests[1].headers.values("Authorization"))
            .containsExactly("Bearer fresh-token")
        response.close()
        assertNoResponseLeaks()
    }

    @Test
    fun closeDelegatesToUnderlyingClient() {
        val closed = AtomicBoolean(false)
        val httpClient =
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = throw UnsupportedOperationException()

                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> = throw UnsupportedOperationException()

                override fun close() {
                    closed.set(true)
                }
            }

        val tokenProvider = createTokenProvider("test-token")

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        authorizingClient.close()

        assertThat(closed.get()).isTrue()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun on401WithRepeatableBodyRetries(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider =
            createCountingTokenProvider(listOf("expired-token", "fresh-token")) {
                requestedForceRefresh.add(it)
            }

        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = create401ThenOkHttpClient(executedRequests)

        val repeatableBody =
            object : HttpRequestBody {
                override fun writeTo(outputStream: OutputStream) {}

                override fun contentType(): String = "application/json"

                override fun contentLength(): Long = 0L

                override fun repeatable(): Boolean = true

                override fun close() {}
            }

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .body(repeatableBody)
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(2)
        assertThat(requestedForceRefresh).containsExactly(false, true)
        response.close()
        assertNoResponseLeaks()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun requestWithNullBodyIsRetryable(async: Boolean) {
        val requestedForceRefresh = mutableListOf<Boolean>()
        val tokenProvider =
            createCountingTokenProvider(listOf("expired-token", "fresh-token")) {
                requestedForceRefresh.add(it)
            }

        val executedRequests = mutableListOf<HttpRequest>()
        val httpClient = create401ThenOkHttpClient(executedRequests)

        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("models")
                .build()

        val response = authorizingClient.execute(request, async)

        assertThat(response.statusCode()).isEqualTo(200)
        assertThat(executedRequests).hasSize(2)
        assertThat(requestedForceRefresh).containsExactly(false, true)
        response.close()
        assertNoResponseLeaks()
    }

    @Test
    fun sendAndContinuationRunInCompletionExecutor() {
        val stepThreadNames =
            executeWithTokenCompletedInThread("token-provider") {
                it.complete(AccessToken("oauth-token-123"))
            }

        assertThat(stepThreadNames)
            .containsExactly("send" to "completion", "continuation" to "completion")
    }

    @Test
    fun continuationRunsInCompletionExecutorWhenTokenFails() {
        val stepThreadNames =
            executeWithTokenCompletedInThread("token-provider") {
                it.completeExceptionally(IOException())
            }

        assertThat(stepThreadNames).containsExactly("continuation" to "completion")
    }

    /**
     * Executes a request with a `completionExecutor` whose thread is named `completion`, and
     * returns each step with the name of the thread it ran in. [completeToken] runs in a new thread
     * named [threadName], after the continuation has been chained, which would otherwise run in the
     * thread that chains it.
     */
    private fun executeWithTokenCompletedInThread(
        threadName: String,
        completeToken: (CompletableFuture<AccessToken>) -> Unit,
    ): List<Pair<String, String>> {
        val completionExecutor = Executors.newSingleThreadExecutor { Thread(it, "completion") }
        val continuationChained = CompletableFuture<Void?>()
        val stepThreadNames = CopyOnWriteArrayList<Pair<String, String>>()
        val tokenProvider =
            object : AccessTokenProvider {
                override fun get(baseUrl: String, rejected: AccessToken?): AccessToken =
                    throw UnsupportedOperationException()

                override fun getAsync(
                    baseUrl: String,
                    rejected: AccessToken?,
                    executor: Executor,
                ): CompletableFuture<AccessToken> {
                    val future = CompletableFuture<AccessToken>()
                    Thread(
                            {
                                continuationChained.join()
                                completeToken(future)
                            },
                            threadName,
                        )
                        .start()
                    return future
                }
            }
        val httpClient =
            object : HttpClient {
                override fun execute(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): HttpResponse = throw UnsupportedOperationException()

                override fun executeAsync(
                    request: HttpRequest,
                    requestOptions: RequestOptions,
                ): CompletableFuture<HttpResponse> {
                    stepThreadNames += "send" to Thread.currentThread().name
                    return CompletableFuture.completedFuture(createMockResponse(200))
                }

                override fun close() {}
            }
        val authorizingClient =
            AuthorizingHttpClient.builder()
                .httpClient(httpClient)
                .tokenProvider(tokenProvider)
                .completionExecutor(completionExecutor)
                .build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("messages")
                .build()

        val continuation =
            authorizingClient.executeAsync(request).handle { _, _ ->
                stepThreadNames += "continuation" to Thread.currentThread().name
            }
        continuationChained.complete(null)
        continuation.get(1, TimeUnit.MINUTES)
        completionExecutor.shutdown()
        return stepThreadNames
    }

    /** A credentials file and a server that accepts only the newest access token. */
    private inner class SharedLogin(tempDir: Path) : HttpClient {
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("https://api.anthropic.com")
                .addPathSegment("models")
                .build()
        val calls = mutableListOf<String>()
        var beforeNextResponse: (() -> Unit)? = null

        private val credentialsCache = CredentialsCache(tempDir.resolve("creds.json"), jsonMapper())
        private val tokenProvider =
            CachingAccessTokenProvider(
                UserOAuthCredentials(credentialsCache, "default", "client_abc", this, jsonMapper())
            )
        private var tokensIssued = 0
        private var acceptedToken: String? = null

        init {
            renew()
        }

        fun authorizingClient(): HttpClient =
            AuthorizingHttpClient.builder()
                .httpClient(this)
                .tokenProvider(tokenProvider)
                .completionExecutor(sameThreadExecutor)
                .build()

        fun renew() =
            credentialsCache.writeRecord(
                CachedTokenData(
                    type = "oauth_token",
                    accessToken = issueToken(),
                    expiresAt = Instant.now().plusSeconds(3600).epochSecond,
                    refreshToken = "refresh-token",
                )
            )

        fun revoke() {
            acceptedToken = null
        }

        private fun issueToken(): String = "token-${tokensIssued++}".also { acceptedToken = it }

        override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse {
            if (request.pathSegments.last() == "token") {
                calls += "refresh"
                return trackClose(
                    createMockResponse(200, """{"access_token": "${issueToken()}"}""")
                )
            }
            beforeNextResponse.also { beforeNextResponse = null }?.invoke()
            val token = request.headers.values("Authorization").single().removePrefix("Bearer ")
            val statusCode = if (token == acceptedToken) 200 else 401
            calls += "$statusCode $token"
            return trackClose(createMockResponse(statusCode))
        }

        override fun executeAsync(
            request: HttpRequest,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            CompletableFuture.completedFuture(execute(request, requestOptions))

        override fun close() {}
    }

    private fun createTokenProvider(
        token: String,
        onGetToken: (Boolean) -> Unit = {},
    ): AccessTokenProvider =
        object : AccessTokenProvider {
            override fun get(baseUrl: String, rejected: AccessToken?): AccessToken {
                onGetToken(rejected != null)
                return AccessToken(token)
            }

            override fun getAsync(
                baseUrl: String,
                rejected: AccessToken?,
                executor: Executor,
            ): CompletableFuture<AccessToken> =
                CompletableFuture.completedFuture(get(baseUrl, rejected))
        }

    private fun createCountingTokenProvider(
        tokens: List<String>,
        onGetToken: (Boolean) -> Unit = {},
    ): AccessTokenProvider {
        val callCount = AtomicInteger(0)
        return object : AccessTokenProvider {
            override fun get(baseUrl: String, rejected: AccessToken?): AccessToken {
                onGetToken(rejected != null)
                val index = callCount.getAndIncrement().coerceAtMost(tokens.size - 1)
                return AccessToken(tokens[index])
            }

            override fun getAsync(
                baseUrl: String,
                rejected: AccessToken?,
                executor: Executor,
            ): CompletableFuture<AccessToken> =
                CompletableFuture.completedFuture(get(baseUrl, rejected))
        }
    }

    private fun createMockHttpClient(
        statusCode: Int,
        executedRequests: MutableList<HttpRequest>,
    ): HttpClient =
        object : HttpClient {
            override fun execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse {
                executedRequests.add(request)
                return trackClose(createMockResponse(statusCode))
            }

            override fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): CompletableFuture<HttpResponse> =
                CompletableFuture.completedFuture(execute(request, requestOptions))

            override fun close() {}
        }

    private fun create401ThenOkHttpClient(executedRequests: MutableList<HttpRequest>): HttpClient {
        val responseCount = AtomicInteger(0)
        return object : HttpClient {
            override fun execute(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): HttpResponse {
                executedRequests.add(request)
                val count = responseCount.incrementAndGet()
                val statusCode = if (count == 1) 401 else 200
                return trackClose(createMockResponse(statusCode))
            }

            override fun executeAsync(
                request: HttpRequest,
                requestOptions: RequestOptions,
            ): CompletableFuture<HttpResponse> =
                CompletableFuture.completedFuture(execute(request, requestOptions))

            override fun close() {}
        }
    }

    private fun createMockResponse(statusCode: Int, body: String = ""): HttpResponse =
        object : HttpResponse {
            override fun statusCode(): Int = statusCode

            override fun headers(): Headers = Headers.builder().build()

            override fun body(): InputStream = ByteArrayInputStream(body.toByteArray())

            override fun close() {}
        }

    private fun trackClose(response: HttpResponse): HttpResponse {
        openResponseCount++
        return object : HttpResponse {
            private var isClosed = false

            override fun statusCode(): Int = response.statusCode()

            override fun headers(): Headers = response.headers()

            override fun body(): InputStream = response.body()

            override fun close() {
                response.close()
                if (isClosed) {
                    return
                }
                openResponseCount--
                isClosed = true
            }
        }
    }

    private fun HttpClient.execute(request: HttpRequest, async: Boolean): HttpResponse =
        if (async) executeAsync(request).get() else execute(request)

    private fun assertNoResponseLeaks() = assertThat(openResponseCount).isEqualTo(0)
}
