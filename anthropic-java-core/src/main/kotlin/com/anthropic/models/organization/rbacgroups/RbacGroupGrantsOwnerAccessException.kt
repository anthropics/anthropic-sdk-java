package com.anthropic.models.organization.rbacgroups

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
 * A role attached to an RBAC Group in the request grants owner access, so this API does not add
 * members to that group (directly or through an invite), remove its members, or delete it. Make the
 * change in the organization's admin settings in Claude.
 */
class RbacGroupGrantsOwnerAccessException
private constructor(headers: Headers, body: JsonValue, cause: Throwable?) :
    BadRequestException(headers, body, cause) {

    /**
     * `error.details` of [body].
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun details(): RbacGroupGrantsOwnerAccessErrorDetails =
        body()
            .valueAt<JsonField<RbacGroupGrantsOwnerAccessErrorDetails>>("error", "details")
            .orElse(JsonMissing.of())
            .getRequired("details")

    override fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [RbacGroupGrantsOwnerAccessException].
         *
         * The following fields are required:
         * ```java
         * .headers()
         * .body()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RbacGroupGrantsOwnerAccessException]. */
    class Builder internal constructor() : BadRequestException.Builder() {

        private var headers: Headers? = null
        private var body: JsonValue? = null
        private var cause: Throwable? = null
        private var path: String? = null

        @JvmSynthetic
        internal fun from(
            rbacGroupGrantsOwnerAccessException: RbacGroupGrantsOwnerAccessException
        ) = apply {
            headers = rbacGroupGrantsOwnerAccessException.headers()
            body = rbacGroupGrantsOwnerAccessException.body()
            cause = rbacGroupGrantsOwnerAccessException.cause
            path = rbacGroupGrantsOwnerAccessException.path
        }

        override fun headers(headers: Headers) = apply { this.headers = headers }

        override fun body(body: JsonValue) = apply { this.body = body }

        override fun cause(cause: Throwable?) = apply { this.cause = cause }

        /** Alias for calling [Builder.cause] with `cause.orElse(null)`. */
        override fun cause(cause: Optional<Throwable>) = cause(cause.getOrNull())

        @JvmSynthetic internal override fun path(path: String?) = apply { this.path = path }

        /**
         * Returns an immutable instance of [RbacGroupGrantsOwnerAccessException].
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
        override fun build(): RbacGroupGrantsOwnerAccessException =
            RbacGroupGrantsOwnerAccessException(
                    checkRequired("headers", headers),
                    checkRequired("body", body),
                    cause,
                )
                .also { it.path = path }
    }
}
