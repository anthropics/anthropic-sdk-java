package com.anthropic.core.http

import com.anthropic.core.RequestOptions
import java.lang.ref.WeakReference
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executor

/**
 * A delegating wrapper around an `HttpClient` that completes its futures in [completionExecutor].
 *
 * It closes a response that [completionExecutor] rejects or whose call is canceled. It holds the
 * response weakly, so that keeping a call's future doesn't keep the request body in memory.
 */
internal class CompletionExecutorHttpClient(
    private val httpClient: HttpClient,
    private val completionExecutor: Executor,
) : HttpClient {

    override fun execute(request: HttpRequest, requestOptions: RequestOptions): HttpResponse =
        httpClient.execute(request, requestOptions)

    override fun executeAsync(
        request: HttpRequest,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> {
        val response =
            if (request.cancellation.isDone) CompletableFuture()
            else httpClient.executeAsync(request, requestOptions)
        request.cancellation.runAfterEither(response) { response.cancel(false) }
        response.thenAccept {
            val received = WeakReference(it)
            request.cancellation.thenRun { received.get()?.close() }
        }
        return response.whenCompleteAsync({ _, _ -> }, completionExecutor).whenComplete { _, e ->
            if (e != null) {
                response.thenAccept { it.close() }
            }
        }
    }

    override fun close() = httpClient.close()
}
