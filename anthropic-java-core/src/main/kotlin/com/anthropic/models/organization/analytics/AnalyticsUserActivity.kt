package com.anthropic.models.organization.analytics

import com.anthropic.core.ExcludeMissing
import com.anthropic.core.JsonField
import com.anthropic.core.JsonMissing
import com.anthropic.core.JsonValue
import com.anthropic.core.checkRequired
import com.anthropic.errors.AnthropicInvalidDataException
import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import java.time.LocalDate
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Per-user activity data for a given day. */
class AnalyticsUserActivity
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val chatMetrics: JsonField<AnalyticsChatMetrics>,
    private val claudeAppsTaggedRequestCount: JsonField<Long>,
    private val claudeCodeMetrics: JsonField<AnalyticsClaudeCodeMetrics>,
    private val connectorFileDownloadCount: JsonField<Long>,
    private val connectorFileUploadCount: JsonField<Long>,
    private val coworkMetrics: JsonField<AnalyticsCoworkMetrics>,
    private val designMetrics: JsonField<AnalyticsDesignMetrics>,
    private val distinctUserCount: JsonField<Long>,
    private val officeMetrics: JsonField<AnalyticsOfficeMetrics>,
    private val scienceMetrics: JsonField<AnalyticsScienceMetrics>,
    private val user: JsonField<AnalyticsUser>,
    private val webSearchCount: JsonField<Long>,
    private val chatCoworkUnifiedMetrics: JsonField<AnalyticsChatCoworkUnifiedMetrics>,
    private val claudeTagMetrics: JsonField<AnalyticsClaudeTagMetrics>,
    private val lastActivityDate: JsonField<LocalDate>,
    private val rbacGroupId: JsonField<String>,
    private val rbacGroupName: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("chat_metrics")
        @ExcludeMissing
        chatMetrics: JsonField<AnalyticsChatMetrics> = JsonMissing.of(),
        @JsonProperty("claude_apps_tagged_request_count")
        @ExcludeMissing
        claudeAppsTaggedRequestCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("claude_code_metrics")
        @ExcludeMissing
        claudeCodeMetrics: JsonField<AnalyticsClaudeCodeMetrics> = JsonMissing.of(),
        @JsonProperty("connector_file_download_count")
        @ExcludeMissing
        connectorFileDownloadCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("connector_file_upload_count")
        @ExcludeMissing
        connectorFileUploadCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("cowork_metrics")
        @ExcludeMissing
        coworkMetrics: JsonField<AnalyticsCoworkMetrics> = JsonMissing.of(),
        @JsonProperty("design_metrics")
        @ExcludeMissing
        designMetrics: JsonField<AnalyticsDesignMetrics> = JsonMissing.of(),
        @JsonProperty("distinct_user_count")
        @ExcludeMissing
        distinctUserCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("office_metrics")
        @ExcludeMissing
        officeMetrics: JsonField<AnalyticsOfficeMetrics> = JsonMissing.of(),
        @JsonProperty("science_metrics")
        @ExcludeMissing
        scienceMetrics: JsonField<AnalyticsScienceMetrics> = JsonMissing.of(),
        @JsonProperty("user") @ExcludeMissing user: JsonField<AnalyticsUser> = JsonMissing.of(),
        @JsonProperty("web_search_count")
        @ExcludeMissing
        webSearchCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("chat_cowork_unified_metrics")
        @ExcludeMissing
        chatCoworkUnifiedMetrics: JsonField<AnalyticsChatCoworkUnifiedMetrics> = JsonMissing.of(),
        @JsonProperty("claude_tag_metrics")
        @ExcludeMissing
        claudeTagMetrics: JsonField<AnalyticsClaudeTagMetrics> = JsonMissing.of(),
        @JsonProperty("last_activity_date")
        @ExcludeMissing
        lastActivityDate: JsonField<LocalDate> = JsonMissing.of(),
        @JsonProperty("rbac_group_id")
        @ExcludeMissing
        rbacGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rbac_group_name")
        @ExcludeMissing
        rbacGroupName: JsonField<String> = JsonMissing.of(),
    ) : this(
        chatMetrics,
        claudeAppsTaggedRequestCount,
        claudeCodeMetrics,
        connectorFileDownloadCount,
        connectorFileUploadCount,
        coworkMetrics,
        designMetrics,
        distinctUserCount,
        officeMetrics,
        scienceMetrics,
        user,
        webSearchCount,
        chatCoworkUnifiedMetrics,
        claudeTagMetrics,
        lastActivityDate,
        rbacGroupId,
        rbacGroupName,
        mutableMapOf(),
    )

    /**
     * Claude.ai activity metrics for a single user on a given day.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun chatMetrics(): AnalyticsChatMetrics = chatMetrics.getRequired("chat_metrics")

    /**
     * Number of the user's requests to Claude models that ran under a tag, across all products. A
     * request in a project counts if the project has a tag. Any other request counts if its chat or
     * session has one. A recent day's count can still grow. Null if tags aren't available to the
     * organization, the date range is over 31 days, rows are grouped, the request filters by
     * `rbac_group_id` or `project_id`, or the counts can't be read.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun claudeAppsTaggedRequestCount(): Optional<Long> =
        claudeAppsTaggedRequestCount.getOptional("claude_apps_tagged_request_count")

    /**
     * Claude Code activity metrics for a single user on a given day.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun claudeCodeMetrics(): AnalyticsClaudeCodeMetrics =
        claudeCodeMetrics.getRequired("claude_code_metrics")

    /**
     * Number of completed connector file downloads by the user, into any product. File content that
     * a connector takes or returns inside a tool call does not count, which leaves out the Google
     * Drive, Gmail and Microsoft 365 connectors. A transfer on a day when the user had no other
     * activity is not reported. Null if the organization has a customer-managed encryption key, on
     * a row filtered by project, when no covered day was measured, and when the value cannot be
     * read for the request. Counted from 2026-12-14; a date range that starts earlier covers only
     * the days since.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectorFileDownloadCount(): Optional<Long> =
        connectorFileDownloadCount.getOptional("connector_file_download_count")

    /**
     * Number of completed connector file uploads by the user, from any product. File content that a
     * connector takes or returns inside a tool call does not count, which leaves out the Google
     * Drive, Gmail and Microsoft 365 connectors. A transfer on a day when the user had no other
     * activity is not reported. Null if the organization has a customer-managed encryption key, on
     * a row filtered by project, when no covered day was measured, and when the value cannot be
     * read for the request. Counted from 2026-12-14; a date range that starts earlier covers only
     * the days since.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun connectorFileUploadCount(): Optional<Long> =
        connectorFileUploadCount.getOptional("connector_file_upload_count")

    /**
     * Cowork activity metrics for a single user on a given day.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun coworkMetrics(): AnalyticsCoworkMetrics = coworkMetrics.getRequired("cowork_metrics")

    /**
     * Claude Design activity metrics for a single user on a given day.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun designMetrics(): AnalyticsDesignMetrics = designMetrics.getRequired("design_metrics")

    /**
     * Number of distinct active users represented by this row. Only set for grouped rollups
     * (`group_by[]`); null for per-user rows. In date-range mode, recomputed as an exact distinct
     * count of the group's active members over the requested window, never a sum of per-day values.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun distinctUserCount(): Optional<Long> = distinctUserCount.getOptional("distinct_user_count")

    /**
     * Office Agent activity metrics for a single user on a given day, broken out by Office product.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun officeMetrics(): AnalyticsOfficeMetrics = officeMetrics.getRequired("office_metrics")

    /**
     * Claude Science activity metrics for a single user on a given day.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun scienceMetrics(): AnalyticsScienceMetrics = scienceMetrics.getRequired("science_metrics")

    /**
     * The user this row describes. Null on rows aggregated across users.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun user(): Optional<AnalyticsUser> = user.getOptional("user")

    /**
     * Number of web searches performed
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun webSearchCount(): Long = webSearchCount.getRequired("web_search_count")

    /**
     * Activity recorded while the member had Chat and Cowork unified (Cowork's features inside
     * claude.ai chat) turned on, split into `chat` (chat activity) and `sessions` (Cowork
     * activity). Omitted from the response where Chat and Cowork unified is not available.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun chatCoworkUnifiedMetrics(): Optional<AnalyticsChatCoworkUnifiedMetrics> =
        chatCoworkUnifiedMetrics.getOptional("chat_cowork_unified_metrics")

    /**
     * Claude Tag activity in Slack by a user who has linked a Claude account. Activity by Slack
     * users who have not linked an account appears only in the `/summaries` Claude Tag counts, so
     * these rows do not add up to those counts. Omitted from the response on deployments that do
     * not offer Claude Tag reporting.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun claudeTagMetrics(): Optional<AnalyticsClaudeTagMetrics> =
        claudeTagMetrics.getOptional("claude_tag_metrics")

    /**
     * Most recent UTC day (YYYY-MM-DD) on which the user had any counted activity, within the
     * requested window: equal to the requested `date` in single-day mode, and to the latest active
     * day from `starting_date` (inclusive) to `ending_date` (exclusive) in date-range rollup mode —
     * never a day earlier than the window start. On filtered requests (`filter[]`) only days
     * matching the filter count: with `filter[]=rbac_group_id:{id}` it is the last day the user was
     * active while a member of that group, consistent with the row's other metrics. On grouped
     * (`group_by[]`) rows it is the latest day any member of the group was active (the requested
     * `date` in single-day mode). Omitted from the response while last-activity reporting is not
     * enabled for this organization.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun lastActivityDate(): Optional<LocalDate> = lastActivityDate.getOptional("last_activity_date")

    /**
     * Tagged RBAC group identifier (`rbac_group_...`), matching the spend-limits API spelling.
     * Present only when the request grouped by `rbac_group_id`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rbacGroupId(): Optional<String> = rbacGroupId.getOptional("rbac_group_id")

    /**
     * Resolved RBAC group display name, alongside `rbac_group_id` when name resolution is
     * available. Null if the group has been deleted or its name could not be resolved;
     * `rbac_group_id` remains the stable key.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun rbacGroupName(): Optional<String> = rbacGroupName.getOptional("rbac_group_name")

    /**
     * Returns the raw JSON value of [chatMetrics].
     *
     * Unlike [chatMetrics], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("chat_metrics")
    @ExcludeMissing
    fun _chatMetrics(): JsonField<AnalyticsChatMetrics> = chatMetrics

    /**
     * Returns the raw JSON value of [claudeAppsTaggedRequestCount].
     *
     * Unlike [claudeAppsTaggedRequestCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("claude_apps_tagged_request_count")
    @ExcludeMissing
    fun _claudeAppsTaggedRequestCount(): JsonField<Long> = claudeAppsTaggedRequestCount

    /**
     * Returns the raw JSON value of [claudeCodeMetrics].
     *
     * Unlike [claudeCodeMetrics], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("claude_code_metrics")
    @ExcludeMissing
    fun _claudeCodeMetrics(): JsonField<AnalyticsClaudeCodeMetrics> = claudeCodeMetrics

    /**
     * Returns the raw JSON value of [connectorFileDownloadCount].
     *
     * Unlike [connectorFileDownloadCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("connector_file_download_count")
    @ExcludeMissing
    fun _connectorFileDownloadCount(): JsonField<Long> = connectorFileDownloadCount

    /**
     * Returns the raw JSON value of [connectorFileUploadCount].
     *
     * Unlike [connectorFileUploadCount], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("connector_file_upload_count")
    @ExcludeMissing
    fun _connectorFileUploadCount(): JsonField<Long> = connectorFileUploadCount

    /**
     * Returns the raw JSON value of [coworkMetrics].
     *
     * Unlike [coworkMetrics], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("cowork_metrics")
    @ExcludeMissing
    fun _coworkMetrics(): JsonField<AnalyticsCoworkMetrics> = coworkMetrics

    /**
     * Returns the raw JSON value of [designMetrics].
     *
     * Unlike [designMetrics], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("design_metrics")
    @ExcludeMissing
    fun _designMetrics(): JsonField<AnalyticsDesignMetrics> = designMetrics

    /**
     * Returns the raw JSON value of [distinctUserCount].
     *
     * Unlike [distinctUserCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("distinct_user_count")
    @ExcludeMissing
    fun _distinctUserCount(): JsonField<Long> = distinctUserCount

    /**
     * Returns the raw JSON value of [officeMetrics].
     *
     * Unlike [officeMetrics], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("office_metrics")
    @ExcludeMissing
    fun _officeMetrics(): JsonField<AnalyticsOfficeMetrics> = officeMetrics

    /**
     * Returns the raw JSON value of [scienceMetrics].
     *
     * Unlike [scienceMetrics], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("science_metrics")
    @ExcludeMissing
    fun _scienceMetrics(): JsonField<AnalyticsScienceMetrics> = scienceMetrics

    /**
     * Returns the raw JSON value of [user].
     *
     * Unlike [user], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user") @ExcludeMissing fun _user(): JsonField<AnalyticsUser> = user

    /**
     * Returns the raw JSON value of [webSearchCount].
     *
     * Unlike [webSearchCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("web_search_count")
    @ExcludeMissing
    fun _webSearchCount(): JsonField<Long> = webSearchCount

    /**
     * Returns the raw JSON value of [chatCoworkUnifiedMetrics].
     *
     * Unlike [chatCoworkUnifiedMetrics], this method doesn't throw if the JSON field has an
     * unexpected type.
     */
    @JsonProperty("chat_cowork_unified_metrics")
    @ExcludeMissing
    fun _chatCoworkUnifiedMetrics(): JsonField<AnalyticsChatCoworkUnifiedMetrics> =
        chatCoworkUnifiedMetrics

    /**
     * Returns the raw JSON value of [claudeTagMetrics].
     *
     * Unlike [claudeTagMetrics], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("claude_tag_metrics")
    @ExcludeMissing
    fun _claudeTagMetrics(): JsonField<AnalyticsClaudeTagMetrics> = claudeTagMetrics

    /**
     * Returns the raw JSON value of [lastActivityDate].
     *
     * Unlike [lastActivityDate], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("last_activity_date")
    @ExcludeMissing
    fun _lastActivityDate(): JsonField<LocalDate> = lastActivityDate

    /**
     * Returns the raw JSON value of [rbacGroupId].
     *
     * Unlike [rbacGroupId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rbac_group_id")
    @ExcludeMissing
    fun _rbacGroupId(): JsonField<String> = rbacGroupId

    /**
     * Returns the raw JSON value of [rbacGroupName].
     *
     * Unlike [rbacGroupName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("rbac_group_name")
    @ExcludeMissing
    fun _rbacGroupName(): JsonField<String> = rbacGroupName

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of [AnalyticsUserActivity].
         *
         * The following fields are required:
         * ```java
         * .chatMetrics()
         * .claudeAppsTaggedRequestCount()
         * .claudeCodeMetrics()
         * .connectorFileDownloadCount()
         * .connectorFileUploadCount()
         * .coworkMetrics()
         * .designMetrics()
         * .distinctUserCount()
         * .officeMetrics()
         * .scienceMetrics()
         * .user()
         * .webSearchCount()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [AnalyticsUserActivity]. */
    class Builder internal constructor() {

        private var chatMetrics: JsonField<AnalyticsChatMetrics>? = null
        private var claudeAppsTaggedRequestCount: JsonField<Long>? = null
        private var claudeCodeMetrics: JsonField<AnalyticsClaudeCodeMetrics>? = null
        private var connectorFileDownloadCount: JsonField<Long>? = null
        private var connectorFileUploadCount: JsonField<Long>? = null
        private var coworkMetrics: JsonField<AnalyticsCoworkMetrics>? = null
        private var designMetrics: JsonField<AnalyticsDesignMetrics>? = null
        private var distinctUserCount: JsonField<Long>? = null
        private var officeMetrics: JsonField<AnalyticsOfficeMetrics>? = null
        private var scienceMetrics: JsonField<AnalyticsScienceMetrics>? = null
        private var user: JsonField<AnalyticsUser>? = null
        private var webSearchCount: JsonField<Long>? = null
        private var chatCoworkUnifiedMetrics: JsonField<AnalyticsChatCoworkUnifiedMetrics> =
            JsonMissing.of()
        private var claudeTagMetrics: JsonField<AnalyticsClaudeTagMetrics> = JsonMissing.of()
        private var lastActivityDate: JsonField<LocalDate> = JsonMissing.of()
        private var rbacGroupId: JsonField<String> = JsonMissing.of()
        private var rbacGroupName: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(analyticsUserActivity: AnalyticsUserActivity) = apply {
            chatMetrics = analyticsUserActivity.chatMetrics
            claudeAppsTaggedRequestCount = analyticsUserActivity.claudeAppsTaggedRequestCount
            claudeCodeMetrics = analyticsUserActivity.claudeCodeMetrics
            connectorFileDownloadCount = analyticsUserActivity.connectorFileDownloadCount
            connectorFileUploadCount = analyticsUserActivity.connectorFileUploadCount
            coworkMetrics = analyticsUserActivity.coworkMetrics
            designMetrics = analyticsUserActivity.designMetrics
            distinctUserCount = analyticsUserActivity.distinctUserCount
            officeMetrics = analyticsUserActivity.officeMetrics
            scienceMetrics = analyticsUserActivity.scienceMetrics
            user = analyticsUserActivity.user
            webSearchCount = analyticsUserActivity.webSearchCount
            chatCoworkUnifiedMetrics = analyticsUserActivity.chatCoworkUnifiedMetrics
            claudeTagMetrics = analyticsUserActivity.claudeTagMetrics
            lastActivityDate = analyticsUserActivity.lastActivityDate
            rbacGroupId = analyticsUserActivity.rbacGroupId
            rbacGroupName = analyticsUserActivity.rbacGroupName
            additionalProperties = analyticsUserActivity.additionalProperties.toMutableMap()
        }

        /** Claude.ai activity metrics for a single user on a given day. */
        fun chatMetrics(chatMetrics: AnalyticsChatMetrics) = chatMetrics(JsonField.of(chatMetrics))

        /**
         * Sets [Builder.chatMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chatMetrics] with a well-typed [AnalyticsChatMetrics]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun chatMetrics(chatMetrics: JsonField<AnalyticsChatMetrics>) = apply {
            this.chatMetrics = chatMetrics
        }

        /**
         * Number of the user's requests to Claude models that ran under a tag, across all products.
         * A request in a project counts if the project has a tag. Any other request counts if its
         * chat or session has one. A recent day's count can still grow. Null if tags aren't
         * available to the organization, the date range is over 31 days, rows are grouped, the
         * request filters by `rbac_group_id` or `project_id`, or the counts can't be read.
         */
        fun claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount: Long?) =
            claudeAppsTaggedRequestCount(JsonField.ofNullable(claudeAppsTaggedRequestCount))

        /**
         * Alias for [Builder.claudeAppsTaggedRequestCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount: Long) =
            claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount as Long?)

        /**
         * Alias for calling [Builder.claudeAppsTaggedRequestCount] with
         * `claudeAppsTaggedRequestCount.orElse(null)`.
         */
        fun claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount: Optional<Long>) =
            claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount.getOrNull())

        /**
         * Sets [Builder.claudeAppsTaggedRequestCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeAppsTaggedRequestCount] with a well-typed [Long]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun claudeAppsTaggedRequestCount(claudeAppsTaggedRequestCount: JsonField<Long>) = apply {
            this.claudeAppsTaggedRequestCount = claudeAppsTaggedRequestCount
        }

        /** Claude Code activity metrics for a single user on a given day. */
        fun claudeCodeMetrics(claudeCodeMetrics: AnalyticsClaudeCodeMetrics) =
            claudeCodeMetrics(JsonField.of(claudeCodeMetrics))

        /**
         * Sets [Builder.claudeCodeMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeCodeMetrics] with a well-typed
         * [AnalyticsClaudeCodeMetrics] value instead. This method is primarily for setting the
         * field to an undocumented or not yet supported value.
         */
        fun claudeCodeMetrics(claudeCodeMetrics: JsonField<AnalyticsClaudeCodeMetrics>) = apply {
            this.claudeCodeMetrics = claudeCodeMetrics
        }

        /**
         * Number of completed connector file downloads by the user, into any product. File content
         * that a connector takes or returns inside a tool call does not count, which leaves out the
         * Google Drive, Gmail and Microsoft 365 connectors. A transfer on a day when the user had
         * no other activity is not reported. Null if the organization has a customer-managed
         * encryption key, on a row filtered by project, when no covered day was measured, and when
         * the value cannot be read for the request. Counted from 2026-12-14; a date range that
         * starts earlier covers only the days since.
         */
        fun connectorFileDownloadCount(connectorFileDownloadCount: Long?) =
            connectorFileDownloadCount(JsonField.ofNullable(connectorFileDownloadCount))

        /**
         * Alias for [Builder.connectorFileDownloadCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun connectorFileDownloadCount(connectorFileDownloadCount: Long) =
            connectorFileDownloadCount(connectorFileDownloadCount as Long?)

        /**
         * Alias for calling [Builder.connectorFileDownloadCount] with
         * `connectorFileDownloadCount.orElse(null)`.
         */
        fun connectorFileDownloadCount(connectorFileDownloadCount: Optional<Long>) =
            connectorFileDownloadCount(connectorFileDownloadCount.getOrNull())

        /**
         * Sets [Builder.connectorFileDownloadCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectorFileDownloadCount] with a well-typed [Long]
         * value instead. This method is primarily for setting the field to an undocumented or not
         * yet supported value.
         */
        fun connectorFileDownloadCount(connectorFileDownloadCount: JsonField<Long>) = apply {
            this.connectorFileDownloadCount = connectorFileDownloadCount
        }

        /**
         * Number of completed connector file uploads by the user, from any product. File content
         * that a connector takes or returns inside a tool call does not count, which leaves out the
         * Google Drive, Gmail and Microsoft 365 connectors. A transfer on a day when the user had
         * no other activity is not reported. Null if the organization has a customer-managed
         * encryption key, on a row filtered by project, when no covered day was measured, and when
         * the value cannot be read for the request. Counted from 2026-12-14; a date range that
         * starts earlier covers only the days since.
         */
        fun connectorFileUploadCount(connectorFileUploadCount: Long?) =
            connectorFileUploadCount(JsonField.ofNullable(connectorFileUploadCount))

        /**
         * Alias for [Builder.connectorFileUploadCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun connectorFileUploadCount(connectorFileUploadCount: Long) =
            connectorFileUploadCount(connectorFileUploadCount as Long?)

        /**
         * Alias for calling [Builder.connectorFileUploadCount] with
         * `connectorFileUploadCount.orElse(null)`.
         */
        fun connectorFileUploadCount(connectorFileUploadCount: Optional<Long>) =
            connectorFileUploadCount(connectorFileUploadCount.getOrNull())

        /**
         * Sets [Builder.connectorFileUploadCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.connectorFileUploadCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun connectorFileUploadCount(connectorFileUploadCount: JsonField<Long>) = apply {
            this.connectorFileUploadCount = connectorFileUploadCount
        }

        /** Cowork activity metrics for a single user on a given day. */
        fun coworkMetrics(coworkMetrics: AnalyticsCoworkMetrics) =
            coworkMetrics(JsonField.of(coworkMetrics))

        /**
         * Sets [Builder.coworkMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.coworkMetrics] with a well-typed
         * [AnalyticsCoworkMetrics] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun coworkMetrics(coworkMetrics: JsonField<AnalyticsCoworkMetrics>) = apply {
            this.coworkMetrics = coworkMetrics
        }

        /** Claude Design activity metrics for a single user on a given day. */
        fun designMetrics(designMetrics: AnalyticsDesignMetrics) =
            designMetrics(JsonField.of(designMetrics))

        /**
         * Sets [Builder.designMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.designMetrics] with a well-typed
         * [AnalyticsDesignMetrics] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun designMetrics(designMetrics: JsonField<AnalyticsDesignMetrics>) = apply {
            this.designMetrics = designMetrics
        }

        /**
         * Number of distinct active users represented by this row. Only set for grouped rollups
         * (`group_by[]`); null for per-user rows. In date-range mode, recomputed as an exact
         * distinct count of the group's active members over the requested window, never a sum of
         * per-day values.
         */
        fun distinctUserCount(distinctUserCount: Long?) =
            distinctUserCount(JsonField.ofNullable(distinctUserCount))

        /**
         * Alias for [Builder.distinctUserCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun distinctUserCount(distinctUserCount: Long) =
            distinctUserCount(distinctUserCount as Long?)

        /** Alias for calling [Builder.distinctUserCount] with `distinctUserCount.orElse(null)`. */
        fun distinctUserCount(distinctUserCount: Optional<Long>) =
            distinctUserCount(distinctUserCount.getOrNull())

        /**
         * Sets [Builder.distinctUserCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.distinctUserCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun distinctUserCount(distinctUserCount: JsonField<Long>) = apply {
            this.distinctUserCount = distinctUserCount
        }

        /**
         * Office Agent activity metrics for a single user on a given day, broken out by Office
         * product.
         */
        fun officeMetrics(officeMetrics: AnalyticsOfficeMetrics) =
            officeMetrics(JsonField.of(officeMetrics))

        /**
         * Sets [Builder.officeMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.officeMetrics] with a well-typed
         * [AnalyticsOfficeMetrics] value instead. This method is primarily for setting the field to
         * an undocumented or not yet supported value.
         */
        fun officeMetrics(officeMetrics: JsonField<AnalyticsOfficeMetrics>) = apply {
            this.officeMetrics = officeMetrics
        }

        /** Claude Science activity metrics for a single user on a given day. */
        fun scienceMetrics(scienceMetrics: AnalyticsScienceMetrics) =
            scienceMetrics(JsonField.of(scienceMetrics))

        /**
         * Sets [Builder.scienceMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.scienceMetrics] with a well-typed
         * [AnalyticsScienceMetrics] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun scienceMetrics(scienceMetrics: JsonField<AnalyticsScienceMetrics>) = apply {
            this.scienceMetrics = scienceMetrics
        }

        /** The user this row describes. Null on rows aggregated across users. */
        fun user(user: AnalyticsUser?) = user(JsonField.ofNullable(user))

        /** Alias for calling [Builder.user] with `user.orElse(null)`. */
        fun user(user: Optional<AnalyticsUser>) = user(user.getOrNull())

        /**
         * Sets [Builder.user] to an arbitrary JSON value.
         *
         * You should usually call [Builder.user] with a well-typed [AnalyticsUser] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun user(user: JsonField<AnalyticsUser>) = apply { this.user = user }

        /** Number of web searches performed */
        fun webSearchCount(webSearchCount: Long) = webSearchCount(JsonField.of(webSearchCount))

        /**
         * Sets [Builder.webSearchCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.webSearchCount] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun webSearchCount(webSearchCount: JsonField<Long>) = apply {
            this.webSearchCount = webSearchCount
        }

        /**
         * Activity recorded while the member had Chat and Cowork unified (Cowork's features inside
         * claude.ai chat) turned on, split into `chat` (chat activity) and `sessions` (Cowork
         * activity). Omitted from the response where Chat and Cowork unified is not available.
         */
        fun chatCoworkUnifiedMetrics(chatCoworkUnifiedMetrics: AnalyticsChatCoworkUnifiedMetrics?) =
            chatCoworkUnifiedMetrics(JsonField.ofNullable(chatCoworkUnifiedMetrics))

        /**
         * Alias for calling [Builder.chatCoworkUnifiedMetrics] with
         * `chatCoworkUnifiedMetrics.orElse(null)`.
         */
        fun chatCoworkUnifiedMetrics(
            chatCoworkUnifiedMetrics: Optional<AnalyticsChatCoworkUnifiedMetrics>
        ) = chatCoworkUnifiedMetrics(chatCoworkUnifiedMetrics.getOrNull())

        /**
         * Sets [Builder.chatCoworkUnifiedMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.chatCoworkUnifiedMetrics] with a well-typed
         * [AnalyticsChatCoworkUnifiedMetrics] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun chatCoworkUnifiedMetrics(
            chatCoworkUnifiedMetrics: JsonField<AnalyticsChatCoworkUnifiedMetrics>
        ) = apply { this.chatCoworkUnifiedMetrics = chatCoworkUnifiedMetrics }

        /**
         * Claude Tag activity in Slack by a user who has linked a Claude account. Activity by Slack
         * users who have not linked an account appears only in the `/summaries` Claude Tag counts,
         * so these rows do not add up to those counts. Omitted from the response on deployments
         * that do not offer Claude Tag reporting.
         */
        fun claudeTagMetrics(claudeTagMetrics: AnalyticsClaudeTagMetrics?) =
            claudeTagMetrics(JsonField.ofNullable(claudeTagMetrics))

        /** Alias for calling [Builder.claudeTagMetrics] with `claudeTagMetrics.orElse(null)`. */
        fun claudeTagMetrics(claudeTagMetrics: Optional<AnalyticsClaudeTagMetrics>) =
            claudeTagMetrics(claudeTagMetrics.getOrNull())

        /**
         * Sets [Builder.claudeTagMetrics] to an arbitrary JSON value.
         *
         * You should usually call [Builder.claudeTagMetrics] with a well-typed
         * [AnalyticsClaudeTagMetrics] value instead. This method is primarily for setting the field
         * to an undocumented or not yet supported value.
         */
        fun claudeTagMetrics(claudeTagMetrics: JsonField<AnalyticsClaudeTagMetrics>) = apply {
            this.claudeTagMetrics = claudeTagMetrics
        }

        /**
         * Most recent UTC day (YYYY-MM-DD) on which the user had any counted activity, within the
         * requested window: equal to the requested `date` in single-day mode, and to the latest
         * active day from `starting_date` (inclusive) to `ending_date` (exclusive) in date-range
         * rollup mode — never a day earlier than the window start. On filtered requests
         * (`filter[]`) only days matching the filter count: with `filter[]=rbac_group_id:{id}` it
         * is the last day the user was active while a member of that group, consistent with the
         * row's other metrics. On grouped (`group_by[]`) rows it is the latest day any member of
         * the group was active (the requested `date` in single-day mode). Omitted from the response
         * while last-activity reporting is not enabled for this organization.
         */
        fun lastActivityDate(lastActivityDate: LocalDate?) =
            lastActivityDate(JsonField.ofNullable(lastActivityDate))

        /** Alias for calling [Builder.lastActivityDate] with `lastActivityDate.orElse(null)`. */
        fun lastActivityDate(lastActivityDate: Optional<LocalDate>) =
            lastActivityDate(lastActivityDate.getOrNull())

        /**
         * Sets [Builder.lastActivityDate] to an arbitrary JSON value.
         *
         * You should usually call [Builder.lastActivityDate] with a well-typed [LocalDate] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun lastActivityDate(lastActivityDate: JsonField<LocalDate>) = apply {
            this.lastActivityDate = lastActivityDate
        }

        /**
         * Tagged RBAC group identifier (`rbac_group_...`), matching the spend-limits API spelling.
         * Present only when the request grouped by `rbac_group_id`.
         */
        fun rbacGroupId(rbacGroupId: String?) = rbacGroupId(JsonField.ofNullable(rbacGroupId))

        /** Alias for calling [Builder.rbacGroupId] with `rbacGroupId.orElse(null)`. */
        fun rbacGroupId(rbacGroupId: Optional<String>) = rbacGroupId(rbacGroupId.getOrNull())

        /**
         * Sets [Builder.rbacGroupId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rbacGroupId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rbacGroupId(rbacGroupId: JsonField<String>) = apply { this.rbacGroupId = rbacGroupId }

        /**
         * Resolved RBAC group display name, alongside `rbac_group_id` when name resolution is
         * available. Null if the group has been deleted or its name could not be resolved;
         * `rbac_group_id` remains the stable key.
         */
        fun rbacGroupName(rbacGroupName: String?) =
            rbacGroupName(JsonField.ofNullable(rbacGroupName))

        /** Alias for calling [Builder.rbacGroupName] with `rbacGroupName.orElse(null)`. */
        fun rbacGroupName(rbacGroupName: Optional<String>) =
            rbacGroupName(rbacGroupName.getOrNull())

        /**
         * Sets [Builder.rbacGroupName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.rbacGroupName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun rbacGroupName(rbacGroupName: JsonField<String>) = apply {
            this.rbacGroupName = rbacGroupName
        }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [AnalyticsUserActivity].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .chatMetrics()
         * .claudeAppsTaggedRequestCount()
         * .claudeCodeMetrics()
         * .connectorFileDownloadCount()
         * .connectorFileUploadCount()
         * .coworkMetrics()
         * .designMetrics()
         * .distinctUserCount()
         * .officeMetrics()
         * .scienceMetrics()
         * .user()
         * .webSearchCount()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): AnalyticsUserActivity =
            AnalyticsUserActivity(
                checkRequired("chatMetrics", chatMetrics),
                checkRequired("claudeAppsTaggedRequestCount", claudeAppsTaggedRequestCount),
                checkRequired("claudeCodeMetrics", claudeCodeMetrics),
                checkRequired("connectorFileDownloadCount", connectorFileDownloadCount),
                checkRequired("connectorFileUploadCount", connectorFileUploadCount),
                checkRequired("coworkMetrics", coworkMetrics),
                checkRequired("designMetrics", designMetrics),
                checkRequired("distinctUserCount", distinctUserCount),
                checkRequired("officeMetrics", officeMetrics),
                checkRequired("scienceMetrics", scienceMetrics),
                checkRequired("user", user),
                checkRequired("webSearchCount", webSearchCount),
                chatCoworkUnifiedMetrics,
                claudeTagMetrics,
                lastActivityDate,
                rbacGroupId,
                rbacGroupName,
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws AnthropicInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): AnalyticsUserActivity = apply {
        if (validated) {
            return@apply
        }

        chatMetrics().validate()
        claudeAppsTaggedRequestCount()
        claudeCodeMetrics().validate()
        connectorFileDownloadCount()
        connectorFileUploadCount()
        coworkMetrics().validate()
        designMetrics().validate()
        distinctUserCount()
        officeMetrics().validate()
        scienceMetrics().validate()
        user().ifPresent { it.validate() }
        webSearchCount()
        chatCoworkUnifiedMetrics().ifPresent { it.validate() }
        claudeTagMetrics().ifPresent { it.validate() }
        lastActivityDate()
        rbacGroupId()
        rbacGroupName()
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
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic
    internal fun validity(): Int =
        (chatMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (if (claudeAppsTaggedRequestCount.asKnown().isPresent) 1 else 0) +
            (claudeCodeMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (if (connectorFileDownloadCount.asKnown().isPresent) 1 else 0) +
            (if (connectorFileUploadCount.asKnown().isPresent) 1 else 0) +
            (coworkMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (designMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (if (distinctUserCount.asKnown().isPresent) 1 else 0) +
            (officeMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (scienceMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (user.asKnown().getOrNull()?.validity() ?: 0) +
            (if (webSearchCount.asKnown().isPresent) 1 else 0) +
            (chatCoworkUnifiedMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (claudeTagMetrics.asKnown().getOrNull()?.validity() ?: 0) +
            (if (lastActivityDate.asKnown().isPresent) 1 else 0) +
            (if (rbacGroupId.asKnown().isPresent) 1 else 0) +
            (if (rbacGroupName.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is AnalyticsUserActivity &&
            chatMetrics == other.chatMetrics &&
            claudeAppsTaggedRequestCount == other.claudeAppsTaggedRequestCount &&
            claudeCodeMetrics == other.claudeCodeMetrics &&
            connectorFileDownloadCount == other.connectorFileDownloadCount &&
            connectorFileUploadCount == other.connectorFileUploadCount &&
            coworkMetrics == other.coworkMetrics &&
            designMetrics == other.designMetrics &&
            distinctUserCount == other.distinctUserCount &&
            officeMetrics == other.officeMetrics &&
            scienceMetrics == other.scienceMetrics &&
            user == other.user &&
            webSearchCount == other.webSearchCount &&
            chatCoworkUnifiedMetrics == other.chatCoworkUnifiedMetrics &&
            claudeTagMetrics == other.claudeTagMetrics &&
            lastActivityDate == other.lastActivityDate &&
            rbacGroupId == other.rbacGroupId &&
            rbacGroupName == other.rbacGroupName &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            chatMetrics,
            claudeAppsTaggedRequestCount,
            claudeCodeMetrics,
            connectorFileDownloadCount,
            connectorFileUploadCount,
            coworkMetrics,
            designMetrics,
            distinctUserCount,
            officeMetrics,
            scienceMetrics,
            user,
            webSearchCount,
            chatCoworkUnifiedMetrics,
            claudeTagMetrics,
            lastActivityDate,
            rbacGroupId,
            rbacGroupName,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "AnalyticsUserActivity{chatMetrics=$chatMetrics, claudeAppsTaggedRequestCount=$claudeAppsTaggedRequestCount, claudeCodeMetrics=$claudeCodeMetrics, connectorFileDownloadCount=$connectorFileDownloadCount, connectorFileUploadCount=$connectorFileUploadCount, coworkMetrics=$coworkMetrics, designMetrics=$designMetrics, distinctUserCount=$distinctUserCount, officeMetrics=$officeMetrics, scienceMetrics=$scienceMetrics, user=$user, webSearchCount=$webSearchCount, chatCoworkUnifiedMetrics=$chatCoworkUnifiedMetrics, claudeTagMetrics=$claudeTagMetrics, lastActivityDate=$lastActivityDate, rbacGroupId=$rbacGroupId, rbacGroupName=$rbacGroupName, additionalProperties=$additionalProperties}"
}
