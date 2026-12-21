package com.anthropic.models.beta.messages

import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.core.http.Headers
import com.anthropic.core.valueAt
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.errors.OverloadedException
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * The server cannot check `resumption.token`, for a temporary reason. The token stays usable. Send
 * the same request again.
 */
class BetaResumptionTokenCheckUnavailableException
private constructor(statusCode: Int, headers: Headers, body: JsonValue, cause: Throwable?) :
    OverloadedException(statusCode, headers, body, cause) {

    /**
     * `error.details` of [body].
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun details(): BetaResumptionTokenCheckUnavailableErrorDetails =
        body()
            .valueAt<JsonField<BetaResumptionTokenCheckUnavailableErrorDetails>>("error", "details")
            .orElse(JsonMissing.of())
            .getRequired("details")

    override fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [BetaResumptionTokenCheckUnavailableException].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaResumptionTokenCheckUnavailableException]. */
    class Builder internal constructor() : OverloadedException.Builder() {

        private var statusCode: Int = 529
        private var headers: Headers? = null
        private var body: JsonValue? = null
        private var cause: Throwable? = null
        private var path: String? = null

        @JvmSynthetic
        internal fun from(
            betaResumptionTokenCheckUnavailableException:
                BetaResumptionTokenCheckUnavailableException
        ) = apply {
            statusCode = betaResumptionTokenCheckUnavailableException.statusCode()
            headers = betaResumptionTokenCheckUnavailableException.headers()
            body = betaResumptionTokenCheckUnavailableException.body()
            cause = betaResumptionTokenCheckUnavailableException.cause
            path = betaResumptionTokenCheckUnavailableException.path
        }

        override fun statusCode(statusCode: Int) = apply { this.statusCode = statusCode }

        override fun headers(headers: Headers) = apply { this.headers = headers }

        override fun body(body: JsonValue) = apply { this.body = body }

        override fun cause(cause: Throwable?) = apply { this.cause = cause }

        /** Alias for calling [Builder.cause] with `cause.orElse(null)`. */
        override fun cause(cause: Optional<Throwable>) = cause(cause.getOrNull())

        @JvmSynthetic internal override fun path(path: String?) = apply { this.path = path }

        /**
         * Returns an immutable instance of [BetaResumptionTokenCheckUnavailableException].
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
        override fun build(): BetaResumptionTokenCheckUnavailableException =
            BetaResumptionTokenCheckUnavailableException(
                    statusCode,
                    checkRequired("headers", headers),
                    checkRequired("body", body),
                    cause,
                )
                .also { it.path = path }
    }
}
