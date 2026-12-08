package com.anthropic.core.http

import com.anthropic.core.checkMinLength
import com.anthropic.core.checkRequired
import com.anthropic.core.contentToString
import com.anthropic.core.toImmutable
import java.net.URI
import java.net.URISyntaxException
import java.net.URLEncoder
import java.util.Optional
import java.util.concurrent.CompletableFuture

class HttpRequest
private constructor(
    @get:JvmName("method") val method: HttpMethod,
    @get:JvmName("baseUrl") val baseUrl: String,
    @get:JvmName("pathSegments") val pathSegments: List<String>,
    @get:JvmName("headers") val headers: Headers,
    @get:JvmName("queryParams") val queryParams: QueryParams,
    private val body: HttpRequestBody?,
    /** Completes when the API call that sends this request is canceled. */
    @get:JvmSynthetic internal val cancellation: CompletableFuture<Void?>,
) {

    fun body(): Optional<HttpRequestBody> = Optional.ofNullable(body)

    fun url(): String = buildString {
        append(baseUrl)

        pathSegments.forEach { segment ->
            if (!endsWith("/")) {
                append("/")
            }
            append(URLEncoder.encode(segment, "UTF-8"))
        }

        if (queryParams.isEmpty()) {
            return@buildString
        }

        append("?")
        var isFirst = true
        queryParams.keys().forEach { key ->
            queryParams.values(key).forEach { value ->
                if (!isFirst) {
                    append("&")
                }
                append(URLEncoder.encode(key, "UTF-8"))
                append("=")
                append(URLEncoder.encode(value, "UTF-8"))
                isFirst = false
            }
        }
    }

    /**
     * Returns a request equivalent to this request, but whose [body], if any, is buffered
     * ([HttpRequestBody.buffered]), so it's repeatable.
     *
     * Returns this request unchanged if it has no [body] or its [body] is already repeatable.
     */
    fun buffered(): HttpRequest {
        val bufferedBody = body?.buffered()
        return if (bufferedBody === body) this else toBuilder().body(bufferedBody!!).build()
    }

    fun toBuilder(): Builder = Builder().from(this)

    override fun toString(): String =
        "HttpRequest{method=$method, baseUrl=${baseUrl.withoutUserInfo()}, pathSegments=$pathSegments, headers=$headers, queryParams=$queryParams, body=${body.contentToString()}}"

    companion object {
        @JvmStatic fun builder() = Builder()
    }

    class Builder internal constructor() {

        private var method: HttpMethod? = null
        private var baseUrl: String? = null
        private var pathSegments: MutableList<String> = mutableListOf()
        private var headers: Headers.Builder = Headers.builder()
        private var queryParams: QueryParams.Builder = QueryParams.builder()
        private var body: HttpRequestBody? = null
        private var cancellation = CompletableFuture<Void?>()

        @JvmSynthetic
        internal fun from(request: HttpRequest) = apply {
            method = request.method
            baseUrl = request.baseUrl
            pathSegments = request.pathSegments.toMutableList()
            headers = request.headers.toBuilder()
            queryParams = request.queryParams.toBuilder()
            body = request.body
            cancellation = request.cancellation
        }

        fun method(method: HttpMethod) = apply { this.method = method }

        fun baseUrl(baseUrl: String) = apply { this.baseUrl = baseUrl }

        fun addPathSegment(pathSegment: String) = apply {
            pathSegments.add(checkPathSegment(pathSegment))
        }

        @JvmSynthetic
        internal fun addPathParam(name: String, value: String) = apply {
            checkMinLength(name, value.substringBefore(';'), 1)
            pathSegments.add(checkPathSegment(value))
        }

        fun addPathSegments(vararg pathSegments: String) = apply {
            this.pathSegments.addAll(pathSegments.onEach { checkPathSegment(it) })
        }

        fun replaceAllPathSegments(vararg pathSegments: String) = apply {
            this.pathSegments =
                pathSegments
                    .onEach {
                        checkMinLength("pathSegment", it.substringBefore(';'), 1)
                        checkPathSegment(it)
                    }
                    .toMutableList()
        }

        fun headers(headers: Headers) = apply {
            this.headers.clear()
            putAllHeaders(headers)
        }

        fun headers(headers: Map<String, Iterable<String>>) = apply {
            this.headers.clear()
            putAllHeaders(headers)
        }

        fun putHeader(name: String, value: String) = apply { headers.put(name, value) }

        fun putHeaders(name: String, values: Iterable<String>) = apply { headers.put(name, values) }

        fun putAllHeaders(headers: Headers) = apply { this.headers.putAll(headers) }

        fun putAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            this.headers.putAll(headers)
        }

        fun replaceHeaders(name: String, value: String) = apply { headers.replace(name, value) }

        fun replaceHeaders(name: String, values: Iterable<String>) = apply {
            headers.replace(name, values)
        }

        fun replaceAllHeaders(headers: Headers) = apply { this.headers.replaceAll(headers) }

        fun replaceAllHeaders(headers: Map<String, Iterable<String>>) = apply {
            this.headers.replaceAll(headers)
        }

        fun removeHeaders(name: String) = apply { headers.remove(name) }

        fun removeAllHeaders(names: Set<String>) = apply { headers.removeAll(names) }

        fun queryParams(queryParams: QueryParams) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun queryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.clear()
            putAllQueryParams(queryParams)
        }

        fun putQueryParam(key: String, value: String) = apply { queryParams.put(key, value) }

        fun putQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.put(key, values)
        }

        fun putAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun putAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.putAll(queryParams)
        }

        fun replaceQueryParams(key: String, value: String) = apply {
            queryParams.replace(key, value)
        }

        fun replaceQueryParams(key: String, values: Iterable<String>) = apply {
            queryParams.replace(key, values)
        }

        fun replaceAllQueryParams(queryParams: QueryParams) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun replaceAllQueryParams(queryParams: Map<String, Iterable<String>>) = apply {
            this.queryParams.replaceAll(queryParams)
        }

        fun removeQueryParams(key: String) = apply { queryParams.remove(key) }

        fun removeAllQueryParams(keys: Set<String>) = apply { queryParams.removeAll(keys) }

        fun body(body: HttpRequestBody) = apply { this.body = body }

        fun build(): HttpRequest =
            HttpRequest(
                checkRequired("method", method),
                checkRequired("baseUrl", baseUrl),
                pathSegments.toImmutable(),
                headers.build(),
                queryParams.build(),
                body,
                cancellation,
            )
    }
}

// Throws on a "." or ".." segment, also when a ";" follows it: HTTP clients collapse "/cards/.."
// to "/", and some servers first drop the ";" and what follows, so the request goes elsewhere.
private fun checkPathSegment(segment: String): String =
    segment.also {
        val beforeSemicolon = it.substringBefore(';')
        check(beforeSemicolon != "." && beforeSemicolon != "..") {
            "Path segment \"$it\" is a dot-segment and can't be safely passed as a path parameter"
        }
    }

// Where [URI] finds no host in a URL with an "@", an HTTP client may still find user info, as in
// "https:/user:password@example.com", so the whole URL is masked.
@JvmSynthetic
internal fun String.withoutUserInfo(): String {
    if ('@' !in this) {
        return this
    }

    val uri =
        try {
            URI(this)
        } catch (e: URISyntaxException) {
            null
        }
    val host = uri?.host ?: return "REDACTED"
    val port = if (uri.port == -1) "" else ":${uri.port}"
    return "${uri.scheme}://$host$port${uri.rawPath}" + uri.rawQuery?.let { "?$it" }.orEmpty()
}
