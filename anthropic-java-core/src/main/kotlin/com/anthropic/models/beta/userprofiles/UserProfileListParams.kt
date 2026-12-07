package com.anthropic.models.beta.userprofiles

import com.anthropic.core.Enum
import com.anthropic.core.JsonField
import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.errors.AnthropicInvalidDataException
import com.anthropic.models.beta.AnthropicBeta
import com.fasterxml.jackson.annotation.JsonCreator
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the user profiles in your organization, newest first by default.
 *
 * See the [User profiles guide](https://platform.claude.com/docs/en/manage-claude/user-profiles)
 * for how to set up and manage profiles.
 */
class UserProfileListParams
private constructor(
    private val enforcementStatus: List<BetaUserProfileEnforcementStatus>?,
    private val limit: Int?,
    private val order: Order?,
    private val orderBy: OrderBy?,
    private val page: String?,
    private val betas: List<AnthropicBeta>?,
    private val workspaceId: String?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Return only the user profiles whose `enforcement_status` is one of these values:
     * `unrestricted`, `pending`, `restricted` or `banned`. Repeat the parameter to match any of
     * several. With it set, a page may hold fewer than `limit` profiles, or none, and still carry a
     * `next_page`: the service examines a bounded number of profiles per request, and only a null
     * `next_page` means the listing is complete. Rejected with `invalid_request_error` under the
     * `user-profiles-2026-09-04` and earlier beta headers. Fails with `overloaded_error` when a
     * profile's enforcement actions cannot be read for the moment.
     */
    fun enforcementStatus(): Optional<List<BetaUserProfileEnforcementStatus>> =
        Optional.ofNullable(enforcementStatus)

    /** The maximum number of user profiles to return, from 1 to 100. Defaults to 20. */
    fun limit(): Optional<Int> = Optional.ofNullable(limit)

    /** The sort direction, applied to the field that `order_by` selects. Defaults to `desc`. */
    fun order(): Optional<Order> = Optional.ofNullable(order)

    /**
     * The field to sort user profiles by, in the direction that `order` sets. Defaults to
     * `created_at`.
     */
    fun orderBy(): Optional<OrderBy> = Optional.ofNullable(orderBy)

    /**
     * The cursor for the page to return, taken from `next_page` in a previous response.
     *
     * Leave it out to get the first page.
     */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /** Optional header to specify the beta version(s) you want to use. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /**
     * Optional header to select the Workspace for this request. The value is a Workspace ID (for
     * example, `wrkspc_011CZkZaBF1tNoB5wlCeusgy`).
     *
     * Only needed for credentials that can act on more than one Workspace. A credential that
     * belongs to a specific Workspace may omit it; if sent, it must match that Workspace.
     */
    fun workspaceId(): Optional<String> = Optional.ofNullable(workspaceId)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): UserProfileListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [UserProfileListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [UserProfileListParams]. */
    class Builder internal constructor() {

        private var enforcementStatus: MutableList<BetaUserProfileEnforcementStatus>? = null
        private var limit: Int? = null
        private var order: Order? = null
        private var orderBy: OrderBy? = null
        private var page: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var workspaceId: String? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(userProfileListParams: UserProfileListParams) = apply {
            enforcementStatus = userProfileListParams.enforcementStatus?.toMutableList()
            limit = userProfileListParams.limit
            order = userProfileListParams.order
            orderBy = userProfileListParams.orderBy
            page = userProfileListParams.page
            betas = userProfileListParams.betas?.toMutableList()
            workspaceId = userProfileListParams.workspaceId
            additionalHeaders = userProfileListParams.additionalHeaders.toBuilder()
            additionalQueryParams = userProfileListParams.additionalQueryParams.toBuilder()
        }

        /**
         * Return only the user profiles whose `enforcement_status` is one of these values:
         * `unrestricted`, `pending`, `restricted` or `banned`. Repeat the parameter to match any of
         * several. With it set, a page may hold fewer than `limit` profiles, or none, and still
         * carry a `next_page`: the service examines a bounded number of profiles per request, and
         * only a null `next_page` means the listing is complete. Rejected with
         * `invalid_request_error` under the `user-profiles-2026-09-04` and earlier beta headers.
         * Fails with `overloaded_error` when a profile's enforcement actions cannot be read for the
         * moment.
         */
        fun enforcementStatus(enforcementStatus: List<BetaUserProfileEnforcementStatus>?) = apply {
            this.enforcementStatus = enforcementStatus?.toMutableList()
        }

        /** Alias for calling [Builder.enforcementStatus] with `enforcementStatus.orElse(null)`. */
        fun enforcementStatus(enforcementStatus: Optional<List<BetaUserProfileEnforcementStatus>>) =
            enforcementStatus(enforcementStatus.getOrNull())

        /**
         * Adds a single [BetaUserProfileEnforcementStatus] to [Builder.enforcementStatus].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addEnforcementStatus(enforcementStatus: BetaUserProfileEnforcementStatus) = apply {
            this.enforcementStatus =
                (this.enforcementStatus ?: mutableListOf()).apply { add(enforcementStatus) }
        }

        /** The maximum number of user profiles to return, from 1 to 100. Defaults to 20. */
        fun limit(limit: Int?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Int) = limit(limit as Int?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Int>) = limit(limit.getOrNull())

        /** The sort direction, applied to the field that `order_by` selects. Defaults to `desc`. */
        fun order(order: Order?) = apply { this.order = order }

        /** Alias for calling [Builder.order] with `order.orElse(null)`. */
        fun order(order: Optional<Order>) = order(order.getOrNull())

        /**
         * The field to sort user profiles by, in the direction that `order` sets. Defaults to
         * `created_at`.
         */
        fun orderBy(orderBy: OrderBy?) = apply { this.orderBy = orderBy }

        /** Alias for calling [Builder.orderBy] with `orderBy.orElse(null)`. */
        fun orderBy(orderBy: Optional<OrderBy>) = orderBy(orderBy.getOrNull())

        /**
         * The cursor for the page to return, taken from `next_page` in a previous response.
         *
         * Leave it out to get the first page.
         */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /** Optional header to specify the beta version(s) you want to use. */
        fun betas(betas: List<AnthropicBeta>?) = apply { this.betas = betas?.toMutableList() }

        /** Alias for calling [Builder.betas] with `betas.orElse(null)`. */
        fun betas(betas: Optional<List<AnthropicBeta>>) = betas(betas.getOrNull())

        /**
         * Adds a single [AnthropicBeta] to [betas].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addBeta(beta: AnthropicBeta) = apply {
            betas = (betas ?: mutableListOf()).apply { add(beta) }
        }

        /**
         * Sets [addBeta] to an arbitrary [String].
         *
         * You should usually call [addBeta] with a well-typed [AnthropicBeta] constant instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun addBeta(value: String) = addBeta(AnthropicBeta.of(value))

        /**
         * Optional header to select the Workspace for this request. The value is a Workspace ID
         * (for example, `wrkspc_011CZkZaBF1tNoB5wlCeusgy`).
         *
         * Only needed for credentials that can act on more than one Workspace. A credential that
         * belongs to a specific Workspace may omit it; if sent, it must match that Workspace.
         */
        fun workspaceId(workspaceId: String?) = apply { this.workspaceId = workspaceId }

        /** Alias for calling [Builder.workspaceId] with `workspaceId.orElse(null)`. */
        fun workspaceId(workspaceId: Optional<String>) = workspaceId(workspaceId.getOrNull())

        fun additionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun additionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.clear()
            putAllAdditionalHeaders(additionalHeaders)
        }

        fun putAdditionalHeader(name: String, value: String) = apply {
            additionalHeaders.put(name, value)
        }

        fun putAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.put(name, values)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun putAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.putAll(additionalHeaders)
        }

        fun replaceAdditionalHeaders(name: String, value: String) = apply {
            additionalHeaders.replace(name, value)
        }

        fun replaceAdditionalHeaders(name: String, values: Iterable<String>) = apply {
            additionalHeaders.replace(name, values)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Headers) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun replaceAllAdditionalHeaders(additionalHeaders: Map<String, Iterable<String>>) = apply {
            this.additionalHeaders.replaceAll(additionalHeaders)
        }

        fun removeAdditionalHeaders(name: String) = apply { additionalHeaders.remove(name) }

        fun removeAllAdditionalHeaders(names: Set<String>) = apply {
            additionalHeaders.removeAll(names)
        }

        fun additionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun additionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) = apply {
            this.additionalQueryParams.clear()
            putAllAdditionalQueryParams(additionalQueryParams)
        }

        fun putAdditionalQueryParam(key: String, value: String) = apply {
            additionalQueryParams.put(key, value)
        }

        fun putAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.put(key, values)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.putAll(additionalQueryParams)
        }

        fun putAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.putAll(additionalQueryParams)
            }

        fun replaceAdditionalQueryParams(key: String, value: String) = apply {
            additionalQueryParams.replace(key, value)
        }

        fun replaceAdditionalQueryParams(key: String, values: Iterable<String>) = apply {
            additionalQueryParams.replace(key, values)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: QueryParams) = apply {
            this.additionalQueryParams.replaceAll(additionalQueryParams)
        }

        fun replaceAllAdditionalQueryParams(additionalQueryParams: Map<String, Iterable<String>>) =
            apply {
                this.additionalQueryParams.replaceAll(additionalQueryParams)
            }

        fun removeAdditionalQueryParams(key: String) = apply { additionalQueryParams.remove(key) }

        fun removeAllAdditionalQueryParams(keys: Set<String>) = apply {
            additionalQueryParams.removeAll(keys)
        }

        /**
         * Returns an immutable instance of [UserProfileListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): UserProfileListParams =
            UserProfileListParams(
                enforcementStatus?.toImmutable(),
                limit,
                order,
                orderBy,
                page,
                betas?.toImmutable(),
                workspaceId,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put("anthropic-beta", it.joinToString(","))
                    }
                }
                workspaceId?.let { put("anthropic-workspace-id", it) }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                enforcementStatus?.forEach { put("enforcement_status[]", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                order?.let { put("order", it.toString()) }
                orderBy?.let { put("order_by", it.toString()) }
                page?.let { put("page", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.user_profiles.list",
            route = "/v1/user_profiles",
            queryParams = listOf("enforcement_status", "limit", "order", "order_by", "page"),
        )

    /** The sort direction, applied to the field that `order_by` selects. Defaults to `desc`. */
    class Order private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /**
             * Oldest first when `order_by` is `created_at`, or names in ascending order when
             * `order_by` is `name`.
             */
            @JvmField val ASC = Order(JsonField.of("asc"))

            /**
             * Newest first when `order_by` is `created_at`, or names in descending order when
             * `order_by` is `name`. This is the default.
             */
            @JvmField val DESC = Order(JsonField.of("desc"))

            @JvmStatic
            fun of(value: String): Order =
                // Intern known values so `==` works
                when (value) {
                    "asc" -> ASC
                    "desc" -> DESC
                    else -> Order(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): Order =
                value.asString().getOrNull()?.let { of(it) } ?: Order(value)
        }

        /** An enum containing [Order]'s known values. */
        enum class Known {
            /**
             * Oldest first when `order_by` is `created_at`, or names in ascending order when
             * `order_by` is `name`.
             */
            ASC,
            /**
             * Newest first when `order_by` is `created_at`, or names in descending order when
             * `order_by` is `name`. This is the default.
             */
            DESC,
        }

        /**
         * An enum containing [Order]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [Order] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /**
             * Oldest first when `order_by` is `created_at`, or names in ascending order when
             * `order_by` is `name`.
             */
            ASC,
            /**
             * Newest first when `order_by` is `created_at`, or names in descending order when
             * `order_by` is `name`. This is the default.
             */
            DESC,
            /** An enum member indicating that [Order] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                ASC -> Value.ASC
                DESC -> Value.DESC
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                ASC -> Known.ASC
                DESC -> Known.DESC
                else -> throw AnthropicInvalidDataException("Unknown Order: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Order = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Order && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    /**
     * The field to sort user profiles by, in the direction that `order` sets. Defaults to
     * `created_at`.
     */
    class OrderBy private constructor(private val value: JsonField<String>) : Enum {

        /**
         * Returns this class instance's raw value.
         *
         * This is usually only useful if this instance was deserialized from data that doesn't
         * match any known member, and you want to know that value. For example, if the SDK is on an
         * older version than the API, then the API may respond with new members that the SDK is
         * unaware of.
         */
        @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

        companion object {

            /** Sort by when each user profile was created. This is the default. */
            @JvmField val CREATED_AT = OrderBy(JsonField.of("created_at"))

            /**
             * Sort by `name`, ignoring the case of ASCII letters. Profiles without a name come last
             * in either direction.
             */
            @JvmField val NAME = OrderBy(JsonField.of("name"))

            @JvmStatic
            fun of(value: String): OrderBy =
                // Intern known values so `==` works
                when (value) {
                    "created_at" -> CREATED_AT
                    "name" -> NAME
                    else -> OrderBy(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): OrderBy =
                value.asString().getOrNull()?.let { of(it) } ?: OrderBy(value)
        }

        /** An enum containing [OrderBy]'s known values. */
        enum class Known {
            /** Sort by when each user profile was created. This is the default. */
            CREATED_AT,
            /**
             * Sort by `name`, ignoring the case of ASCII letters. Profiles without a name come last
             * in either direction.
             */
            NAME,
        }

        /**
         * An enum containing [OrderBy]'s known values, as well as an [_UNKNOWN] member.
         *
         * An instance of [OrderBy] can contain an unknown value in a couple of cases:
         * - It was deserialized from data that doesn't match any known member. For example, if the
         *   SDK is on an older version than the API, then the API may respond with new members that
         *   the SDK is unaware of.
         * - It was constructed with an arbitrary value using the [of] method.
         */
        enum class Value {
            /** Sort by when each user profile was created. This is the default. */
            CREATED_AT,
            /**
             * Sort by `name`, ignoring the case of ASCII letters. Profiles without a name come last
             * in either direction.
             */
            NAME,
            /** An enum member indicating that [OrderBy] was instantiated with an unknown value. */
            _UNKNOWN,
        }

        /**
         * Returns an enum member corresponding to this class instance's value, or [Value._UNKNOWN]
         * if the class was instantiated with an unknown value.
         *
         * Use the [known] method instead if you're certain the value is always known or if you want
         * to throw for the unknown case.
         */
        fun value(): Value =
            when (this) {
                CREATED_AT -> Value.CREATED_AT
                NAME -> Value.NAME
                else -> Value._UNKNOWN
            }

        /**
         * Returns an enum member corresponding to this class instance's value.
         *
         * Use the [value] method instead if you're uncertain the value is always known and don't
         * want to throw for the unknown case.
         *
         * @throws AnthropicInvalidDataException if this class instance's value is a not a known
         *   member.
         */
        fun known(): Known =
            when (this) {
                CREATED_AT -> Known.CREATED_AT
                NAME -> Known.NAME
                else -> throw AnthropicInvalidDataException("Unknown OrderBy: $value")
            }

        /**
         * Returns this class instance's primitive wire representation.
         *
         * This differs from the [toString] method because that method is primarily for debugging
         * and generally doesn't throw.
         *
         * @throws AnthropicInvalidDataException if this class instance's value does not have the
         *   expected primitive type.
         */
        fun asString(): String =
            _value().asString().orElseThrow {
                AnthropicInvalidDataException("Value is not a String")
            }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): OrderBy = apply {
            if (validated) {
                return@apply
            }

            known()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: AnthropicInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is OrderBy && value == other.value
        }

        override fun hashCode() = value.hashCode()

        override fun toString() = value.toString()
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is UserProfileListParams &&
            enforcementStatus == other.enforcementStatus &&
            limit == other.limit &&
            order == other.order &&
            orderBy == other.orderBy &&
            page == other.page &&
            betas == other.betas &&
            workspaceId == other.workspaceId &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            enforcementStatus,
            limit,
            order,
            orderBy,
            page,
            betas,
            workspaceId,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "UserProfileListParams{enforcementStatus=$enforcementStatus, limit=$limit, order=$order, orderBy=$orderBy, page=$page, betas=$betas, workspaceId=$workspaceId, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
