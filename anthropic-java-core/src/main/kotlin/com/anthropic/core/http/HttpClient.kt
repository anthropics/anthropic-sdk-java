package com.anthropic.core.http

import com.anthropic.core.RequestOptions
import java.lang.AutoCloseable
import java.util.concurrent.CompletableFuture

interface HttpClient : AutoCloseable {

    fun execute(
        request: HttpRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): HttpResponse

    fun execute(request: HttpRequest): HttpResponse = execute(request, RequestOptions.none())

    /**
     * Sends [request] and returns what [read] makes of the response. A client that retries makes
     * [read] a part of each attempt.
     */
    @JvmSynthetic
    fun <T> execute(
        request: HttpRequest,
        requestOptions: RequestOptions,
        read: (HttpResponse) -> T,
    ): T = read(execute(request, requestOptions))

    fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    fun executeAsync(request: HttpRequest): CompletableFuture<HttpResponse> =
        executeAsync(request, RequestOptions.none())

    /** The asynchronous [execute] with a [read]. */
    @JvmSynthetic
    fun <T> executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
        read: (HttpResponse) -> T,
    ): CompletableFuture<T> = executeAsync(request, requestOptions).thenApply(read)

    /** Overridden from [AutoCloseable] to not have a checked exception in its signature. */
    override fun close()
}
