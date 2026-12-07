package com.anthropic.core.http

import com.anthropic.core.RequestOptions
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.opentelemetry.thenParse
import com.anthropic.core.opentelemetry.traceApiCallAsync
import java.util.concurrent.CompletableFuture

/** The asynchronous [HttpCall]. */
internal class HttpCallAsync<T>(
    private val client: ApiCallClient,
    private val request: CompletableFuture<HttpRequest>,
    private val requestOptions: RequestOptions,
    private val handle: (HttpResponse) -> HttpResponseFor<T>,
) {

    /** Completes with the response, whose body is unread. */
    fun send(): CompletableFuture<HttpResponseFor<T>> = execute(handle)

    /** Completes with the parsed response. Reading the body is a part of each attempt. */
    fun read(): CompletableFuture<T> = execute { handle(it).apply { parse() } }.thenParse()

    private fun execute(
        read: (HttpResponse) -> HttpResponseFor<T>
    ): CompletableFuture<HttpResponseFor<T>> =
        traceApiCallAsync(client) {
            request.thenComposeAsync(
                { client.executeAsync(it, requestOptions, read) },
                client.clientOptions.completionExecutor,
            )
        }
}
