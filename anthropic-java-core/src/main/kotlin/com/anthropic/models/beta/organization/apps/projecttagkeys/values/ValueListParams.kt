package com.anthropic.models.beta.organization.apps.projecttagkeys.values

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the values on a tag key's list, ordered by their lower-case form.
 *
 * If the key's `allow_any_value` is `true`, the request returns a `400` with error code
 * `tag_key_not_list`, even if the key still has a list from before it was switched to allow any
 * value.
 *
 * **Accepted credentials:** an organization-level Admin API key with the `read:project_tags` scope.
 *
 * Every request must include the beta header `anthropic-beta: ce-project-tags-2026-10-09`. The SDKs
 * and the `ant` CLI send it for you. A request without it, or from an organization that doesn't
 * have access to project tags, returns `404`. The Admin API for project tags is in beta for
 * eligible Claude Enterprise organizations. See
 * [Before you begin](/docs/en/manage-claude/project-tags#before-you-begin).
 */
class ValueListParams
private constructor(
    private val projectTagKeyId: String?,
    private val includeArchived: Boolean?,
    private val limit: Long?,
    private val page: String?,
    private val prefix: String?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** ID of the tag key (prefixed `tkey_`). */
    fun projectTagKeyId(): Optional<String> = Optional.ofNullable(projectTagKeyId)

    /** Whether to include archived values. Defaults to `false`. */
    fun includeArchived(): Optional<Boolean> = Optional.ofNullable(includeArchived)

    /**
     * Number of items to return per page.
     *
     * Defaults to `20`. Ranges from `1` to `100`.
     */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * Cursor from the previous response's `next_page`. Send it with the same `include_archived` and
     * `prefix` as that request. Otherwise, the request returns `400`.
     */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /**
     * Only return values that begin with this text, ignoring letter case. Must be 1 to 256
     * characters.
     */
    fun prefix(): Optional<String> = Optional.ofNullable(prefix)

    /** This endpoint is in beta: requests must send `ce-project-tags-2026-10-09` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): ValueListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [ValueListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ValueListParams]. */
    class Builder internal constructor() {

        private var projectTagKeyId: String? = null
        private var includeArchived: Boolean? = null
        private var limit: Long? = null
        private var page: String? = null
        private var prefix: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(valueListParams: ValueListParams) = apply {
            projectTagKeyId = valueListParams.projectTagKeyId
            includeArchived = valueListParams.includeArchived
            limit = valueListParams.limit
            page = valueListParams.page
            prefix = valueListParams.prefix
            betas = valueListParams.betas?.toMutableList()
            additionalHeaders = valueListParams.additionalHeaders.toBuilder()
            additionalQueryParams = valueListParams.additionalQueryParams.toBuilder()
        }

        /** ID of the tag key (prefixed `tkey_`). */
        fun projectTagKeyId(projectTagKeyId: String?) = apply {
            this.projectTagKeyId = projectTagKeyId
        }

        /** Alias for calling [Builder.projectTagKeyId] with `projectTagKeyId.orElse(null)`. */
        fun projectTagKeyId(projectTagKeyId: Optional<String>) =
            projectTagKeyId(projectTagKeyId.getOrNull())

        /** Whether to include archived values. Defaults to `false`. */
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

        /**
         * Number of items to return per page.
         *
         * Defaults to `20`. Ranges from `1` to `100`.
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
         * Cursor from the previous response's `next_page`. Send it with the same `include_archived`
         * and `prefix` as that request. Otherwise, the request returns `400`.
         */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /**
         * Only return values that begin with this text, ignoring letter case. Must be 1 to 256
         * characters.
         */
        fun prefix(prefix: String?) = apply { this.prefix = prefix }

        /** Alias for calling [Builder.prefix] with `prefix.orElse(null)`. */
        fun prefix(prefix: Optional<String>) = prefix(prefix.getOrNull())

        /**
         * This endpoint is in beta: requests must send `ce-project-tags-2026-10-09` in this header.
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
         * Returns an immutable instance of [ValueListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): ValueListParams =
            ValueListParams(
                projectTagKeyId,
                includeArchived,
                limit,
                page,
                prefix,
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> projectTagKeyId ?: ""
            else -> ""
        }

    override fun _headers(): Headers =
        Headers.builder()
            .apply {
                betas?.let {
                    if (it.isNotEmpty()) {
                        put(
                            "anthropic-beta",
                            it.map { it.toString() }
                                .let { it + (listOf("ce-project-tags-2026-10-09") - it) }
                                .joinToString(","),
                        )
                    }
                }
                putAll(additionalHeaders)
            }
            .build()

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                includeArchived?.let { put("include_archived", it.toString()) }
                limit?.let { put("limit", it.toString()) }
                page?.let { put("page", it) }
                prefix?.let { put("prefix", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.apps.project_tag_keys.values.list",
            route = "/v1/organizations/apps/project_tag_keys/{project_tag_key_id}/values",
            attributes = mapOf("anthropic.organization.app.project_tag_key.id" to _pathParam(0)),
            queryParams = listOf("include_archived", "limit", "page", "prefix"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ValueListParams &&
            projectTagKeyId == other.projectTagKeyId &&
            includeArchived == other.includeArchived &&
            limit == other.limit &&
            page == other.page &&
            prefix == other.prefix &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            projectTagKeyId,
            includeArchived,
            limit,
            page,
            prefix,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "ValueListParams{projectTagKeyId=$projectTagKeyId, includeArchived=$includeArchived, limit=$limit, page=$page, prefix=$prefix, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
