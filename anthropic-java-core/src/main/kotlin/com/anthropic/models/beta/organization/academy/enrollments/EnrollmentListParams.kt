package com.anthropic.models.beta.organization.academy.enrollments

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
import java.time.OffsetDateTime
import java.time.format.DateTimeFormatter
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the Academy Enrollments of the organization's members. Each one shows a member's progress in
 * one Claude Academy course.
 *
 * The list includes only current members' enrollments that count toward the organization. An
 * enrollment usually counts toward the organization that the member was signed in to when they
 * enrolled. An enrollment can leave the list without notice, such as when a member leaves the
 * organization or deletes their Claude Academy data.
 *
 * **Accepted credentials:** an Admin API key with the `read:academy` scope.
 *
 * This endpoint is available to Claude Enterprise organizations only. It is not available to Claude
 * Platform (Claude Console) organizations, or to organizations with HIPAA readiness enabled.
 */
class EnrollmentListParams
private constructor(
    private val limit: Long?,
    private val order: Order?,
    private val orderBy: OrderBy?,
    private val page: String?,
    private val updatedAtGt: OffsetDateTime?,
    private val updatedAtGte: OffsetDateTime?,
    private val updatedAtLt: OffsetDateTime?,
    private val updatedAtLte: OffsetDateTime?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Number of items to return per page.
     *
     * Defaults to `20`. Ranges from `1` to `1000`.
     */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /** Sort direction. Defaults to `desc`, newest first. */
    fun order(): Optional<Order> = Optional.ofNullable(order)

    /**
     * Timestamp field to sort by. Defaults to `created_at`. Enrollments with the same timestamp are
     * sorted by `id`.
     */
    fun orderBy(): Optional<OrderBy> = Optional.ofNullable(orderBy)

    /** Optionally set to the `next_page` token from the previous response. */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /**
     * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
     * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated slightly
     * before the timestamp.
     */
    fun updatedAtGt(): Optional<OffsetDateTime> = Optional.ofNullable(updatedAtGt)

    /**
     * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
     * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated slightly
     * before the timestamp.
     */
    fun updatedAtGte(): Optional<OffsetDateTime> = Optional.ofNullable(updatedAtGte)

    /**
     * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
     * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated slightly
     * before the timestamp.
     */
    fun updatedAtLt(): Optional<OffsetDateTime> = Optional.ofNullable(updatedAtLt)

    /**
     * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
     * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated slightly
     * before the timestamp.
     */
    fun updatedAtLte(): Optional<OffsetDateTime> = Optional.ofNullable(updatedAtLte)

    /** Optional header to specify the beta version(s) you want to use. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): EnrollmentListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [EnrollmentListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [EnrollmentListParams]. */
    class Builder internal constructor() {

        private var limit: Long? = null
        private var order: Order? = null
        private var orderBy: OrderBy? = null
        private var page: String? = null
        private var updatedAtGt: OffsetDateTime? = null
        private var updatedAtGte: OffsetDateTime? = null
        private var updatedAtLt: OffsetDateTime? = null
        private var updatedAtLte: OffsetDateTime? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(enrollmentListParams: EnrollmentListParams) = apply {
            limit = enrollmentListParams.limit
            order = enrollmentListParams.order
            orderBy = enrollmentListParams.orderBy
            page = enrollmentListParams.page
            updatedAtGt = enrollmentListParams.updatedAtGt
            updatedAtGte = enrollmentListParams.updatedAtGte
            updatedAtLt = enrollmentListParams.updatedAtLt
            updatedAtLte = enrollmentListParams.updatedAtLte
            betas = enrollmentListParams.betas?.toMutableList()
            additionalHeaders = enrollmentListParams.additionalHeaders.toBuilder()
            additionalQueryParams = enrollmentListParams.additionalQueryParams.toBuilder()
        }

        /**
         * Number of items to return per page.
         *
         * Defaults to `20`. Ranges from `1` to `1000`.
         */
        fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

        /** Sort direction. Defaults to `desc`, newest first. */
        fun order(order: Order?) = apply { this.order = order }

        /** Alias for calling [Builder.order] with `order.orElse(null)`. */
        fun order(order: Optional<Order>) = order(order.getOrNull())

        /**
         * Timestamp field to sort by. Defaults to `created_at`. Enrollments with the same timestamp
         * are sorted by `id`.
         */
        fun orderBy(orderBy: OrderBy?) = apply { this.orderBy = orderBy }

        /** Alias for calling [Builder.orderBy] with `orderBy.orElse(null)`. */
        fun orderBy(orderBy: Optional<OrderBy>) = orderBy(orderBy.getOrNull())

        /** Optionally set to the `next_page` token from the previous response. */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /**
         * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
         * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated
         * slightly before the timestamp.
         */
        fun updatedAtGt(updatedAtGt: OffsetDateTime?) = apply { this.updatedAtGt = updatedAtGt }

        /** Alias for calling [Builder.updatedAtGt] with `updatedAtGt.orElse(null)`. */
        fun updatedAtGt(updatedAtGt: Optional<OffsetDateTime>) =
            updatedAtGt(updatedAtGt.getOrNull())

        /**
         * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
         * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated
         * slightly before the timestamp.
         */
        fun updatedAtGte(updatedAtGte: OffsetDateTime?) = apply { this.updatedAtGte = updatedAtGte }

        /** Alias for calling [Builder.updatedAtGte] with `updatedAtGte.orElse(null)`. */
        fun updatedAtGte(updatedAtGte: Optional<OffsetDateTime>) =
            updatedAtGte(updatedAtGte.getOrNull())

        /**
         * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
         * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated
         * slightly before the timestamp.
         */
        fun updatedAtLt(updatedAtLt: OffsetDateTime?) = apply { this.updatedAtLt = updatedAtLt }

        /** Alias for calling [Builder.updatedAtLt] with `updatedAtLt.orElse(null)`. */
        fun updatedAtLt(updatedAtLt: Optional<OffsetDateTime>) =
            updatedAtLt(updatedAtLt.getOrNull())

        /**
         * Filter by `updated_at`, as an RFC 3339 timestamp. Set `order_by=updated_at` too. You can
         * combine [gte], [gt], [lte] and [lt]. [gte] and [gt] also return enrollments updated
         * slightly before the timestamp.
         */
        fun updatedAtLte(updatedAtLte: OffsetDateTime?) = apply { this.updatedAtLte = updatedAtLte }

        /** Alias for calling [Builder.updatedAtLte] with `updatedAtLte.orElse(null)`. */
        fun updatedAtLte(updatedAtLte: Optional<OffsetDateTime>) =
            updatedAtLte(updatedAtLte.getOrNull())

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
         * Returns an immutable instance of [EnrollmentListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): EnrollmentListParams =
            EnrollmentListParams(
                limit,
                order,
                orderBy,
                page,
                updatedAtGt,
                updatedAtGte,
                updatedAtLt,
                updatedAtLte,
                betas?.toImmutable(),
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
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                limit?.let { put("limit", it.toString()) }
                order?.let { put("order", it.toString()) }
                orderBy?.let { put("order_by", it.toString()) }
                page?.let { put("page", it) }
                updatedAtGt?.let {
                    put("updated_at[gt]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                updatedAtGte?.let {
                    put("updated_at[gte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                updatedAtLt?.let {
                    put("updated_at[lt]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                updatedAtLte?.let {
                    put("updated_at[lte]", DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(it))
                }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.academy.enrollments.list",
            route = "/v1/organizations/academy/enrollments",
            queryParams =
                listOf(
                    "limit",
                    "order",
                    "order_by",
                    "page",
                    "updated_at[gt]",
                    "updated_at[gte]",
                    "updated_at[lt]",
                    "updated_at[lte]",
                ),
        )

    /** Sort direction. Defaults to `desc`, newest first. */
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

            @JvmField val ASC = Order(JsonField.of("asc"))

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
            ASC,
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
            ASC,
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
     * Timestamp field to sort by. Defaults to `created_at`. Enrollments with the same timestamp are
     * sorted by `id`.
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

            @JvmField val CREATED_AT = OrderBy(JsonField.of("created_at"))

            @JvmField val UPDATED_AT = OrderBy(JsonField.of("updated_at"))

            @JvmStatic
            fun of(value: String): OrderBy =
                // Intern known values so `==` works
                when (value) {
                    "created_at" -> CREATED_AT
                    "updated_at" -> UPDATED_AT
                    else -> OrderBy(JsonField.of(value))
                }

            @JsonCreator
            @JvmStatic
            fun of(value: JsonField<String>): OrderBy =
                value.asString().getOrNull()?.let { of(it) } ?: OrderBy(value)
        }

        /** An enum containing [OrderBy]'s known values. */
        enum class Known {
            CREATED_AT,
            UPDATED_AT,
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
            CREATED_AT,
            UPDATED_AT,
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
                UPDATED_AT -> Value.UPDATED_AT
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
                UPDATED_AT -> Known.UPDATED_AT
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

        return other is EnrollmentListParams &&
            limit == other.limit &&
            order == other.order &&
            orderBy == other.orderBy &&
            page == other.page &&
            updatedAtGt == other.updatedAtGt &&
            updatedAtGte == other.updatedAtGte &&
            updatedAtLt == other.updatedAtLt &&
            updatedAtLte == other.updatedAtLte &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            limit,
            order,
            orderBy,
            page,
            updatedAtGt,
            updatedAtGte,
            updatedAtLt,
            updatedAtLte,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "EnrollmentListParams{limit=$limit, order=$order, orderBy=$orderBy, page=$page, updatedAtGt=$updatedAtGt, updatedAtGte=$updatedAtGte, updatedAtLt=$updatedAtLt, updatedAtLte=$updatedAtLte, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
