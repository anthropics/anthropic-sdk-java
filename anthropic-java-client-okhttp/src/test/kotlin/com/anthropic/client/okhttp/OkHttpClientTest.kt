package com.anthropic.client.okhttp

import com.anthropic.backends.Backend
import com.anthropic.core.RequestOptions
import com.anthropic.core.Timeout
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpRequestBody
import com.anthropic.core.http.HttpResponse
import com.anthropic.errors.AnthropicIoException
import com.github.tomakehurst.wiremock.client.WireMock.*
import com.github.tomakehurst.wiremock.http.Fault
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import java.io.BufferedReader
import java.io.DataInputStream
import java.io.IOException
import java.io.InputStreamReader
import java.io.OutputStream
import java.net.ConnectException
import java.net.InetAddress
import java.net.InetSocketAddress
import java.net.Proxy
import java.net.ServerSocket
import java.net.Socket
import java.net.URI
import java.time.Duration
import java.util.concurrent.ConcurrentLinkedQueue
import java.util.concurrent.CountDownLatch
import java.util.concurrent.ExecutionException
import java.util.concurrent.Executors
import java.util.concurrent.TimeUnit
import java.util.concurrent.TimeoutException
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference
import kotlin.concurrent.thread
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.DynamicTest
import org.junit.jupiter.api.DynamicTest.dynamicTest
import org.junit.jupiter.api.RepeatedTest
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.TestFactory
import org.junit.jupiter.api.assertTimeoutPreemptively
import org.junit.jupiter.api.condition.EnabledOnOs
import org.junit.jupiter.api.condition.OS
import org.junit.jupiter.api.parallel.ResourceLock

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class OkHttpClientTest {

    private class TestBackend(
        private val baseUrl: String,
        private val onPrepareResponse: (HttpResponse) -> HttpResponse = { it },
    ) : Backend {
        override fun baseUrl(): String = baseUrl

        override fun prepareResponse(response: HttpResponse): HttpResponse =
            onPrepareResponse(response)

        override fun close() {}
    }

    private lateinit var baseUrl: String
    private lateinit var httpClient: OkHttpClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        baseUrl = wmRuntimeInfo.httpBaseUrl
        httpClient = OkHttpClient.builder().backend(TestBackend(baseUrl)).build()
    }

    @Test
    fun execute_percentEncodesPathSegments() {
        stubFor(get(anyUrl()).willReturn(ok()))
        val charsToEncode = " \"#%/<>?[\\]^`{|}é"
        val charsToKeep = "-._~!$&'()*+,;=:@"
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl(baseUrl)
                .addPathSegments(charsToEncode, charsToKeep)
                .build()

        httpClient.execute(request).close()

        verify(
            getRequestedFor(
                urlEqualTo("/%20%22%23%25%2F%3C%3E%3F%5B%5C%5D%5E%60%7B%7C%7D%C3%A9/$charsToKeep")
            )
        )
    }

    @TestFactory
    fun whenAHeaderValueIsInvalid_namesTheHeaderAndNotTheValue(): List<DynamicTest> =
        listOf("\n", "\r\n", "\nX-Other: 1", "\u007f", "é").map { suffix ->
            dynamicTest(suffix.map(Char::code).toString()) {
                val request =
                    HttpRequest.builder()
                        .method(HttpMethod.GET)
                        .baseUrl(baseUrl)
                        .putHeader("X-Key", "made-up-secret$suffix")
                        .build()
                val message =
                    "The value of the `X-Key` header contains a line break or another invalid character at index 14"

                assertThatThrownBy { httpClient.execute(request) }
                    .isInstanceOf(IllegalArgumentException::class.java)
                    .hasMessage(message)
                    .hasNoCause()
                assertThatThrownBy { httpClient.executeAsync(request) }
                    .isInstanceOf(IllegalArgumentException::class.java)
                    .hasMessage(message)
                    .hasNoCause()
            }
        }

    @Test
    fun execute_sendsAHeaderValueWithTabsSpacesAndPunctuation() {
        stubFor(get(anyUrl()).willReturn(ok()))
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl(baseUrl)
                .putHeader("X-Key", "a\tb c~")
                .build()

        httpClient.execute(request).close()

        verify(getRequestedFor(anyUrl()).withHeader("X-Key", equalTo("a\tb c~")))
    }

    @Test
    fun whenTheConnectionIsRefused_namesTheHostAndTheInnermostCause() {
        Socket().use { neverListens ->
            neverListens.bind(InetSocketAddress("127.0.0.1", 0))
            val host = "127.0.0.1:${neverListens.localPort}"
            val request =
                HttpRequest.builder().method(HttpMethod.GET).baseUrl("http://$host").build()
            val message =
                "Connection to $host failed: java.net.ConnectException: Connection refused"

            assertThatThrownBy { httpClient.execute(request) }
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessageStartingWith(message)
                .hasCauseInstanceOf(ConnectException::class.java)
            assertThatThrownBy { httpClient.executeAsync(request).get(10, TimeUnit.SECONDS) }
                .cause()
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessageStartingWith(message)
                .hasCauseInstanceOf(ConnectException::class.java)
        }
    }

    @Test
    fun serviceUnavailableWithZeroRetryAfter_isReturnedWithoutReplayingThePost() {
        stubFor(
            post(anyUrl())
                .willReturn(
                    serviceUnavailable()
                        .withHeader("Retry-After", "0")
                        .withHeader("X-Should-Retry", "false")
                        .withBody("busy")
                )
        )
        val request = HttpRequest.builder().method(HttpMethod.POST).baseUrl(baseUrl).build()

        httpClient.execute(request).use { response ->
            assertThat(response.statusCode()).isEqualTo(503)
            assertThat(response.headers().values("Retry-After")).containsExactly("0")
            assertThat(response.headers().values("X-Should-Retry")).containsExactly("false")
            assertThat(response.body().readBytes().decodeToString()).isEqualTo("busy")
        }
        verify(1, postRequestedFor(anyUrl()))

        httpClient.executeAsync(request).get(10, TimeUnit.SECONDS).use { response ->
            assertThat(response.statusCode()).isEqualTo(503)
            assertThat(response.headers().values("Retry-After")).containsExactly("0")
        }
        verify(2, postRequestedFor(anyUrl()))
    }

    @Test
    fun execute_whenOneIpVersionCannotConnect_usesTheOtherAndReusesTheConnection(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        stubFor(post(anyUrl()).willReturn(ok()))
        val httpClient = httpClient.toBuilder().dns(FakeDns(UNREACHABLE_IPV6, "127.0.0.1")).build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("http://localhost:${wmRuntimeInfo.httpPort}")
                .build()

        repeat(2) { httpClient.execute(request).close() }

        verify(2, postRequestedFor(anyUrl()))
        assertThat(httpClient.okHttpClient.connectionPool.connectionCount()).isEqualTo(1)
    }

    @Test
    fun execute_whenOneIpVersionCannotConnectAndTheOtherDropsTheRequest_doesNotResendIt(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        stubFor(
            post(anyUrl())
                .inScenario("drop")
                .willReturn(aResponse().withFault(Fault.EMPTY_RESPONSE))
                .willSetStateTo("dropped")
        )
        stubFor(post(anyUrl()).inScenario("drop").whenScenarioStateIs("dropped").willReturn(ok()))
        val httpClient = httpClient.toBuilder().dns(FakeDns(UNREACHABLE_IPV6, "127.0.0.1")).build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl("http://localhost:${wmRuntimeInfo.httpPort}")
                .build()

        assertThatThrownBy { httpClient.execute(request) }
            .isInstanceOf(AnthropicIoException::class.java)
        verify(1, postRequestedFor(anyUrl()))

        // OkHttp now tries that address last.
        assertThat(httpClient.execute(request).statusCode()).isEqualTo(200)
    }

    @Test
    fun execute_whenARedirectCannotConnect_doesNotResendTheRequest(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        Socket().use { neverListens ->
            neverListens.bind(InetSocketAddress("127.0.0.1", 0))
            stubFor(
                post(anyUrl())
                    .willReturn(temporaryRedirect("http://localhost:${neverListens.localPort}"))
            )
            val httpClient =
                httpClient.toBuilder().dns(FakeDns("127.0.0.1", UNREACHABLE_IPV6)).build()
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl("http://localhost:${wmRuntimeInfo.httpPort}")
                    .build()

            assertThatThrownBy { httpClient.execute(request) }
                .isInstanceOf(AnthropicIoException::class.java)

            verify(1, postRequestedFor(anyUrl()))
        }
    }

    @TestFactory
    fun execute_whenTheHostHasOneIpVersionOrAProxy_connectsOnce(): List<DynamicTest> =
        listOf(
                FakeDns("127.0.0.1") to null,
                FakeDns("127.0.0.1", UNREACHABLE_IPV6) to "proxy.example.com",
            )
            .map { (dns, proxyHost) ->
                dynamicTest(proxyHost ?: "one IP version") {
                    Socket().use { neverListens ->
                        neverListens.bind(InetSocketAddress("127.0.0.1", 0))
                        val port = neverListens.localPort
                        val proxy =
                            proxyHost?.let {
                                Proxy(Proxy.Type.HTTP, InetSocketAddress.createUnresolved(it, port))
                            }
                        val httpClient = httpClient.toBuilder().dns(dns).proxy(proxy).build()
                        val request =
                            HttpRequest.builder()
                                .method(HttpMethod.GET)
                                .baseUrl("http://localhost:$port")
                                .build()

                        assertThatThrownBy { httpClient.execute(request) }
                            .isInstanceOf(AnthropicIoException::class.java)

                        assertThat(dns.lookups).isEqualTo(1)
                    }
                }
            }

    @Test
    fun execute_whenTheThreadIsInterrupted_doesNotTryTheOtherIpVersion(
        wmRuntimeInfo: WireMockRuntimeInfo
    ) {
        val dns = FakeDns(UNREACHABLE_IPV6, "127.0.0.1")
        val httpClient = httpClient.toBuilder().dns(dns).build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl("http://localhost:${wmRuntimeInfo.httpPort}")
                .build()

        Thread.currentThread().interrupt()
        val failure = runCatching { httpClient.execute(request) }.exceptionOrNull()
        Thread.interrupted()

        assertThat(failure).isNotNull()
        assertThat(dns.lookups).isEqualTo(1)
    }

    @Test
    @EnabledOnOs(OS.LINUX) // Elsewhere, 127.0.0.2 isn't a local address.
    fun execute_afterAnAddressDropsARequest_triesTheNextAddress() {
        ServerSocket(0, 1, InetAddress.getByName("127.0.0.1")).use { dropsRequests ->
            ServerSocket(dropsRequests.localPort, 1, InetAddress.getByName("127.0.0.2")).use {
                server ->
                dropsRequests.soTimeout = 10_000
                server.soTimeout = 10_000
                val httpClient =
                    httpClient.toBuilder().dns(FakeDns("127.0.0.1", "127.0.0.2")).build()
                val request =
                    HttpRequest.builder()
                        .method(HttpMethod.GET)
                        .baseUrl("http://localhost:${server.localPort}")
                        .build()
                val droppedResponse = httpClient.executeAsync(request)
                dropsRequests.accept().use { it.getInputStream().read() }
                assertThatThrownBy { droppedResponse.get(10, TimeUnit.SECONDS) }
                    .hasCauseInstanceOf(AnthropicIoException::class.java)

                val response = httpClient.executeAsync(request)

                server.accept().use { response.cancel(true) }
            }
        }
    }

    @TestFactory
    fun execute_whenTheConnectionFails_namesOnlyTheHostAndPortOfTheUrl(): List<DynamicTest> =
        listOf(
                "https://user:password@example.com" to "example.com",
                "https://example.com:443" to "example.com",
                "https://example.com:8443" to "example.com:8443",
                "http://[::1]:8080" to "[::1]:8080",
                "http://under_score:8080" to "under_score:8080",
            )
            .map { (baseUrl, host) ->
                dynamicTest(baseUrl) {
                    Socket().use { neverListens ->
                        neverListens.bind(InetSocketAddress("127.0.0.1", 0))
                        // The request goes to a proxy that refuses it, so it never leaves the
                        // machine.
                        val refusingProxy = Proxy(Proxy.Type.HTTP, neverListens.localSocketAddress)
                        val request =
                            HttpRequest.builder()
                                .method(HttpMethod.GET)
                                .baseUrl(baseUrl)
                                .addPathSegment("path")
                                .putQueryParam("key", "value")
                                .build()

                        assertThatThrownBy {
                                httpClient.toBuilder().proxy(refusingProxy).build().execute(request)
                            }
                            .hasMessageStartingWith(
                                "Connection to $host failed: java.net.ConnectException"
                            )
                    }
                }
            }

    @TestFactory
    fun execute_whenATimeoutRunsOut_namesTheHostAndOnlyTheRequestTimeout(): List<DynamicTest> =
        listOf(
                // The read timeout defaults to the request timeout, and then either can run out
                // first.
                Timeout.builder().request(Duration.ofMillis(100)).read(Duration.ofMinutes(1)) to
                    "timed out after 0.1s",
                Timeout.builder().request(Duration.ofSeconds(1)).read(Duration.ofMinutes(1)) to
                    "timed out after 1s",
                Timeout.builder().read(Duration.ofMillis(100)) to "timed out",
            )
            .map { (timeout, outcome) ->
                dynamicTest(outcome) {
                    ServerSocket(0).use { silentServer ->
                        val host = "127.0.0.1:${silentServer.localPort}"
                        val request =
                            HttpRequest.builder()
                                .method(HttpMethod.GET)
                                .baseUrl("http://$host")
                                .build()
                        val requestOptions =
                            RequestOptions.builder().timeout(timeout.build()).build()

                        assertThatThrownBy { httpClient.execute(request, requestOptions) }
                            .isInstanceOf(AnthropicIoException::class.java)
                            .hasMessage("Request to $host $outcome")
                    }
                }
            }

    @Test
    fun execute_whenTheThreadIsInterrupted_doesNotSayThatTheRequestTimedOut() {
        ServerSocket(0).use { silentServer ->
            val host = "127.0.0.1:${silentServer.localPort}"
            val request =
                HttpRequest.builder().method(HttpMethod.GET).baseUrl("http://$host").build()

            assertThatThrownBy {
                    Thread.currentThread().interrupt()
                    try {
                        httpClient.execute(request)
                    } finally {
                        Thread.interrupted()
                    }
                }
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessageStartingWith("Connection to $host failed: ")
        }
    }

    @Test
    fun whenTheRequestBodyFailsToProduceItsContent_doesNotBlameTheConnection() {
        val thrownByTheBody = IOException("Stream closed")
        val body = requestBody { throw thrownByTheBody }
        val request =
            HttpRequest.builder().method(HttpMethod.POST).baseUrl(baseUrl).body(body).build()

        assertThatThrownBy { httpClient.execute(request) }
            .isInstanceOf(AnthropicIoException::class.java)
            .hasMessage("Request failed")
            .cause()
            .isSameAs(thrownByTheBody)
        assertThatThrownBy { httpClient.executeAsync(request).get(10, TimeUnit.SECONDS) }
            .cause()
            .isInstanceOf(AnthropicIoException::class.java)
            .hasMessage("Request failed")
            .cause()
            .isSameAs(thrownByTheBody)
    }

    @Test
    fun execute_whenWritingTheRequestBodyToTheConnectionTimesOut_saysThatTheRequestTimedOut() {
        ServerSocket(0).use { silentServer ->
            val host = "127.0.0.1:${silentServer.localPort}"
            val endlessBody = requestBody { outputStream ->
                while (true) outputStream.write(ByteArray(65536))
            }
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl("http://$host")
                    .body(endlessBody)
                    .build()
            val writeTimeout = Timeout.builder().write(Duration.ofMillis(100)).build()

            assertThatThrownBy {
                    httpClient.execute(
                        request,
                        RequestOptions.builder().timeout(writeTimeout).build(),
                    )
                }
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessage("Request to $host timed out")
        }
    }

    @TestFactory
    fun limitsTheWholeCallUnlessItIsAStreamWithNoRequestTimeout(): List<DynamicTest> {
        val oneSecond = Duration.ofSeconds(1)
        val default = Timeout.default()
        val stream = STREAM_CONTENT_TYPES.first()
        return listOf(
                Triple(stream, default, Duration.ZERO),
                Triple(stream, Timeout.builder().read(oneSecond).build(), Duration.ZERO),
                Triple(stream, Timeout.builder().request(oneSecond).build(), oneSecond),
                Triple("application/json", default, default.request()),
            )
            .map { (accept, timeout, callTimeout) ->
                dynamicTest("$accept with $timeout") {
                    stubFor(get(anyUrl()).willReturn(ok().withFixedDelay(5000)))
                    val request =
                        HttpRequest.builder()
                            .method(HttpMethod.GET)
                            .baseUrl(baseUrl)
                            .putHeader("Accept", accept)
                            .build()

                    val future =
                        httpClient.executeAsync(
                            request,
                            RequestOptions.builder().timeout(timeout).build(),
                        )
                    val call = httpClient.okHttpClient.dispatcher.runningCalls().last()
                    future.cancel(true)

                    assertThat(call.timeout().timeoutNanos()).isEqualTo(callTimeout.toNanos())
                }
            }
    }

    @Test
    fun streamIdleTimeout_doesNotLimitTheWaitForTheHeaders() {
        stubFor(
            get(anyUrl()).willReturn(ok("ab").withFixedDelay(600).withChunkedDribbleDelay(2, 2000))
        )
        val okHttpClient =
            httpClient.okHttpClient.newBuilder().streamIdleTimeout(Duration.ofMillis(200)).build()
        val request = okhttp3.Request.Builder().url(baseUrl).build()

        okHttpClient.newCall(request).execute().use { response ->
            assertThatThrownBy { response.body?.string() }.isInstanceOf(IOException::class.java)
        }
    }

    @TestFactory
    fun executeAsync_printsTheTextOfTheInnermostCauseOnlyIfItIsAnIOException(
        wmRuntimeInfo: WireMockRuntimeInfo
    ): List<DynamicTest> =
        listOf(
                IOException("Write failed", IllegalStateException("made-up-secret")) to
                    "java.lang.IllegalStateException",
                // OkHttp reports this one as an `IOException` that quotes and suppresses it.
                IllegalStateException("made-up-secret") to "java.lang.IllegalStateException",
                IOException("Write failed").apply { addSuppressed(IOException("Close failed")) } to
                    "java.io.IOException: Write failed",
            )
            .map { (thrownWhileConnecting, cause) ->
                dynamicTest("$thrownWhileConnecting prints $cause") {
                    stubFor(get(anyUrl()).willReturn(status(407)))
                    val httpClient =
                        httpClient
                            .toBuilder()
                            .proxy(
                                Proxy(
                                    Proxy.Type.HTTP,
                                    InetSocketAddress("127.0.0.1", wmRuntimeInfo.httpPort),
                                )
                            )
                            .proxyAuthenticator { _, _, _ -> throw thrownWhileConnecting }
                            .build()
                    val request =
                        HttpRequest.builder()
                            .method(HttpMethod.GET)
                            .baseUrl("http://example.com")
                            .build()

                    assertThatThrownBy {
                            httpClient.executeAsync(request).get(10, TimeUnit.SECONDS)
                        }
                        .cause()
                        .isInstanceOf(AnthropicIoException::class.java)
                        .hasMessage("Connection to example.com failed: $cause")
                }
            }

    @Test
    fun whenTheCausesFormALoop_namesTheLastCauseBeforeTheLoop(wmRuntimeInfo: WireMockRuntimeInfo) {
        stubFor(get(anyUrl()).willReturn(status(407)))
        val thrownWhileConnecting = IOException("Write failed")
        val lastBeforeTheLoop = IOException("Close failed")
        thrownWhileConnecting.initCause(lastBeforeTheLoop)
        lastBeforeTheLoop.initCause(thrownWhileConnecting)
        val httpClient =
            httpClient
                .toBuilder()
                .proxy(
                    Proxy(Proxy.Type.HTTP, InetSocketAddress("127.0.0.1", wmRuntimeInfo.httpPort))
                )
                .proxyAuthenticator { _, _, _ -> throw thrownWhileConnecting }
                .build()
        val request =
            HttpRequest.builder().method(HttpMethod.GET).baseUrl("http://example.com").build()
        val message = "Connection to example.com failed: java.io.IOException: Close failed"

        assertTimeoutPreemptively(Duration.ofSeconds(10)) {
            assertThatThrownBy { httpClient.execute(request) }
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessage(message)
            assertThatThrownBy { httpClient.executeAsync(request).get() }
                .cause()
                .isInstanceOf(AnthropicIoException::class.java)
                .hasMessage(message)
        }
    }

    @Test
    fun execute_followsRedirectsUnlessFollowRedirectsIsFalse() {
        stubFor(
            post(urlPathEqualTo("/something"))
                .willReturn(aResponse().withStatus(307).withHeader("Location", "/elsewhere"))
        )
        stubFor(post(urlPathEqualTo("/elsewhere")).willReturn(ok()))
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl(baseUrl)
                .addPathSegment("something")
                .build()

        val followed = httpClient.execute(request)
        val notFollowed =
            httpClient.execute(request, RequestOptions.builder().followRedirects(false).build())

        assertThat(followed.statusCode()).isEqualTo(200)
        assertThat(notFollowed.statusCode()).isEqualTo(307)
    }

    @Test
    fun execute_percentEncodesSlashButNotColonOrAtInAPathSegment() {
        stubFor(post(anyUrl()).willReturn(ok()))
        val request =
            HttpRequest.builder()
                .method(HttpMethod.POST)
                .baseUrl(baseUrl)
                .addPathSegments(
                    "arn:aws:bedrock:us-east-1:123456789012:inference-profile/a:0",
                    "claude-sonnet-4-5@20250929:rawPredict",
                )
                .build()

        httpClient.execute(request).close()

        verify(
            postRequestedFor(
                urlEqualTo(
                    "/arn:aws:bedrock:us-east-1:123456789012:inference-profile%2Fa:0" +
                        "/claude-sonnet-4-5@20250929:rawPredict"
                )
            )
        )
    }

    @Test
    fun executeAndExecuteAsync_whenTheBackendOverridesOnlyOneArgumentPrepareRequest_callIt() {
        stubFor(get(anyUrl()).willReturn(ok()))
        val client =
            OkHttpClient.builder()
                .backend(
                    object : Backend {
                        override fun baseUrl(): String = baseUrl

                        override fun prepareRequest(request: HttpRequest): HttpRequest =
                            request.toBuilder().addPathSegment("prepared").build()

                        override fun close() {}
                    }
                )
                .build()
        val request =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl(baseUrl)
                .addPathSegment("original")
                .build()

        client.execute(request).close()
        client.executeAsync(request).get().close()

        verify(2, getRequestedFor(urlEqualTo("/original/prepared")))
    }

    @Test
    fun executeAsync_whenFutureCancelled_cancelsUnderlyingCall() {
        val dispatcherExecutorService = Executors.newSingleThreadExecutor()
        val httpClient =
            httpClient.toBuilder().dispatcherExecutorService(dispatcherExecutorService).build()
        val futureCancelled = CountDownLatch(1)
        dispatcherExecutorService.execute { futureCancelled.await() }
        val responseFuture =
            httpClient.executeAsync(
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(baseUrl)
                    .addPathSegment("something")
                    .build()
            )
        val call = httpClient.okHttpClient.dispatcher.runningCalls().single()

        responseFuture.cancel(false)
        futureCancelled.countDown()
        dispatcherExecutorService.shutdown()

        // Should have cancelled the underlying call
        assertThat(call.isCanceled()).isTrue()
    }

    @Test
    fun executeAsync_whenResponseArrivesAfterFutureIsDone_closesResponse() {
        stubFor(post(urlPathEqualTo("/something")).willReturn(ok("body")))
        val dispatcherExecutorService = Executors.newSingleThreadExecutor()
        val httpClient =
            httpClient.toBuilder().dispatcherExecutorService(dispatcherExecutorService).build()
        val futureDone = CountDownLatch(1)
        dispatcherExecutorService.execute { futureDone.await() }
        val responseFuture =
            httpClient.executeAsync(
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(baseUrl)
                    .addPathSegment("something")
                    .build()
            )

        responseFuture.completeExceptionally(TimeoutException())
        futureDone.countDown()

        dispatcherExecutorService.shutdown()
        assertThat(dispatcherExecutorService.awaitTermination(1, TimeUnit.MINUTES)).isTrue()
        val connectionPool = httpClient.okHttpClient.connectionPool
        assertThat(connectionPool.connectionCount()).isEqualTo(1)
        assertThat(connectionPool.idleConnectionCount()).isEqualTo(1)
    }

    @Test
    fun close_whileAnotherThreadIsBlockedReading_unblocksTheRead() {
        withLocalHttpServer { server, client ->
            val response = client.execute(server.request("hang"))
            val body = response.body()
            DataInputStream(body).readFully(ByteArray(FIRST_CHUNK.length))
            val readResult = AtomicReference<Any?>()
            val readerDone = CountDownLatch(1)
            val reader =
                thread(isDaemon = true) {
                    readResult.set(
                        try {
                            body.read()
                        } catch (e: Throwable) {
                            e
                        }
                    )
                    readerDone.countDown()
                }
            awaitBlockedInSocketRead(reader)

            val closeStartedNanos = System.nanoTime()
            response.close()

            assertThat(System.nanoTime() - closeStartedNanos)
                .isLessThan(TimeUnit.SECONDS.toNanos(5))
            assertThat(readerDone.await(10, TimeUnit.SECONDS)).isTrue()
            assertThat(readResult.get()).isInstanceOf(IOException::class.java)
            // The canceled connection is closed rather than parked in the pool.
            assertThat(server.awaitClientDisconnect()).isTrue()
            // A second close is a no-op.
            response.close()
        }
    }

    @RepeatedTest(20)
    fun close_racingAReadThatIsStarting_neverThrowsAndTheReaderExits() {
        withLocalHttpServer { server, client ->
            val response = client.execute(server.request("hang"))
            val body = response.body()
            DataInputStream(body).readFully(ByteArray(FIRST_CHUNK.length))
            val start = CountDownLatch(1)
            val readResult = AtomicReference<Any?>()
            val reader =
                thread(isDaemon = true) {
                    start.await()
                    readResult.set(
                        try {
                            body.read()
                        } catch (e: Throwable) {
                            e
                        }
                    )
                }

            start.countDown()
            response.close()

            reader.join(TimeUnit.SECONDS.toMillis(10))
            assertThat(reader.isAlive).isFalse()
            assertThat(readResult.get()).isInstanceOf(IOException::class.java)
        }
    }

    @Test
    fun close_afterReadingTheWholeBody_reusesTheConnection() {
        withLocalHttpServer { server, client ->
            repeat(2) {
                val response = client.execute(server.request("full"))

                assertThat(response.body().readBytes().toString(Charsets.UTF_8))
                    .isEqualTo(FULL_BODY)
                response.close()
            }

            assertThat(server.acceptedConnections.get()).isEqualTo(1)
        }
    }

    @Test
    fun close_withASmallRemainderLeft_drainsItAndReusesTheConnection() {
        withLocalHttpServer { server, client ->
            val response = client.execute(server.request("large"))
            assertThat(response.body().read()).isNotEqualTo(-1)
            response.close()

            val nextResponse = client.execute(server.request("full"))

            assertThat(nextResponse.body().readBytes().toString(Charsets.UTF_8))
                .isEqualTo(FULL_BODY)
            nextResponse.close()
            assertThat(server.acceptedConnections.get()).isEqualTo(1)
        }
    }

    @Test
    fun close_beforeAnyRead_drainsTheBodyAndReusesTheConnection() {
        withLocalHttpServer { server, client ->
            val response = client.execute(server.request("large"))
            response.close()

            assertThatThrownBy { response.body().read() }.isInstanceOf(IOException::class.java)
            // A second close is a no-op.
            response.close()

            val nextResponse = client.execute(server.request("full"))

            assertThat(nextResponse.body().readBytes().toString(Charsets.UTF_8))
                .isEqualTo(FULL_BODY)
            nextResponse.close()
            assertThat(server.acceptedConnections.get()).isEqualTo(1)
        }
    }

    @Test
    fun execute_whenPrepareResponseThrows_rethrowsAndReleasesTheConnection() {
        val failure = RuntimeException("prepareResponse failed")
        withLocalHttpServer(onPrepareResponse = { throw failure }) { server, client ->
            assertThatThrownBy { client.execute(server.request("full")) }.isSameAs(failure)

            assertConnectionReleased(client)
        }
    }

    @Test
    fun execute_whenPrepareResponseThrowsIOException_wrapsItAndReleasesTheConnection() {
        val failure = IOException("prepareResponse failed")
        withLocalHttpServer(onPrepareResponse = { throw failure }) { server, client ->
            assertThatThrownBy { client.execute(server.request("full")) }
                .isInstanceOf(AnthropicIoException::class.java)
                .cause()
                .isSameAs(failure)

            assertConnectionReleased(client)
        }
    }

    @Test
    fun executeAsync_whenPrepareResponseThrows_failsTheFutureAndReleasesTheConnection() {
        val failure = RuntimeException("prepareResponse failed")
        withLocalHttpServer(onPrepareResponse = { throw failure }) { server, client ->
            val future = client.executeAsync(server.request("full"))

            assertThatThrownBy { future.get(10, TimeUnit.SECONDS) }
                .isInstanceOf(ExecutionException::class.java)
                .cause()
                .isSameAs(failure)
            assertConnectionReleased(client)
        }
    }

    @Test
    fun executeAsync_whenPrepareResponseThrowsIOException_wrapsItAndReleasesTheConnection() {
        val failure = IOException("prepareResponse failed")
        withLocalHttpServer(onPrepareResponse = { throw failure }) { server, client ->
            val future = client.executeAsync(server.request("full"))

            assertThatThrownBy { future.get(10, TimeUnit.SECONDS) }
                .isInstanceOf(ExecutionException::class.java)
                .cause()
                .isInstanceOf(AnthropicIoException::class.java)
                .cause()
                .isSameAs(failure)
            assertConnectionReleased(client)
        }
    }

    @Test
    fun executeAsync_whenCanceledWhilePreparingTheResponse_closesTheResponse() {
        val preparing = CountDownLatch(1)
        val canceled = CountDownLatch(1)
        val closed = CountDownLatch(1)
        withLocalHttpServer(
            onPrepareResponse = { response ->
                preparing.countDown()
                canceled.await(10, TimeUnit.SECONDS)
                object : HttpResponse by response {
                    override fun close() {
                        response.close()
                        closed.countDown()
                    }
                }
            }
        ) { server, client ->
            val future = client.executeAsync(server.request("full"))
            assertThat(preparing.await(10, TimeUnit.SECONDS)).isTrue()

            assertThat(future.cancel(false)).isTrue()
            canceled.countDown()

            assertThat(closed.await(10, TimeUnit.SECONDS)).isTrue()
        }
    }

    /**
     * Runs [block] with a fresh [LocalHttpServer] and a client of it, whose backend prepares
     * responses with [onPrepareResponse]. Responses come over real HTTP/1.1 connections, where
     * OkHttp reads the body and drains its remainder from the connection's socket, which a fake
     * body can't reproduce.
     */
    private fun withLocalHttpServer(
        onPrepareResponse: (HttpResponse) -> HttpResponse = { it },
        block: (server: LocalHttpServer, client: OkHttpClient) -> Unit,
    ) {
        LocalHttpServer().use { server ->
            OkHttpClient.builder()
                .backend(TestBackend(server.baseUrl, onPrepareResponse))
                .build()
                .use { client -> block(server, client) }
        }
    }

    /** Asserts the response's connection went back to the pool instead of leaking. */
    private fun assertConnectionReleased(client: OkHttpClient) {
        val connectionPool = client.okHttpClient.connectionPool
        assertThat(connectionPool.connectionCount()).isEqualTo(1)
        assertThat(connectionPool.idleConnectionCount()).isEqualTo(1)
    }

    /**
     * Waits until [thread] is blocked reading the socket, so a close lands mid-read rather than
     * before it.
     */
    private fun awaitBlockedInSocketRead(thread: Thread) {
        val deadline = System.nanoTime() + TimeUnit.SECONDS.toNanos(10)
        while (thread.stackTrace.none { it.className == "okio.InputStreamSource" }) {
            check(System.nanoTime() < deadline) { "Reader never blocked in a socket read" }
            Thread.sleep(5)
        }
    }

    private companion object {
        const val FIRST_CHUNK = "event: message_start\n\n"
        const val FULL_BODY = "hello"
        const val LARGE_BODY_SIZE = 16 * 1024
    }

    /**
     * A keep-alive HTTP/1.1 server serving three paths:
     * - `/full`: a complete [FULL_BODY].
     * - `/large`: a [LARGE_BODY_SIZE]-byte body, larger than one OkHttp read but small enough to
     *   sit in the socket buffers, so an early close leaves a remainder to drain.
     * - `/hang`: a chunked body with one [FIRST_CHUNK] and then nothing, until the client
     *   disconnects.
     */
    private class LocalHttpServer : AutoCloseable {
        private val address = InetAddress.getLoopbackAddress()
        private val serverSocket = ServerSocket(0, 50, address)
        private val sockets = ConcurrentLinkedQueue<Socket>()
        private val clientDisconnected = CountDownLatch(1)

        val acceptedConnections = AtomicInteger()

        val baseUrl: String =
            URI("http", null, address.hostAddress, serverSocket.localPort, null, null, null)
                .toString()

        init {
            thread(isDaemon = true) {
                while (true) {
                    val socket =
                        try {
                            serverSocket.accept()
                        } catch (_: IOException) {
                            return@thread
                        }
                    acceptedConnections.incrementAndGet()
                    sockets.add(socket)
                    thread(isDaemon = true) { serve(socket) }
                }
            }
        }

        fun request(path: String): HttpRequest =
            HttpRequest.builder()
                .method(HttpMethod.GET)
                .baseUrl(baseUrl)
                .addPathSegment(path)
                .build()

        fun awaitClientDisconnect(): Boolean = clientDisconnected.await(10, TimeUnit.SECONDS)

        private fun serve(socket: Socket) {
            try {
                val input = socket.getInputStream()
                val reader = BufferedReader(InputStreamReader(input, Charsets.ISO_8859_1))
                val output = socket.getOutputStream()
                while (true) {
                    val requestLine = reader.readLine() ?: return
                    generateSequence(reader::readLine).takeWhile { it.isNotEmpty() }.count()
                    when (requestLine.split(" ")[1]) {
                        "/full" -> output.writeFixedLength(FULL_BODY)
                        "/large" -> output.writeFixedLength("a".repeat(LARGE_BODY_SIZE))
                        "/hang" -> {
                            output.write(
                                ("HTTP/1.1 200 OK\r\n" +
                                        "Content-Type: text/event-stream\r\n" +
                                        "Transfer-Encoding: chunked\r\n\r\n" +
                                        "${Integer.toHexString(FIRST_CHUNK.length)}\r\n" +
                                        "$FIRST_CHUNK\r\n")
                                    .toByteArray(Charsets.ISO_8859_1)
                            )
                            output.flush()
                            // The client sends nothing more while it reads this response, so the
                            // read only ends once the client closes the connection.
                            input.readBytes()
                            clientDisconnected.countDown()
                            return
                        }
                    }
                }
            } catch (_: IOException) {
                clientDisconnected.countDown()
            } finally {
                socket.close()
            }
        }

        private fun OutputStream.writeFixedLength(body: String) {
            write(
                "HTTP/1.1 200 OK\r\nContent-Length: ${body.length}\r\n\r\n$body"
                    .toByteArray(Charsets.ISO_8859_1)
            )
            flush()
        }

        override fun close() {
            serverSocket.close()
            sockets.forEach { it.close() }
        }
    }
}

private const val UNREACHABLE_IPV6 = "ff02::1"

private class FakeDns(private vararg val addresses: String) : okhttp3.Dns {

    var lookups = 0
        private set

    override fun lookup(hostname: String): List<InetAddress> {
        lookups++
        return addresses.map(InetAddress::getByName)
    }
}

private fun requestBody(write: (OutputStream) -> Unit): HttpRequestBody =
    object : HttpRequestBody {
        override fun writeTo(outputStream: OutputStream) = write(outputStream)

        override fun contentType(): String? = null

        override fun contentLength(): Long = -1

        override fun repeatable(): Boolean = true

        override fun close() {}
    }
