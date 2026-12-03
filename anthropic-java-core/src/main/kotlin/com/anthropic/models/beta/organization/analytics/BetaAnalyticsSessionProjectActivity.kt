package com.anthropic.models.beta.organization.analytics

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
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** Per-project activity data for a given day, for projects in the new projects experience. */
class BetaAnalyticsSessionProjectActivity
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val attributedListPrice: JsonField<String>,
    private val createdAt: JsonField<OffsetDateTime>,
    private val createdBy: JsonField<BetaAnalyticsProjectCreatorActor>,
    private val currency: JsonField<String>,
    private val distinctSessionCount: JsonField<Long>,
    private val distinctUserCount: JsonField<Long>,
    private val estimatedOverageSpend: JsonField<String>,
    private val messageCount: JsonField<Long>,
    private val projectId: JsonField<String>,
    private val projectName: JsonField<String>,
    private val projectStatus: JsonField<BetaAnalyticsSessionProjectStatus>,
    private val product: JsonField<String>,
    private val rbacGroupId: JsonField<String>,
    private val rbacGroupName: JsonField<String>,
    private val userId: JsonField<String>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("attributed_list_price")
        @ExcludeMissing
        attributedListPrice: JsonField<String> = JsonMissing.of(),
        @JsonProperty("created_at")
        @ExcludeMissing
        createdAt: JsonField<OffsetDateTime> = JsonMissing.of(),
        @JsonProperty("created_by")
        @ExcludeMissing
        createdBy: JsonField<BetaAnalyticsProjectCreatorActor> = JsonMissing.of(),
        @JsonProperty("currency") @ExcludeMissing currency: JsonField<String> = JsonMissing.of(),
        @JsonProperty("distinct_session_count")
        @ExcludeMissing
        distinctSessionCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("distinct_user_count")
        @ExcludeMissing
        distinctUserCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("estimated_overage_spend")
        @ExcludeMissing
        estimatedOverageSpend: JsonField<String> = JsonMissing.of(),
        @JsonProperty("message_count")
        @ExcludeMissing
        messageCount: JsonField<Long> = JsonMissing.of(),
        @JsonProperty("project_id") @ExcludeMissing projectId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("project_name")
        @ExcludeMissing
        projectName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("project_status")
        @ExcludeMissing
        projectStatus: JsonField<BetaAnalyticsSessionProjectStatus> = JsonMissing.of(),
        @JsonProperty("product") @ExcludeMissing product: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rbac_group_id")
        @ExcludeMissing
        rbacGroupId: JsonField<String> = JsonMissing.of(),
        @JsonProperty("rbac_group_name")
        @ExcludeMissing
        rbacGroupName: JsonField<String> = JsonMissing.of(),
        @JsonProperty("user_id") @ExcludeMissing userId: JsonField<String> = JsonMissing.of(),
    ) : this(
        attributedListPrice,
        createdAt,
        createdBy,
        currency,
        distinctSessionCount,
        distinctUserCount,
        estimatedOverageSpend,
        messageCount,
        projectId,
        projectName,
        projectStatus,
        product,
        rbacGroupId,
        rbacGroupName,
        userId,
        mutableMapOf(),
    )

    /**
     * List-price (rate-card) value of the requests sessions made in this project, as a decimal
     * string in the minor unit of `currency`. Undiscounted, and it does not tie to billed spend.
     * Null under the same conditions as `estimated_overage_spend`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun attributedListPrice(): Optional<String> =
        attributedListPrice.getOptional("attributed_list_price")

    /**
     * Project creation timestamp in RFC 3339 format. Null if no creation was recorded.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdAt(): Optional<OffsetDateTime> = createdAt.getOptional("created_at")

    /**
     * User who created the project. Null if no creation was recorded, or if the creator's account
     * no longer exists.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun createdBy(): Optional<BetaAnalyticsProjectCreatorActor> =
        createdBy.getOptional("created_by")

    /**
     * Currency for this row's monetary fields (`estimated_overage_spend` and
     * `attributed_list_price`), as an uppercase ISO-4217 code. Always "USD" when either amount is
     * populated; null whenever both amounts are null.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun currency(): Optional<String> = currency.getOptional("currency")

    /**
     * Number of sessions (the project chat or a thread) that made at least one request to Claude. A
     * failed or cancelled request counts only if its list price is above zero. Null on aggregated
     * rows where a distinct count cannot be computed.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun distinctSessionCount(): Optional<Long> =
        distinctSessionCount.getOptional("distinct_session_count")

    /**
     * Number of distinct users with activity in the project on the requested day, or, in date-range
     * mode, over the requested window — recomputed as an exact distinct count over the window's
     * per-member daily rows, never a sum of per-day values. A user has activity if they sent a
     * message, or if a session or routine they started made a request to Claude. A failed or
     * cancelled request counts only if its list price is above zero.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun distinctUserCount(): Long = distinctUserCount.getRequired("distinct_user_count")

    /**
     * Estimated overage spend attributed to this project, as a decimal string in the minor unit of
     * `currency` (cents for USD): an allocation of each member's daily post-discount, pre-credit
     * metered overage spend on each product these sessions billed under, across that member's
     * projects, in proportion to the list price of the requests their sessions made in each. Usage
     * outside a project is not represented. An estimate, not a billing number. Null when spend
     * reporting is not enabled for this organization or spend data is temporarily unavailable.
     * Date-range rollup mode returns the window's sum.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun estimatedOverageSpend(): Optional<String> =
        estimatedOverageSpend.getOptional("estimated_overage_spend")

    /**
     * Number of messages users sent in the project on the requested day
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun messageCount(): Long = messageCount.getRequired("message_count")

    /**
     * Tagged project identifier (e.g. `chan_...`)
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun projectId(): String = projectId.getRequired("project_id")

    /**
     * Name a member gave the project. Null when there is no name to show: the project has no name,
     * is private, is deleted, or cannot be resolved.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun projectName(): Optional<String> = projectName.getOptional("project_name")

    /**
     * State of the project now, not on the requested day. `active` or `archived`, or null when the
     * project is deleted or cannot be resolved. More values may be added.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun projectStatus(): Optional<BetaAnalyticsSessionProjectStatus> =
        projectStatus.getOptional("project_status")

    /**
     * Product the project's usage bills under for its whole life, set when the project is created:
     * `claude_code` or `chat_cowork_unified` (Chat and Cowork unified). Omitted when the product is
     * not known. More values may be added. Not a `group_by[]` or `filter[]` dimension here.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun product(): Optional<String> = product.getOptional("product")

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
     * Tagged user identifier (e.g. `user_...`). Present only when the request grouped by `user_id`.
     *
     * @throws AnthropicInvalidDataException if the JSON field has an unexpected type (e.g. if the
     *   server responded with an unexpected value).
     */
    fun userId(): Optional<String> = userId.getOptional("user_id")

    /**
     * Returns the raw JSON value of [attributedListPrice].
     *
     * Unlike [attributedListPrice], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("attributed_list_price")
    @ExcludeMissing
    fun _attributedListPrice(): JsonField<String> = attributedListPrice

    /**
     * Returns the raw JSON value of [createdAt].
     *
     * Unlike [createdAt], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_at")
    @ExcludeMissing
    fun _createdAt(): JsonField<OffsetDateTime> = createdAt

    /**
     * Returns the raw JSON value of [createdBy].
     *
     * Unlike [createdBy], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("created_by")
    @ExcludeMissing
    fun _createdBy(): JsonField<BetaAnalyticsProjectCreatorActor> = createdBy

    /**
     * Returns the raw JSON value of [currency].
     *
     * Unlike [currency], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("currency") @ExcludeMissing fun _currency(): JsonField<String> = currency

    /**
     * Returns the raw JSON value of [distinctSessionCount].
     *
     * Unlike [distinctSessionCount], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("distinct_session_count")
    @ExcludeMissing
    fun _distinctSessionCount(): JsonField<Long> = distinctSessionCount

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
     * Returns the raw JSON value of [estimatedOverageSpend].
     *
     * Unlike [estimatedOverageSpend], this method doesn't throw if the JSON field has an unexpected
     * type.
     */
    @JsonProperty("estimated_overage_spend")
    @ExcludeMissing
    fun _estimatedOverageSpend(): JsonField<String> = estimatedOverageSpend

    /**
     * Returns the raw JSON value of [messageCount].
     *
     * Unlike [messageCount], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("message_count")
    @ExcludeMissing
    fun _messageCount(): JsonField<Long> = messageCount

    /**
     * Returns the raw JSON value of [projectId].
     *
     * Unlike [projectId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("project_id") @ExcludeMissing fun _projectId(): JsonField<String> = projectId

    /**
     * Returns the raw JSON value of [projectName].
     *
     * Unlike [projectName], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("project_name")
    @ExcludeMissing
    fun _projectName(): JsonField<String> = projectName

    /**
     * Returns the raw JSON value of [projectStatus].
     *
     * Unlike [projectStatus], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("project_status")
    @ExcludeMissing
    fun _projectStatus(): JsonField<BetaAnalyticsSessionProjectStatus> = projectStatus

    /**
     * Returns the raw JSON value of [product].
     *
     * Unlike [product], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("product") @ExcludeMissing fun _product(): JsonField<String> = product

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

    /**
     * Returns the raw JSON value of [userId].
     *
     * Unlike [userId], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("user_id") @ExcludeMissing fun _userId(): JsonField<String> = userId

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
         * Returns a mutable builder for constructing an instance of
         * [BetaAnalyticsSessionProjectActivity].
         *
         * The following fields are required:
         * ```java
         * .attributedListPrice()
         * .createdAt()
         * .createdBy()
         * .currency()
         * .distinctSessionCount()
         * .distinctUserCount()
         * .estimatedOverageSpend()
         * .messageCount()
         * .projectId()
         * .projectName()
         * .projectStatus()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [BetaAnalyticsSessionProjectActivity]. */
    class Builder internal constructor() {

        private var attributedListPrice: JsonField<String>? = null
        private var createdAt: JsonField<OffsetDateTime>? = null
        private var createdBy: JsonField<BetaAnalyticsProjectCreatorActor>? = null
        private var currency: JsonField<String>? = null
        private var distinctSessionCount: JsonField<Long>? = null
        private var distinctUserCount: JsonField<Long>? = null
        private var estimatedOverageSpend: JsonField<String>? = null
        private var messageCount: JsonField<Long>? = null
        private var projectId: JsonField<String>? = null
        private var projectName: JsonField<String>? = null
        private var projectStatus: JsonField<BetaAnalyticsSessionProjectStatus>? = null
        private var product: JsonField<String> = JsonMissing.of()
        private var rbacGroupId: JsonField<String> = JsonMissing.of()
        private var rbacGroupName: JsonField<String> = JsonMissing.of()
        private var userId: JsonField<String> = JsonMissing.of()
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            betaAnalyticsSessionProjectActivity: BetaAnalyticsSessionProjectActivity
        ) = apply {
            attributedListPrice = betaAnalyticsSessionProjectActivity.attributedListPrice
            createdAt = betaAnalyticsSessionProjectActivity.createdAt
            createdBy = betaAnalyticsSessionProjectActivity.createdBy
            currency = betaAnalyticsSessionProjectActivity.currency
            distinctSessionCount = betaAnalyticsSessionProjectActivity.distinctSessionCount
            distinctUserCount = betaAnalyticsSessionProjectActivity.distinctUserCount
            estimatedOverageSpend = betaAnalyticsSessionProjectActivity.estimatedOverageSpend
            messageCount = betaAnalyticsSessionProjectActivity.messageCount
            projectId = betaAnalyticsSessionProjectActivity.projectId
            projectName = betaAnalyticsSessionProjectActivity.projectName
            projectStatus = betaAnalyticsSessionProjectActivity.projectStatus
            product = betaAnalyticsSessionProjectActivity.product
            rbacGroupId = betaAnalyticsSessionProjectActivity.rbacGroupId
            rbacGroupName = betaAnalyticsSessionProjectActivity.rbacGroupName
            userId = betaAnalyticsSessionProjectActivity.userId
            additionalProperties =
                betaAnalyticsSessionProjectActivity.additionalProperties.toMutableMap()
        }

        /**
         * List-price (rate-card) value of the requests sessions made in this project, as a decimal
         * string in the minor unit of `currency`. Undiscounted, and it does not tie to billed
         * spend. Null under the same conditions as `estimated_overage_spend`.
         */
        fun attributedListPrice(attributedListPrice: String?) =
            attributedListPrice(JsonField.ofNullable(attributedListPrice))

        /**
         * Alias for calling [Builder.attributedListPrice] with `attributedListPrice.orElse(null)`.
         */
        fun attributedListPrice(attributedListPrice: Optional<String>) =
            attributedListPrice(attributedListPrice.getOrNull())

        /**
         * Sets [Builder.attributedListPrice] to an arbitrary JSON value.
         *
         * You should usually call [Builder.attributedListPrice] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun attributedListPrice(attributedListPrice: JsonField<String>) = apply {
            this.attributedListPrice = attributedListPrice
        }

        /** Project creation timestamp in RFC 3339 format. Null if no creation was recorded. */
        fun createdAt(createdAt: OffsetDateTime?) = createdAt(JsonField.ofNullable(createdAt))

        /** Alias for calling [Builder.createdAt] with `createdAt.orElse(null)`. */
        fun createdAt(createdAt: Optional<OffsetDateTime>) = createdAt(createdAt.getOrNull())

        /**
         * Sets [Builder.createdAt] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdAt] with a well-typed [OffsetDateTime] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun createdAt(createdAt: JsonField<OffsetDateTime>) = apply { this.createdAt = createdAt }

        /**
         * User who created the project. Null if no creation was recorded, or if the creator's
         * account no longer exists.
         */
        fun createdBy(createdBy: BetaAnalyticsProjectCreatorActor?) =
            createdBy(JsonField.ofNullable(createdBy))

        /** Alias for calling [Builder.createdBy] with `createdBy.orElse(null)`. */
        fun createdBy(createdBy: Optional<BetaAnalyticsProjectCreatorActor>) =
            createdBy(createdBy.getOrNull())

        /**
         * Sets [Builder.createdBy] to an arbitrary JSON value.
         *
         * You should usually call [Builder.createdBy] with a well-typed
         * [BetaAnalyticsProjectCreatorActor] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun createdBy(createdBy: JsonField<BetaAnalyticsProjectCreatorActor>) = apply {
            this.createdBy = createdBy
        }

        /**
         * Currency for this row's monetary fields (`estimated_overage_spend` and
         * `attributed_list_price`), as an uppercase ISO-4217 code. Always "USD" when either amount
         * is populated; null whenever both amounts are null.
         */
        fun currency(currency: String?) = currency(JsonField.ofNullable(currency))

        /** Alias for calling [Builder.currency] with `currency.orElse(null)`. */
        fun currency(currency: Optional<String>) = currency(currency.getOrNull())

        /**
         * Sets [Builder.currency] to an arbitrary JSON value.
         *
         * You should usually call [Builder.currency] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun currency(currency: JsonField<String>) = apply { this.currency = currency }

        /**
         * Number of sessions (the project chat or a thread) that made at least one request to
         * Claude. A failed or cancelled request counts only if its list price is above zero. Null
         * on aggregated rows where a distinct count cannot be computed.
         */
        fun distinctSessionCount(distinctSessionCount: Long?) =
            distinctSessionCount(JsonField.ofNullable(distinctSessionCount))

        /**
         * Alias for [Builder.distinctSessionCount].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun distinctSessionCount(distinctSessionCount: Long) =
            distinctSessionCount(distinctSessionCount as Long?)

        /**
         * Alias for calling [Builder.distinctSessionCount] with
         * `distinctSessionCount.orElse(null)`.
         */
        fun distinctSessionCount(distinctSessionCount: Optional<Long>) =
            distinctSessionCount(distinctSessionCount.getOrNull())

        /**
         * Sets [Builder.distinctSessionCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.distinctSessionCount] with a well-typed [Long] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun distinctSessionCount(distinctSessionCount: JsonField<Long>) = apply {
            this.distinctSessionCount = distinctSessionCount
        }

        /**
         * Number of distinct users with activity in the project on the requested day, or, in
         * date-range mode, over the requested window — recomputed as an exact distinct count over
         * the window's per-member daily rows, never a sum of per-day values. A user has activity if
         * they sent a message, or if a session or routine they started made a request to Claude. A
         * failed or cancelled request counts only if its list price is above zero.
         */
        fun distinctUserCount(distinctUserCount: Long) =
            distinctUserCount(JsonField.of(distinctUserCount))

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
         * Estimated overage spend attributed to this project, as a decimal string in the minor unit
         * of `currency` (cents for USD): an allocation of each member's daily post-discount,
         * pre-credit metered overage spend on each product these sessions billed under, across that
         * member's projects, in proportion to the list price of the requests their sessions made in
         * each. Usage outside a project is not represented. An estimate, not a billing number. Null
         * when spend reporting is not enabled for this organization or spend data is temporarily
         * unavailable. Date-range rollup mode returns the window's sum.
         */
        fun estimatedOverageSpend(estimatedOverageSpend: String?) =
            estimatedOverageSpend(JsonField.ofNullable(estimatedOverageSpend))

        /**
         * Alias for calling [Builder.estimatedOverageSpend] with
         * `estimatedOverageSpend.orElse(null)`.
         */
        fun estimatedOverageSpend(estimatedOverageSpend: Optional<String>) =
            estimatedOverageSpend(estimatedOverageSpend.getOrNull())

        /**
         * Sets [Builder.estimatedOverageSpend] to an arbitrary JSON value.
         *
         * You should usually call [Builder.estimatedOverageSpend] with a well-typed [String] value
         * instead. This method is primarily for setting the field to an undocumented or not yet
         * supported value.
         */
        fun estimatedOverageSpend(estimatedOverageSpend: JsonField<String>) = apply {
            this.estimatedOverageSpend = estimatedOverageSpend
        }

        /** Number of messages users sent in the project on the requested day */
        fun messageCount(messageCount: Long) = messageCount(JsonField.of(messageCount))

        /**
         * Sets [Builder.messageCount] to an arbitrary JSON value.
         *
         * You should usually call [Builder.messageCount] with a well-typed [Long] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun messageCount(messageCount: JsonField<Long>) = apply { this.messageCount = messageCount }

        /** Tagged project identifier (e.g. `chan_...`) */
        fun projectId(projectId: String) = projectId(JsonField.of(projectId))

        /**
         * Sets [Builder.projectId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectId] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectId(projectId: JsonField<String>) = apply { this.projectId = projectId }

        /**
         * Name a member gave the project. Null when there is no name to show: the project has no
         * name, is private, is deleted, or cannot be resolved.
         */
        fun projectName(projectName: String?) = projectName(JsonField.ofNullable(projectName))

        /** Alias for calling [Builder.projectName] with `projectName.orElse(null)`. */
        fun projectName(projectName: Optional<String>) = projectName(projectName.getOrNull())

        /**
         * Sets [Builder.projectName] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectName] with a well-typed [String] value instead.
         * This method is primarily for setting the field to an undocumented or not yet supported
         * value.
         */
        fun projectName(projectName: JsonField<String>) = apply { this.projectName = projectName }

        /**
         * State of the project now, not on the requested day. `active` or `archived`, or null when
         * the project is deleted or cannot be resolved. More values may be added.
         */
        fun projectStatus(projectStatus: BetaAnalyticsSessionProjectStatus?) =
            projectStatus(JsonField.ofNullable(projectStatus))

        /** Alias for calling [Builder.projectStatus] with `projectStatus.orElse(null)`. */
        fun projectStatus(projectStatus: Optional<BetaAnalyticsSessionProjectStatus>) =
            projectStatus(projectStatus.getOrNull())

        /**
         * Sets [Builder.projectStatus] to an arbitrary JSON value.
         *
         * You should usually call [Builder.projectStatus] with a well-typed
         * [BetaAnalyticsSessionProjectStatus] value instead. This method is primarily for setting
         * the field to an undocumented or not yet supported value.
         */
        fun projectStatus(projectStatus: JsonField<BetaAnalyticsSessionProjectStatus>) = apply {
            this.projectStatus = projectStatus
        }

        /**
         * Product the project's usage bills under for its whole life, set when the project is
         * created: `claude_code` or `chat_cowork_unified` (Chat and Cowork unified). Omitted when
         * the product is not known. More values may be added. Not a `group_by[]` or `filter[]`
         * dimension here.
         */
        fun product(product: String?) = product(JsonField.ofNullable(product))

        /** Alias for calling [Builder.product] with `product.orElse(null)`. */
        fun product(product: Optional<String>) = product(product.getOrNull())

        /**
         * Sets [Builder.product] to an arbitrary JSON value.
         *
         * You should usually call [Builder.product] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun product(product: JsonField<String>) = apply { this.product = product }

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

        /**
         * Tagged user identifier (e.g. `user_...`). Present only when the request grouped by
         * `user_id`.
         */
        fun userId(userId: String?) = userId(JsonField.ofNullable(userId))

        /** Alias for calling [Builder.userId] with `userId.orElse(null)`. */
        fun userId(userId: Optional<String>) = userId(userId.getOrNull())

        /**
         * Sets [Builder.userId] to an arbitrary JSON value.
         *
         * You should usually call [Builder.userId] with a well-typed [String] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun userId(userId: JsonField<String>) = apply { this.userId = userId }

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
         * Returns an immutable instance of [BetaAnalyticsSessionProjectActivity].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .attributedListPrice()
         * .createdAt()
         * .createdBy()
         * .currency()
         * .distinctSessionCount()
         * .distinctUserCount()
         * .estimatedOverageSpend()
         * .messageCount()
         * .projectId()
         * .projectName()
         * .projectStatus()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): BetaAnalyticsSessionProjectActivity =
            BetaAnalyticsSessionProjectActivity(
                checkRequired("attributedListPrice", attributedListPrice),
                checkRequired("createdAt", createdAt),
                checkRequired("createdBy", createdBy),
                checkRequired("currency", currency),
                checkRequired("distinctSessionCount", distinctSessionCount),
                checkRequired("distinctUserCount", distinctUserCount),
                checkRequired("estimatedOverageSpend", estimatedOverageSpend),
                checkRequired("messageCount", messageCount),
                checkRequired("projectId", projectId),
                checkRequired("projectName", projectName),
                checkRequired("projectStatus", projectStatus),
                product,
                rbacGroupId,
                rbacGroupName,
                userId,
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
    fun validate(): BetaAnalyticsSessionProjectActivity = apply {
        if (validated) {
            return@apply
        }

        attributedListPrice()
        createdAt()
        createdBy().ifPresent { it.validate() }
        currency()
        distinctSessionCount()
        distinctUserCount()
        estimatedOverageSpend()
        messageCount()
        projectId()
        projectName()
        projectStatus().ifPresent { it.validate() }
        product()
        rbacGroupId()
        rbacGroupName()
        userId()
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
        (if (attributedListPrice.asKnown().isPresent) 1 else 0) +
            (if (createdAt.asKnown().isPresent) 1 else 0) +
            (createdBy.asKnown().getOrNull()?.validity() ?: 0) +
            (if (currency.asKnown().isPresent) 1 else 0) +
            (if (distinctSessionCount.asKnown().isPresent) 1 else 0) +
            (if (distinctUserCount.asKnown().isPresent) 1 else 0) +
            (if (estimatedOverageSpend.asKnown().isPresent) 1 else 0) +
            (if (messageCount.asKnown().isPresent) 1 else 0) +
            (if (projectId.asKnown().isPresent) 1 else 0) +
            (if (projectName.asKnown().isPresent) 1 else 0) +
            (projectStatus.asKnown().getOrNull()?.validity() ?: 0) +
            (if (product.asKnown().isPresent) 1 else 0) +
            (if (rbacGroupId.asKnown().isPresent) 1 else 0) +
            (if (rbacGroupName.asKnown().isPresent) 1 else 0) +
            (if (userId.asKnown().isPresent) 1 else 0)

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is BetaAnalyticsSessionProjectActivity &&
            attributedListPrice == other.attributedListPrice &&
            createdAt == other.createdAt &&
            createdBy == other.createdBy &&
            currency == other.currency &&
            distinctSessionCount == other.distinctSessionCount &&
            distinctUserCount == other.distinctUserCount &&
            estimatedOverageSpend == other.estimatedOverageSpend &&
            messageCount == other.messageCount &&
            projectId == other.projectId &&
            projectName == other.projectName &&
            projectStatus == other.projectStatus &&
            product == other.product &&
            rbacGroupId == other.rbacGroupId &&
            rbacGroupName == other.rbacGroupName &&
            userId == other.userId &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy {
        Objects.hash(
            attributedListPrice,
            createdAt,
            createdBy,
            currency,
            distinctSessionCount,
            distinctUserCount,
            estimatedOverageSpend,
            messageCount,
            projectId,
            projectName,
            projectStatus,
            product,
            rbacGroupId,
            rbacGroupName,
            userId,
            additionalProperties,
        )
    }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "BetaAnalyticsSessionProjectActivity{attributedListPrice=$attributedListPrice, createdAt=$createdAt, createdBy=$createdBy, currency=$currency, distinctSessionCount=$distinctSessionCount, distinctUserCount=$distinctUserCount, estimatedOverageSpend=$estimatedOverageSpend, messageCount=$messageCount, projectId=$projectId, projectName=$projectName, projectStatus=$projectStatus, product=$product, rbacGroupId=$rbacGroupId, rbacGroupName=$rbacGroupName, userId=$userId, additionalProperties=$additionalProperties}"
}
