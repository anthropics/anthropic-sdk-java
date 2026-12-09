package com.anthropic.models.beta.organization.analytics.plugins

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsOrder
import com.anthropic.models.beta.organization.analytics.BetaAnalyticsPluginGroupBy
import java.time.LocalDate
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * Get per-plugin install + invocation usage for a given day, with pagination.
 *
 * Returns plugin usage metrics for the organization across Claude Code, Cowork, and Chat and Cowork
 * unified (Cowork's features inside claude.ai chat), sorted by plugin name. The `plugin_name` value
 * `third-party` is an aggregate bucket, not a plugin: it collects plugin activity, from any
 * surface, for which the reporting client did not provide a plugin name — so an organization's own
 * plugins can contribute both to their own named rows and to this bucket.
 *
 * The `plugin_name` value `anthropic-skills` is usually not a plugin that members installed. It
 * collects use of skills that the Claude desktop app adds to some of the Cowork and Claude Code
 * sessions it runs, such as Anthropic's built-in skills and skills enabled on a member's account.
 * Skills used in chat or in cloud sessions almost never add to this row. So it can fall even when
 * skill use does not, for example when work moves to chat or cloud sessions after Chat and Cowork
 * unified is turned on.
 *
 * Skill use recorded without any plugin is in no `/plugins` row. `third-party` does not collect it,
 * because that row is for plugins whose name was not provided. Outside those desktop sessions, this
 * can include skills enabled on a member's account. Use `/skills` to track skill use.
 *
 * Use `group_by[]` to break usage out per member, per RBAC group, or per product surface, and
 * `filter[]` to scope results; the parameter descriptions list the supported dimensions. Requires
 * an API key with the `read:analytics` scope. `starting_date` / `ending_date` select range-rollup
 * mode like `/skills`.
 */
class PluginListParams
private constructor(
    private val date: LocalDate?,
    private val endingDate: LocalDate?,
    private val filter: List<String>?,
    private val groupBy: List<BetaAnalyticsPluginGroupBy>?,
    private val limit: Long?,
    private val order: BetaAnalyticsOrder?,
    private val orderBy: String?,
    private val page: String?,
    private val startingDate: LocalDate?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * UTC date in YYYY-MM-DD format. The day to get plugin usage for. Data is typically available
     * with a 1-day lag (varies by query; the error for a too-recent date names the latest available
     * day) and may be revised by a few percent over the following days. No earlier than 2026-01-01.
     */
    fun date(): Optional<LocalDate> = Optional.ofNullable(date)

    /**
     * UTC date in YYYY-MM-DD format. End of the date range (exclusive); only valid with
     * `starting_date`. Data is typically available with a 1-day lag (varies by query; the error for
     * a too-recent date names the latest available day), so this can be at most today — which is
     * also the default when omitted, resolved once when the first page is served and reused for the
     * rest of the pagination sequence. At most 366 days after `starting_date`.
     */
    fun endingDate(): Optional<LocalDate> = Optional.ofNullable(endingDate)

    /**
     * Filters as `dimension:value`, e.g. `filter[]=rbac_group_id:{id}`. Repeat the param for OR
     * within a dimension and across dimensions for AND. Supported dimensions on this endpoint:
     * `plugin_name`, `product`, `rbac_group_id`, `user_id`. Value forms: `plugin_name` matches
     * case-insensitively; `product` is `chat_cowork_unified`, `claude_code`, or `cowork` (the only
     * surfaces with plugin attribution); `rbac_group_id` takes the tagged id (`rbac_group_...`, as
     * emitted in responses and by the spend-limits API) or a bare group UUID, and matches users who
     * held the group at any point during each covered UTC day (time-of-usage attribution);
     * `user_id` takes a tagged user id (`user_...`), as emitted in responses. An unsupported
     * dimension returns 400. At most 100 entries. `chat_cowork_unified` is accepted as a `product`
     * value only where Chat and Cowork unified is available.
     */
    fun filter(): Optional<List<String>> = Optional.ofNullable(filter)

    /**
     * Dimensions to break results out by (e.g. `group_by[]=user_id`). Supported on this endpoint:
     * `product`, `rbac_group_id`, `user_id`. On this endpoint `product` takes the values
     * `chat_cowork_unified`, `claude_code`, or `cowork` only (the surfaces with plugin
     * attribution). Grouped rows carry the requested dimension values as additional fields and
     * paginate like ungrouped responses via `next_page`; an unsupported dimension returns 400.
     * `rbac_group_id` attributes a user to every group they held at any point during each covered
     * UTC day, so grouped rows are not an exclusive partition and can sum above org-level totals.
     * At most 100 entries.
     */
    fun groupBy(): Optional<List<BetaAnalyticsPluginGroupBy>> = Optional.ofNullable(groupBy)

    /** Number of results per page (1-1000, default 100). */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * Sort direction: `asc` or `desc`. Defaults to `asc` for the endpoint's sort column and to
     * `desc` when `order_by` names a metric (a top-N ranking). Applies to `order_by`, or to the
     * endpoint's default sort field when `order_by` is omitted.
     */
    fun order(): Optional<BetaAnalyticsOrder> = Optional.ofNullable(order)

    /**
     * Sort field. Supported on this endpoint: `plugin_name`, `distinct_user_count`,
     * `install_count`, `invocation_count`. An unsupported value returns 400. The default is
     * `plugin_name`. Sending it, or `order` without `order_by`, returns 400 if the request also has
     * `group_by[]` or a filter on `product`, `rbac_group_id`, or `user_id`.
     */
    fun orderBy(): Optional<String> = Optional.ofNullable(orderBy)

    /** Opaque cursor from a previous response's `next_page` field. */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /**
     * UTC date in YYYY-MM-DD format. Start of a date range (inclusive). Enables rollup mode: one
     * row per entity aggregated over the whole range — addable counters are summed across days, and
     * a distinct count is never summed where summing could double-count (a field's range value is
     * recomputed exactly over the window, approximate via HLL with typical error under 2%, null, or
     * — for the creation-event counts, whose per-day values cannot overlap — a per-day sum that is
     * itself exact; each field's own description says which). Use either `date` or `starting_date`,
     * not both. Data is typically available with a 1-day lag (varies by query; the error for a
     * too-recent date names the latest available day) and may be revised by a few percent over the
     * following days. No earlier than 2026-01-01.
     */
    fun startingDate(): Optional<LocalDate> = Optional.ofNullable(startingDate)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): PluginListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [PluginListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PluginListParams]. */
    class Builder internal constructor() {

        private var date: LocalDate? = null
        private var endingDate: LocalDate? = null
        private var filter: MutableList<String>? = null
        private var groupBy: MutableList<BetaAnalyticsPluginGroupBy>? = null
        private var limit: Long? = null
        private var order: BetaAnalyticsOrder? = null
        private var orderBy: String? = null
        private var page: String? = null
        private var startingDate: LocalDate? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(pluginListParams: PluginListParams) = apply {
            date = pluginListParams.date
            endingDate = pluginListParams.endingDate
            filter = pluginListParams.filter?.toMutableList()
            groupBy = pluginListParams.groupBy?.toMutableList()
            limit = pluginListParams.limit
            order = pluginListParams.order
            orderBy = pluginListParams.orderBy
            page = pluginListParams.page
            startingDate = pluginListParams.startingDate
            additionalHeaders = pluginListParams.additionalHeaders.toBuilder()
            additionalQueryParams = pluginListParams.additionalQueryParams.toBuilder()
        }

        /**
         * UTC date in YYYY-MM-DD format. The day to get plugin usage for. Data is typically
         * available with a 1-day lag (varies by query; the error for a too-recent date names the
         * latest available day) and may be revised by a few percent over the following days. No
         * earlier than 2026-01-01.
         */
        fun date(date: LocalDate?) = apply { this.date = date }

        /** Alias for calling [Builder.date] with `date.orElse(null)`. */
        fun date(date: Optional<LocalDate>) = date(date.getOrNull())

        /**
         * UTC date in YYYY-MM-DD format. End of the date range (exclusive); only valid with
         * `starting_date`. Data is typically available with a 1-day lag (varies by query; the error
         * for a too-recent date names the latest available day), so this can be at most today —
         * which is also the default when omitted, resolved once when the first page is served and
         * reused for the rest of the pagination sequence. At most 366 days after `starting_date`.
         */
        fun endingDate(endingDate: LocalDate?) = apply { this.endingDate = endingDate }

        /** Alias for calling [Builder.endingDate] with `endingDate.orElse(null)`. */
        fun endingDate(endingDate: Optional<LocalDate>) = endingDate(endingDate.getOrNull())

        /**
         * Filters as `dimension:value`, e.g. `filter[]=rbac_group_id:{id}`. Repeat the param for OR
         * within a dimension and across dimensions for AND. Supported dimensions on this endpoint:
         * `plugin_name`, `product`, `rbac_group_id`, `user_id`. Value forms: `plugin_name` matches
         * case-insensitively; `product` is `chat_cowork_unified`, `claude_code`, or `cowork` (the
         * only surfaces with plugin attribution); `rbac_group_id` takes the tagged id
         * (`rbac_group_...`, as emitted in responses and by the spend-limits API) or a bare group
         * UUID, and matches users who held the group at any point during each covered UTC day
         * (time-of-usage attribution); `user_id` takes a tagged user id (`user_...`), as emitted in
         * responses. An unsupported dimension returns 400. At most 100 entries.
         * `chat_cowork_unified` is accepted as a `product` value only where Chat and Cowork unified
         * is available.
         */
        fun filter(filter: List<String>?) = apply { this.filter = filter?.toMutableList() }

        /** Alias for calling [Builder.filter] with `filter.orElse(null)`. */
        fun filter(filter: Optional<List<String>>) = filter(filter.getOrNull())

        /**
         * Adds a single [String] to [Builder.filter].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addFilter(filter: String) = apply {
            this.filter = (this.filter ?: mutableListOf()).apply { add(filter) }
        }

        /**
         * Dimensions to break results out by (e.g. `group_by[]=user_id`). Supported on this
         * endpoint: `product`, `rbac_group_id`, `user_id`. On this endpoint `product` takes the
         * values `chat_cowork_unified`, `claude_code`, or `cowork` only (the surfaces with plugin
         * attribution). Grouped rows carry the requested dimension values as additional fields and
         * paginate like ungrouped responses via `next_page`; an unsupported dimension returns 400.
         * `rbac_group_id` attributes a user to every group they held at any point during each
         * covered UTC day, so grouped rows are not an exclusive partition and can sum above
         * org-level totals. At most 100 entries.
         */
        fun groupBy(groupBy: List<BetaAnalyticsPluginGroupBy>?) = apply {
            this.groupBy = groupBy?.toMutableList()
        }

        /** Alias for calling [Builder.groupBy] with `groupBy.orElse(null)`. */
        fun groupBy(groupBy: Optional<List<BetaAnalyticsPluginGroupBy>>) =
            groupBy(groupBy.getOrNull())

        /**
         * Adds a single [BetaAnalyticsPluginGroupBy] to [Builder.groupBy].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addGroupBy(groupBy: BetaAnalyticsPluginGroupBy) = apply {
            this.groupBy = (this.groupBy ?: mutableListOf()).apply { add(groupBy) }
        }

        /** Number of results per page (1-1000, default 100). */
        fun limit(limit: Long?) = apply { this.limit = limit }

        /**
         * Alias for [Builder.limit].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun limit(limit: Long) = limit(limit as Long?)

        /** Alias for calling [Builder.limit] with `limit.orElse(null)`. */
        fun limit(limit: Optional<Long>) = limit(limit.getOrNull())

        /**
         * Sort direction: `asc` or `desc`. Defaults to `asc` for the endpoint's sort column and to
         * `desc` when `order_by` names a metric (a top-N ranking). Applies to `order_by`, or to the
         * endpoint's default sort field when `order_by` is omitted.
         */
        fun order(order: BetaAnalyticsOrder?) = apply { this.order = order }

        /** Alias for calling [Builder.order] with `order.orElse(null)`. */
        fun order(order: Optional<BetaAnalyticsOrder>) = order(order.getOrNull())

        /**
         * Sort field. Supported on this endpoint: `plugin_name`, `distinct_user_count`,
         * `install_count`, `invocation_count`. An unsupported value returns 400. The default is
         * `plugin_name`. Sending it, or `order` without `order_by`, returns 400 if the request also
         * has `group_by[]` or a filter on `product`, `rbac_group_id`, or `user_id`.
         */
        fun orderBy(orderBy: String?) = apply { this.orderBy = orderBy }

        /** Alias for calling [Builder.orderBy] with `orderBy.orElse(null)`. */
        fun orderBy(orderBy: Optional<String>) = orderBy(orderBy.getOrNull())

        /** Opaque cursor from a previous response's `next_page` field. */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /**
         * UTC date in YYYY-MM-DD format. Start of a date range (inclusive). Enables rollup mode:
         * one row per entity aggregated over the whole range — addable counters are summed across
         * days, and a distinct count is never summed where summing could double-count (a field's
         * range value is recomputed exactly over the window, approximate via HLL with typical error
         * under 2%, null, or — for the creation-event counts, whose per-day values cannot overlap —
         * a per-day sum that is itself exact; each field's own description says which). Use either
         * `date` or `starting_date`, not both. Data is typically available with a 1-day lag (varies
         * by query; the error for a too-recent date names the latest available day) and may be
         * revised by a few percent over the following days. No earlier than 2026-01-01.
         */
        fun startingDate(startingDate: LocalDate?) = apply { this.startingDate = startingDate }

        /** Alias for calling [Builder.startingDate] with `startingDate.orElse(null)`. */
        fun startingDate(startingDate: Optional<LocalDate>) = startingDate(startingDate.getOrNull())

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
         * Returns an immutable instance of [PluginListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): PluginListParams =
            PluginListParams(
                date,
                endingDate,
                filter?.toImmutable(),
                groupBy?.toImmutable(),
                limit,
                order,
                orderBy,
                page,
                startingDate,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                date?.let { put("date", it.toString()) }
                endingDate?.let { put("ending_date", it.toString()) }
                filter?.forEach { put("filter[]", it) }
                groupBy?.forEach { put("group_by[]", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                order?.let { put("order", it.toString()) }
                orderBy?.let { put("order_by", it) }
                page?.let { put("page", it) }
                startingDate?.let { put("starting_date", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.analytics.plugins.list",
            route = "/v1/organizations/analytics/plugins",
            queryParams =
                listOf(
                    "date",
                    "ending_date",
                    "filter",
                    "group_by",
                    "limit",
                    "order",
                    "order_by",
                    "page",
                    "starting_date",
                ),
            contentQueryParams = listOf("filter"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PluginListParams &&
            date == other.date &&
            endingDate == other.endingDate &&
            filter == other.filter &&
            groupBy == other.groupBy &&
            limit == other.limit &&
            order == other.order &&
            orderBy == other.orderBy &&
            page == other.page &&
            startingDate == other.startingDate &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            date,
            endingDate,
            filter,
            groupBy,
            limit,
            order,
            orderBy,
            page,
            startingDate,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "PluginListParams{date=$date, endingDate=$endingDate, filter=$filter, groupBy=$groupBy, limit=$limit, order=$order, orderBy=$orderBy, page=$page, startingDate=$startingDate, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
