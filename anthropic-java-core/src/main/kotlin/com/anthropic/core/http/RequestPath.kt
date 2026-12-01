@file:JvmName("RequestPath")

package com.anthropic.core.http

import java.net.MalformedURLException
import java.net.URL

/**
 * Returns this response with [path] as the path of the request that was sent for it.
 *
 * **This is an internal function.** It is visible only because the SDK's HTTP client module calls
 * it, and it may change without notice.
 */
@JvmSynthetic
fun HttpResponse.withRequestPath(path: String): HttpResponse =
    RequestPathHttpResponse(this) { path }

/** Keeps a path that the HTTP client recorded, because what it sent can differ from [request]. */
@JvmSynthetic
internal fun HttpResponse.withRequestPath(request: HttpRequest): HttpResponse =
    this as? RequestPathHttpResponse
        ?: RequestPathHttpResponse(this) {
            try {
                URL(request.url()).path
            } catch (e: MalformedURLException) {
                // An application's own HTTP client can take a base URL that `URL` can't parse.
                null
            }
        }

@JvmSynthetic
internal fun HttpResponse.requestPath(): String? = (this as? RequestPathHttpResponse)?.requestPath()

/** Holds the path, which [HttpResponse] doesn't have because applications implement it. */
private class RequestPathHttpResponse(response: HttpResponse, val requestPath: () -> String?) :
    HttpResponse by response
