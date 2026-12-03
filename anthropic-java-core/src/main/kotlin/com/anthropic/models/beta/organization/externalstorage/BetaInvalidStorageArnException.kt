package com.anthropic.models.beta.organization.externalstorage

import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.valueAt
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.BadRequestException
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * On Claude Platform on AWS, the External Storage ID in the request is neither a bucket ARN nor an
 * `estrg_` ID, or is the `estrg_` ID of AWS storage. Name AWS storage by its bucket ARN,
 * `arn:<partition>:s3:::<bucket_name>`, which responses return as its `id`.
 */
class BetaInvalidStorageArnException
private constructor(headers: Headers, body: JsonValue, cause: Throwable?) :
    BadRequestException(headers, body, cause) {

    /**
     * `error.details` of [body].
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun details(): BetaInvalidStorageArnErrorDetails =
        body()
            .valueAt<JsonField<BetaInvalidStorageArnErrorDetails>>("error", "details")
            .orElse(JsonMissing.of())
            .getRequired("details")

    override fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaInvalidStorageArnException].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaInvalidStorageArnException]. */
    class Builder internal constructor() : BadRequestException.Builder() {

        private var headers: Headers? = null
        private var body: JsonValue? = null
        private var cause: Throwable? = null
        private var path: String? = null

        @JvmSynthetic
        internal fun from(betaInvalidStorageArnException: BetaInvalidStorageArnException) = apply {
            headers = betaInvalidStorageArnException.headers()
            body = betaInvalidStorageArnException.body()
            cause = betaInvalidStorageArnException.cause
            path = betaInvalidStorageArnException.path
        }

        override fun headers(headers: Headers) = apply { this.headers = headers }

        override fun body(body: JsonValue) = apply { this.body = body }

        override fun cause(cause: Throwable?) = apply { this.cause = cause }

        /** Alias for calling [Builder.cause] with `cause.orElse(null)`. */
        override fun cause(cause: Optional<Throwable>) = cause(cause.getOrNull())

        @JvmSynthetic internal override fun path(path: String?) = apply { this.path = path }

        /**
         * Returns an immutable instance of [BetaInvalidStorageArnException].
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
        override fun build(): BetaInvalidStorageArnException =
            BetaInvalidStorageArnException(
                    checkRequired("headers", headers),
                    checkRequired("body", body),
                    cause,
                )
                .also { it.path = path }
    }
}
