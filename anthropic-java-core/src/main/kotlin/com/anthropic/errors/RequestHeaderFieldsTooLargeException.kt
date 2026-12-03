package com.anthropic.errors

import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorMessage
import com.anthropic.core.http.Headers
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

open class RequestHeaderFieldsTooLargeException
protected constructor(
    private val headers: Headers,
    private val body: JsonValue,
    cause: Throwable?,
) : AnthropicServiceException(errorMessage(431, headers, body, null), cause) {

    override fun statusCode(): Int = 431

    override fun headers(): Headers = headers

    override fun body(): JsonValue = body

    open fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [RequestHeaderFieldsTooLargeException].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RequestHeaderFieldsTooLargeException]. */
    open class Builder internal constructor() {

        private var headers: Headers? = null
        private var body: JsonValue? = null
        private var cause: Throwable? = null
        private var path: String? = null

        @JvmSynthetic
        internal fun from(
            requestHeaderFieldsTooLargeException: RequestHeaderFieldsTooLargeException
        ) = apply {
            headers = requestHeaderFieldsTooLargeException.headers
            body = requestHeaderFieldsTooLargeException.body
            cause = requestHeaderFieldsTooLargeException.cause
            path = requestHeaderFieldsTooLargeException.path
        }

        open fun headers(headers: Headers) = apply { this.headers = headers }

        open fun body(body: JsonValue) = apply { this.body = body }

        open fun cause(cause: Throwable?) = apply { this.cause = cause }

        /** Alias for calling [Builder.cause] with `cause.orElse(null)`. */
        open fun cause(cause: Optional<Throwable>) = cause(cause.getOrNull())

        @JvmSynthetic internal open fun path(path: String?) = apply { this.path = path }

        /**
         * Returns an immutable instance of [RequestHeaderFieldsTooLargeException].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        open fun build(): RequestHeaderFieldsTooLargeException =
            RequestHeaderFieldsTooLargeException(
                    checkRequired("headers", headers),
                    checkRequired("body", body),
                    cause,
                )
                .also { it.path = path }
    }
}
