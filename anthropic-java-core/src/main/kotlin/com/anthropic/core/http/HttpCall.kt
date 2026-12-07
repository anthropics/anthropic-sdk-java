package com.anthropic.core.http

import com.anthropic.core.RequestOptions
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.opentelemetry.traceApiCall

/** A call that is still to be made: what to send, and how to handle the response. */
internal class HttpCall<T>(
    private val client: ApiCallClient,
    private val request: HttpRequest,
    private val requestOptions: RequestOptions,
    private val handle: (HttpResponse) -> HttpResponseFor<T>,
) {

    /** Returns the response with its body unread. */
    fun send(): HttpResponseFor<T> = execute(handle)

    /** Returns the parsed response. Reading the body is a part of each attempt. */
    fun read(): T = execute { handle(it).apply { parse() } }.parse()

    private fun execute(read: (HttpResponse) -> HttpResponseFor<T>): HttpResponseFor<T> =
        traceApiCall(client) { client.execute(request, requestOptions, read) }
}
