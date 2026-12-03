package com.anthropic.models.organization

import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.valueAt
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.PermissionDeniedException
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The API could not confirm that this request came from your organization, so it refused a change
 * to an API key. If you were updating an API key, the key did not change. If you were archiving a
 * service account, it is archived, but some of its API keys are not. If you were removing a user,
 * they are still a member, but they may be signed out and some of their API keys may be turned off.
 * It is safe to send the same request again. If the error continues, contact Anthropic support and
 * give them the `request_id` from this response.
 */
class ApiKeyRequesterUnconfirmedException
private constructor(headers: Headers, body: JsonValue, cause: Throwable?) :
    PermissionDeniedException(headers, body, cause) {

    /**
     * `error.details` of [body].
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun details(): ApiKeyRequesterUnconfirmedErrorDetails =
        body()
            .valueAt<JsonField<ApiKeyRequesterUnconfirmedErrorDetails>>("error", "details")
            .orElse(JsonMissing.of())
            .getRequired("details")

    override fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ApiKeyRequesterUnconfirmedException].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ApiKeyRequesterUnconfirmedException]. */
    class Builder internal constructor() : PermissionDeniedException.Builder() {

        private var headers: Headers? = null
        private var body: JsonValue? = null
        private var cause: Throwable? = null
        private var path: String? = null

        @JvmSynthetic
        internal fun from(
            apiKeyRequesterUnconfirmedException: ApiKeyRequesterUnconfirmedException
        ) = apply {
            headers = apiKeyRequesterUnconfirmedException.headers()
            body = apiKeyRequesterUnconfirmedException.body()
            cause = apiKeyRequesterUnconfirmedException.cause
            path = apiKeyRequesterUnconfirmedException.path
        }

        override fun headers(headers: Headers) = apply { this.headers = headers }

        override fun body(body: JsonValue) = apply { this.body = body }

        override fun cause(cause: Throwable?) = apply { this.cause = cause }

        /** Alias for calling [Builder.cause] with `cause.orElse(null)`. */
        override fun cause(cause: Optional<Throwable>) = cause(cause.getOrNull())

        @JvmSynthetic internal override fun path(path: String?) = apply { this.path = path }

        /**
         * Returns an immutable instance of [ApiKeyRequesterUnconfirmedException].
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
        override fun build(): ApiKeyRequesterUnconfirmedException =
            ApiKeyRequesterUnconfirmedException(
                    checkRequired("headers", headers),
                    checkRequired("body", body),
                    cause,
                )
                .also { it.path = path }
    }
}
