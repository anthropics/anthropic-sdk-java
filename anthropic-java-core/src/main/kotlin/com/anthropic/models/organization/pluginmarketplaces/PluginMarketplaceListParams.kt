package com.anthropic.models.organization.pluginmarketplaces

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.models.organization.plugins.PluginOwnerType
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the plugin marketplaces Plugins live in, newest first: the organization's own and its
 * members' personal ones.
 *
 * Plugin marketplaces are created, connected to a repository and deleted in claude.ai, not through
 * this API. The organization's library marketplace, the organization-owned `manual` marketplace
 * that uploads go to when no marketplace is named, is created the first time something is put in it
 * and is listed from then on.
 *
 * **Accepted credentials:** an Admin API key with the `read:plugins` or `read:org_audit` scope, or
 * a Compliance Access Key with the `read:compliance_org_data` scope. That scope is accepted only
 * while the Compliance API is enabled.
 *
 * **Rate limit:** 300 requests per minute for the organization the key was created in (the parent
 * organization, if the key has no organization of its own), shared by all Plugins API `GET` and
 * validation requests.
 *
 * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
 * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
 * organizations only. It is not available to Claude Platform (Claude Console) organizations, or to
 * organizations with HIPAA readiness enabled.
 */
class PluginMarketplaceListParams
private constructor(
    private val limit: Long?,
    private val organizationId: String?,
    private val ownerType: PluginOwnerType?,
    private val page: String?,
    private val source: PluginMarketplaceSource?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * Number of items to return per page.
     *
     * Defaults to `20`. Ranges from `1` to `1000`.
     */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * For a `read:org_audit` or `read:compliance_org_data` key created for all of a parent
     * organization's linked organizations: a child organization of that parent to read instead of
     * the organization the key was created in, given as the organization's UUID or its
     * `org_`-prefixed ID. A value that is neither returns a 400; an organization that is not a
     * child of the key's parent, or where the Plugins API is not available, returns a 404. Any
     * other key may pass only its own organization's ID here; another organization returns a 404. A
     * key with no organization of its own must always pass `organization_id`.
     */
    fun organizationId(): Optional<String> = Optional.ofNullable(organizationId)

    /**
     * `organization` for the organization's plugin marketplaces, `user` for members' personal
     * plugin marketplaces.
     */
    fun ownerType(): Optional<PluginOwnerType> = Optional.ofNullable(ownerType)

    /** Optionally set to the `next_page` token from the previous response. */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /**
     * Only plugin marketplaces with this `source`: `manual` for those whose Plugins are uploaded;
     * `github`, `gitlab` or `public_git` for those synchronized from a Git repository. `directory`
     * (Anthropic's catalog) is never listed here.
     */
    fun source(): Optional<PluginMarketplaceSource> = Optional.ofNullable(source)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): PluginMarketplaceListParams = builder().build()

        /**
         * Returns a mutable builder for constructing an instance of [PluginMarketplaceListParams].
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [PluginMarketplaceListParams]. */
    class Builder internal constructor() {

        private var limit: Long? = null
        private var organizationId: String? = null
        private var ownerType: PluginOwnerType? = null
        private var page: String? = null
        private var source: PluginMarketplaceSource? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(pluginMarketplaceListParams: PluginMarketplaceListParams) = apply {
            limit = pluginMarketplaceListParams.limit
            organizationId = pluginMarketplaceListParams.organizationId
            ownerType = pluginMarketplaceListParams.ownerType
            page = pluginMarketplaceListParams.page
            source = pluginMarketplaceListParams.source
            additionalHeaders = pluginMarketplaceListParams.additionalHeaders.toBuilder()
            additionalQueryParams = pluginMarketplaceListParams.additionalQueryParams.toBuilder()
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

        /**
         * For a `read:org_audit` or `read:compliance_org_data` key created for all of a parent
         * organization's linked organizations: a child organization of that parent to read instead
         * of the organization the key was created in, given as the organization's UUID or its
         * `org_`-prefixed ID. A value that is neither returns a 400; an organization that is not a
         * child of the key's parent, or where the Plugins API is not available, returns a 404. Any
         * other key may pass only its own organization's ID here; another organization returns
         * a 404. A key with no organization of its own must always pass `organization_id`.
         */
        fun organizationId(organizationId: String?) = apply { this.organizationId = organizationId }

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        /**
         * `organization` for the organization's plugin marketplaces, `user` for members' personal
         * plugin marketplaces.
         */
        fun ownerType(ownerType: PluginOwnerType?) = apply { this.ownerType = ownerType }

        /** Alias for calling [Builder.ownerType] with `ownerType.orElse(null)`. */
        fun ownerType(ownerType: Optional<PluginOwnerType>) = ownerType(ownerType.getOrNull())

        /** Optionally set to the `next_page` token from the previous response. */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /**
         * Only plugin marketplaces with this `source`: `manual` for those whose Plugins are
         * uploaded; `github`, `gitlab` or `public_git` for those synchronized from a Git
         * repository. `directory` (Anthropic's catalog) is never listed here.
         */
        fun source(source: PluginMarketplaceSource?) = apply { this.source = source }

        /** Alias for calling [Builder.source] with `source.orElse(null)`. */
        fun source(source: Optional<PluginMarketplaceSource>) = source(source.getOrNull())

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
         * Returns an immutable instance of [PluginMarketplaceListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): PluginMarketplaceListParams =
            PluginMarketplaceListParams(
                limit,
                organizationId,
                ownerType,
                page,
                source,
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    override fun _headers(): Headers = additionalHeaders

    override fun _queryParams(): QueryParams =
        QueryParams.builder()
            .apply {
                limit?.let { put("limit", it.toString()) }
                organizationId?.let { put("organization_id", it) }
                ownerType?.let { put("owner_type", it.toString()) }
                page?.let { put("page", it) }
                source?.let { put("source", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.plugin_marketplaces.list",
            route = "/v1/organizations/plugin_marketplaces",
            queryParams = listOf("limit", "organization_id", "owner_type", "page", "source"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is PluginMarketplaceListParams &&
            limit == other.limit &&
            organizationId == other.organizationId &&
            ownerType == other.ownerType &&
            page == other.page &&
            source == other.source &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            limit,
            organizationId,
            ownerType,
            page,
            source,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "PluginMarketplaceListParams{limit=$limit, organizationId=$organizationId, ownerType=$ownerType, page=$page, source=$source, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
