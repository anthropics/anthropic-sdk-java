package com.anthropic.core.http

import com.anthropic.core.DefaultSleeper
import com.anthropic.core.RequestOptions
import com.anthropic.core.Sleeper
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicIoException
import com.anthropic.errors.AnthropicRetryableException
import java.io.IOException
import java.io.OutputStream
import java.time.Clock
import java.time.Duration
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException
import java.time.temporal.ChronoUnit
import java.util.UUID
import java.util.concurrent.CancellationException
import java.util.concurrent.CompletableFuture
import java.util.concurrent.CompletionException
import java.util.concurrent.ThreadLocalRandom
import java.util.concurrent.TimeUnit
import java.util.function.Function
import kotlin.jvm.optionals.getOrNull
import kotlin.math.min
import kotlin.math.pow

class RetryingHttpClient
private constructor(
    private val httpClient: HttpClient,
    private val sleeper: Sleeper,
    private val clock: Clock,
    private val maxRetries: Int,
    private val idempotencyHeader: String?,
) : HttpClient {

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse =
        execute(request, requestOptions) { it }

    @JvmSynthetic
    override fun <T> execute(
        request: HttpRequest,
        requestOptions: RequestOptions,
        read: (HttpResponse) -> T,
    ): T {
        val sentRequest = keepBodyOpen(maybeAddIdempotencyHeader(request))
        val maxRetries = maxRetries(request)
        var retries = 0

        try {
            while (true) {
                var response: HttpResponse? = null
                try {
                    response =
                        httpClient.execute(withRetryCount(sentRequest, retries), requestOptions)
                    if (retries >= maxRetries || !shouldRetry(response)) {
                        return read(response.withRequestPath(request))
                    }
                } catch (throwable: Throwable) {
                    if (retries >= maxRetries || !shouldRetry(throwable, response)) {
                        throw throwable
                    }
                }

                retries++
                val backoffDuration = getRetryBackoffDuration(retries, response)
                // All responses must be closed, so close the failed one before retrying.
                response?.close()
                sleeper.sleep(backoffDuration)
            }
        } finally {
            request.body().getOrNull()?.close()
        }
    }

    override fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> = executeAsync(request, requestOptions) { it }

    @JvmSynthetic
    override fun <T> executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
        read: (HttpResponse) -> T,
    ): CompletableFuture<T> {
        val sentRequest = keepBodyOpen(maybeAddIdempotencyHeader(request))
        val maxRetries = maxRetries(request)

        fun attempt(retries: Int): CompletableFuture<T> =
            // Sent in a stage, so that a synchronous failure arrives like an asynchronous one.
            CompletableFuture.completedFuture(withRetryCount(sentRequest, retries))
                .thenCompose { httpClient.executeAsync(it, requestOptions) }
                .handle { response: HttpResponse?, sendFailure: Throwable? ->
                    try {
                        if (response == null) {
                            throw checkNotNull(sendFailure)
                        }
                        if (retries >= maxRetries || !shouldRetry(response)) {
                            return@handle CompletableFuture.completedFuture(
                                read(response.withRequestPath(request))
                            )
                        }
                    } catch (throwable: Throwable) {
                        if (retries >= maxRetries || !shouldRetry(throwable, response)) {
                            throw throwable
                        }
                    }

                    val backoffDuration = getRetryBackoffDuration(retries + 1, response)
                    // All responses must be closed, so close the failed one before retrying.
                    response?.close()
                    sleeper
                        .sleepAsync(backoffDuration)
                        .runAfterEither(request.cancellation) {
                            if (request.cancellation.isDone) throw CancellationException()
                        }
                        .thenCompose { attempt(retries + 1) }
                }
                .thenCompose(Function.identity())

        return attempt(retries = 0).whenComplete { _, _ -> request.body().getOrNull()?.close() }
    }

    override fun close() {
        httpClient.close()
        sleeper.close()
    }

    private fun maxRetries(request: HttpRequest): Int =
        // Some requests, such as when a request body is being streamed, cannot be retried because
        // the body data aren't available on subsequent attempts.
        if (request.body().getOrNull()?.repeatable() ?: true) maxRetries else 0

    /**
     * Returns [request] with a body whose `close()` does nothing, so that [httpClient], which
     * closes a request body after every attempt, cannot close this one between attempts. The caller
     * closes the original body when the attempts are over.
     */
    private fun keepBodyOpen(request: HttpRequest): HttpRequest {
        val body = request.body().getOrNull() ?: return request
        return request
            .toBuilder()
            .body(
                object : HttpRequestBody {
                    override fun writeTo(outputStream: OutputStream) = body.writeTo(outputStream)

                    override fun contentType(): String? = body.contentType()

                    override fun contentLength(): Long = body.contentLength()

                    override fun repeatable(): Boolean = body.repeatable()

                    override fun close() {}
                }
            )
            .build()
    }

    private fun withRetryCount(request: HttpRequest, retries: Int): HttpRequest =
        // Don't send the current retry count in the headers if the caller set their own value.
        if (request.headers.names().contains("X-Stainless-Retry-Count")) request
        else request.toBuilder().putHeader("X-Stainless-Retry-Count", retries.toString()).build()

    private fun idempotencyKey(): String = "stainless-java-retry-${UUID.randomUUID()}"

    private fun maybeAddIdempotencyHeader(request: HttpRequest): HttpRequest {
        if (idempotencyHeader == null || request.headers.names().contains(idempotencyHeader)) {
            return request
        }

        return request
            .toBuilder()
            // Set a header to uniquely identify the request when retried.
            .putHeader(idempotencyHeader, idempotencyKey())
            .build()
    }

    private fun shouldRetry(response: HttpResponse): Boolean {
        // Note: this is not a standard header
        val shouldRetryHeader = response.headers().values("X-Should-Retry").getOrNull(0)
        val statusCode = response.statusCode()

        return when {
            // If the server explicitly says whether to retry, obey
            shouldRetryHeader == "true" -> true
            shouldRetryHeader == "false" -> false

            // Retry on request timeouts
            statusCode == 408 -> true
            // Retry on lock timeouts
            statusCode == 409 -> true
            // Retry on rate limits
            statusCode == 429 -> true
            // Retry internal errors
            statusCode >= 500 -> true
            else -> false
        }
    }

    private fun shouldRetry(throwable: Throwable, response: HttpResponse?): Boolean {
        if (response?.headers()?.values("X-Should-Retry")?.getOrNull(0) == "false") {
            return false
        }

        // Failures from earlier stages of the future chain arrive wrapped in a CompletionException.
        var cause = throwable
        while (cause is CompletionException) cause = cause.cause ?: break
        // Only retry known retryable exceptions, other exceptions are not intended to be retried.
        return cause is IOException ||
            cause is AnthropicIoException ||
            cause is AnthropicRetryableException
    }

    private fun getRetryBackoffDuration(retries: Int, response: HttpResponse?): Duration {
        // About the Retry-After header:
        // https://developer.mozilla.org/en-US/docs/Web/HTTP/Headers/Retry-After
        response
            ?.headers()
            ?.let { headers ->
                headers
                    .values("Retry-After-Ms")
                    .getOrNull(0)
                    ?.toDoubleOrNull()
                    ?.times(TimeUnit.MILLISECONDS.toNanos(1))
                    ?: headers.values("Retry-After").getOrNull(0)?.let { retryAfter ->
                        retryAfter.toDoubleOrNull()?.times(TimeUnit.SECONDS.toNanos(1))
                            ?: try {
                                ChronoUnit.NANOS.between(
                                    OffsetDateTime.now(clock),
                                    OffsetDateTime.parse(
                                        retryAfter,
                                        DateTimeFormatter.RFC_1123_DATE_TIME,
                                    ),
                                )
                            } catch (e: DateTimeParseException) {
                                null
                            } catch (e: ArithmeticException) {
                                null
                            }
                    }
            }
            ?.let { retryAfterNanos ->
                // If the API asks us to wait some amount of time, do what it says, however long. A
                // value that isn't a positive delay (e.g. a date in the past) or overflows `Long`
                // nanoseconds is ignored in favor of the exponential backoff below.
                val nanos = retryAfterNanos.toDouble()
                if (nanos > 0 && nanos < Long.MAX_VALUE.toDouble()) {
                    return Duration.ofNanos(retryAfterNanos.toLong())
                }
            }

        // Apply exponential backoff, but not more than the max.
        val backoffSeconds = min(0.5 * 2.0.pow(retries - 1), 8.0)

        // Apply some jitter
        val jitter = 1.0 - 0.25 * ThreadLocalRandom.current().nextDouble()

        return Duration.ofNanos((TimeUnit.SECONDS.toNanos(1) * backoffSeconds * jitter).toLong())
    }

    fun toBuilder(): Builder = Builder().from(this)

    companion object {

        @JvmStatic fun builder() = Builder()
    }

    class Builder internal constructor() {

        private var httpClient: HttpClient? = null
        private var sleeper: Sleeper? = null
        private var clock: Clock = Clock.systemUTC()
        private var maxRetries: Int = 2
        private var idempotencyHeader: String? = null

        @JvmSynthetic
        internal fun from(retryingHttpClient: RetryingHttpClient) = apply {
            httpClient = retryingHttpClient.httpClient
            sleeper = retryingHttpClient.sleeper
            clock = retryingHttpClient.clock
            maxRetries = retryingHttpClient.maxRetries
            idempotencyHeader = retryingHttpClient.idempotencyHeader
        }

        fun httpClient(httpClient: HttpClient) = apply { this.httpClient = httpClient }

        fun sleeper(sleeper: Sleeper) = apply { this.sleeper = sleeper }

        fun clock(clock: Clock) = apply { this.clock = clock }

        fun maxRetries(maxRetries: Int) = apply { this.maxRetries = maxRetries }

        fun idempotencyHeader(header: String) = apply { this.idempotencyHeader = header }

        fun build(): HttpClient =
            RetryingHttpClient(
                checkRequired("httpClient", httpClient),
                sleeper ?: DefaultSleeper(),
                clock,
                maxRetries,
                idempotencyHeader,
            )
    }
}
