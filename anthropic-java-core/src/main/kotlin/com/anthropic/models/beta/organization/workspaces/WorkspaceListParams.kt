package com.anthropic.models.beta.organization.workspaces

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/** List Workspaces */
class WorkspaceListParams
private constructor(
    private val afterId: String?,
    private val beforeId: String?,
    private val ids: List<String>?,
    private val includeArchived: Boolean?,
    private val includeDefault: Boolean?,
    private val limit: Long?,
    private val userProfileIds: List<String>?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * ID of the object to use as a cursor for pagination. When provided, returns the page of
     * results immediately after this object.
     */
    fun afterId(): Optional<String> = Optional.ofNullable(afterId)

    /**
     * ID of the object to use as a cursor for pagination. When provided, returns the page of
     * results immediately before this object.
     */
    fun beforeId(): Optional<String> = Optional.ofNullable(beforeId)

    /**
     * Only the Workspaces with these IDs, at most 100. `include_archived` and `include_default`
     * still apply, and IDs of Workspaces the caller can't list are left out.
     */
    fun ids(): Optional<List<String>> = Optional.ofNullable(ids)

    /** Whether to include Workspaces that have been archived in the response */
    fun includeArchived(): Optional<Boolean> = Optional.ofNullable(includeArchived)

    /** Whether to include the organization's default Workspace in the response */
    fun includeDefault(): Optional<Boolean> = Optional.ofNullable(includeDefault)

    /**
     * Number of items to return per page.
     *
     * Defaults to `20`. Ranges from `1` to `1000`.
     */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * Only the Workspaces with one of these user profiles (`uprof_...`) attached. At most 10 IDs.
     * `before_id` isn't accepted with this filter; page forward with `after_id`.
     */
    fun userProfileIds(): Optional<List<String>> = Optional.ofNullable(userProfileIds)

    /**
     * Optional. Send `efs-2026-10-01` in this header to use this endpoint's beta features:
     * additional parameters, accepted values and response fields.
     */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): WorkspaceListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [WorkspaceListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [WorkspaceListParams]. */
    class Builder internal constructor() {

        private var afterId: String? = null
        private var beforeId: String? = null
        private var ids: MutableList<String>? = null
        private var includeArchived: Boolean? = null
        private var includeDefault: Boolean? = null
        private var limit: Long? = null
        private var userProfileIds: MutableList<String>? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(workspaceListParams: WorkspaceListParams) = apply {
            afterId = workspaceListParams.afterId
            beforeId = workspaceListParams.beforeId
            ids = workspaceListParams.ids?.toMutableList()
            includeArchived = workspaceListParams.includeArchived
            includeDefault = workspaceListParams.includeDefault
            limit = workspaceListParams.limit
            userProfileIds = workspaceListParams.userProfileIds?.toMutableList()
            betas = workspaceListParams.betas?.toMutableList()
            additionalHeaders = workspaceListParams.additionalHeaders.toBuilder()
            additionalQueryParams = workspaceListParams.additionalQueryParams.toBuilder()
        }

        /**
         * ID of the object to use as a cursor for pagination. When provided, returns the page of
         * results immediately after this object.
         */
        fun afterId(afterId: String?) = apply { this.afterId = afterId }

        /** Alias for calling [Builder.afterId] with `afterId.orElse(null)`. */
        fun afterId(afterId: Optional<String>) = afterId(afterId.getOrNull())

        /**
         * ID of the object to use as a cursor for pagination. When provided, returns the page of
         * results immediately before this object.
         */
        fun beforeId(beforeId: String?) = apply { this.beforeId = beforeId }

        /** Alias for calling [Builder.beforeId] with `beforeId.orElse(null)`. */
        fun beforeId(beforeId: Optional<String>) = beforeId(beforeId.getOrNull())

        /**
         * Only the Workspaces with these IDs, at most 100. `include_archived` and `include_default`
         * still apply, and IDs of Workspaces the caller can't list are left out.
         */
        fun ids(ids: List<String>?) = apply { this.ids = ids?.toMutableList() }

        /** Alias for calling [Builder.ids] with `ids.orElse(null)`. */
        fun ids(ids: Optional<List<String>>) = ids(ids.getOrNull())

        /**
         * Adds a single [String] to [ids].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addId(id: String) = apply { ids = (ids ?: mutableListOf()).apply { add(id) } }

        /** Whether to include Workspaces that have been archived in the response */
        fun includeArchived(includeArchived: Boolean?) = apply {
            this.includeArchived = includeArchived
        }

        /**
         * Alias for [Builder.includeArchived].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeArchived(includeArchived: Boolean) = includeArchived(includeArchived as Boolean?)

        /** Alias for calling [Builder.includeArchived] with `includeArchived.orElse(null)`. */
        fun includeArchived(includeArchived: Optional<Boolean>) =
            includeArchived(includeArchived.getOrNull())

        /** Whether to include the organization's default Workspace in the response */
        fun includeDefault(includeDefault: Boolean?) = apply {
            this.includeDefault = includeDefault
        }

        /**
         * Alias for [Builder.includeDefault].
         *
         * This unboxed primitive overload exists for backwards compatibility.
         */
        fun includeDefault(includeDefault: Boolean) = includeDefault(includeDefault as Boolean?)

        /** Alias for calling [Builder.includeDefault] with `includeDefault.orElse(null)`. */
        fun includeDefault(includeDefault: Optional<Boolean>) =
            includeDefault(includeDefault.getOrNull())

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

        /**
         * Only the Workspaces with one of these user profiles (`uprof_...`) attached. At most 10
         * IDs. `before_id` isn't accepted with this filter; page forward with `after_id`.
         */
        fun userProfileIds(userProfileIds: List<String>?) = apply {
            this.userProfileIds = userProfileIds?.toMutableList()
        }

        /** Alias for calling [Builder.userProfileIds] with `userProfileIds.orElse(null)`. */
        fun userProfileIds(userProfileIds: Optional<List<String>>) =
            userProfileIds(userProfileIds.getOrNull())

        /**
         * Adds a single [String] to [userProfileIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addUserProfileId(userProfileId: String) = apply {
            userProfileIds = (userProfileIds ?: mutableListOf()).apply { add(userProfileId) }
        }

        /**
         * Optional. Send `efs-2026-10-01` in this header to use this endpoint's beta features:
         * additional parameters, accepted values and response fields.
         */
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
         * Returns an immutable instance of [WorkspaceListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): WorkspaceListParams =
            WorkspaceListParams(
                afterId,
                beforeId,
                ids?.toImmutable(),
                includeArchived,
                includeDefault,
                limit,
                userProfileIds?.toImmutable(),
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
                afterId?.let { put("after_id", it) }
                beforeId?.let { put("before_id", it) }
                ids?.forEach { put("ids[]", it) }
                includeArchived?.let { put("include_archived", it.toString()) }
                includeDefault?.let { put("include_default", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                userProfileIds?.forEach { put("user_profile_ids[]", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.workspaces.list",
            route = "/v1/organizations/workspaces",
            queryParams =
                listOf(
                    "after_id",
                    "before_id",
                    "ids",
                    "include_archived",
                    "include_default",
                    "limit",
                    "user_profile_ids",
                ),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is WorkspaceListParams &&
            afterId == other.afterId &&
            beforeId == other.beforeId &&
            ids == other.ids &&
            includeArchived == other.includeArchived &&
            includeDefault == other.includeDefault &&
            limit == other.limit &&
            userProfileIds == other.userProfileIds &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            afterId,
            beforeId,
            ids,
            includeArchived,
            includeDefault,
            limit,
            userProfileIds,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "WorkspaceListParams{afterId=$afterId, beforeId=$beforeId, ids=$ids, includeArchived=$includeArchived, includeDefault=$includeDefault, limit=$limit, userProfileIds=$userProfileIds, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
