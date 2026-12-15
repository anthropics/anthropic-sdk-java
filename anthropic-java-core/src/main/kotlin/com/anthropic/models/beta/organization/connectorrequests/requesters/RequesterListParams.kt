package com.anthropic.models.beta.organization.connectorrequests.requesters

import com.anthropic.core.Params
import com.anthropic.core.http.Headers
import com.anthropic.core.http.QueryParams
import com.anthropic.core.opentelemetry.SpanData
import com.anthropic.core.toImmutable
import com.anthropic.models.beta.AnthropicBeta
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestStatus
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

/**
 * List the members who asked for one directory connector, one entry per request, newest first.
 *
 * A member who asked again after a decision has one entry per request, and only current members'
 * requests are listed. The entries that one decision answered share its `resolution_id`, so filter
 * by `resolution_ids[]` to list the members one decision answered. Returns `404` when no current
 * member of the organization has asked for the connector.
 *
 * **Accepted credentials:** an Admin API key with the `read:connectors` or `read:org_audit` scope,
 * or a Compliance Access Key with the `read:compliance_org_data` scope. That scope is accepted only
 * while the Compliance API is enabled.
 *
 * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A request
 * without it returns `404`, exactly as if the endpoint did not exist. The Connectors API is in beta
 * and is available to Claude Enterprise organizations only. It is not available to Claude Platform
 * (Claude Console) organizations, or to organizations with HIPAA readiness enabled.
 */
class RequesterListParams
private constructor(
    private val directoryConnectorId: String?,
    private val actorIds: List<String>?,
    private val limit: Long?,
    private val organizationId: String?,
    private val page: String?,
    private val resolutionIds: List<String>?,
    private val status: List<BetaConnectorRequestStatus>?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /**
     * ID of the connector's listing in the connector directory (prefixed `mcpd_`), the same ID as
     * `directory_connector.id` on Connector Requests and Connector Request Blocks.
     */
    fun directoryConnectorId(): Optional<String> = Optional.ofNullable(directoryConnectorId)

    /** Only these members' requests (user IDs, prefixed `user_`); at most 100. */
    fun actorIds(): Optional<List<String>> = Optional.ofNullable(actorIds)

    /** Page size; default 20, max 100. */
    fun limit(): Optional<Long> = Optional.ofNullable(limit)

    /**
     * For a `read:compliance_org_data` or `read:org_audit` key created for all of a parent
     * organization's linked organizations: a child organization of that parent to read instead of
     * the organization the key was created in, given as the organization's UUID or its
     * `org_`-prefixed ID. A value that is neither returns a 400; an organization that is not a
     * child of the key's parent, or where the Connectors API is not available, returns a 404. Any
     * other key may pass only its own organization's ID here; another organization returns a 404. A
     * key with no organization of its own must always pass `organization_id`.
     */
    fun organizationId(): Optional<String> = Optional.ofNullable(organizationId)

    /** Opaque cursor from a previous response's `next_page`. */
    fun page(): Optional<String> = Optional.ofNullable(page)

    /**
     * Only the requests these decisions answered (`resolution_id` values, prefixed `rsln_`); at
     * most 100.
     */
    fun resolutionIds(): Optional<List<String>> = Optional.ofNullable(resolutionIds)

    /** Only requests with these statuses. Omit for all. */
    fun status(): Optional<List<BetaConnectorRequestStatus>> = Optional.ofNullable(status)

    /** This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): RequesterListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [RequesterListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RequesterListParams]. */
    class Builder internal constructor() {

        private var directoryConnectorId: String? = null
        private var actorIds: MutableList<String>? = null
        private var limit: Long? = null
        private var organizationId: String? = null
        private var page: String? = null
        private var resolutionIds: MutableList<String>? = null
        private var status: MutableList<BetaConnectorRequestStatus>? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(requesterListParams: RequesterListParams) = apply {
            directoryConnectorId = requesterListParams.directoryConnectorId
            actorIds = requesterListParams.actorIds?.toMutableList()
            limit = requesterListParams.limit
            organizationId = requesterListParams.organizationId
            page = requesterListParams.page
            resolutionIds = requesterListParams.resolutionIds?.toMutableList()
            status = requesterListParams.status?.toMutableList()
            betas = requesterListParams.betas?.toMutableList()
            additionalHeaders = requesterListParams.additionalHeaders.toBuilder()
            additionalQueryParams = requesterListParams.additionalQueryParams.toBuilder()
        }

        /**
         * ID of the connector's listing in the connector directory (prefixed `mcpd_`), the same ID
         * as `directory_connector.id` on Connector Requests and Connector Request Blocks.
         */
        fun directoryConnectorId(directoryConnectorId: String?) = apply {
            this.directoryConnectorId = directoryConnectorId
        }

        /**
         * Alias for calling [Builder.directoryConnectorId] with
         * `directoryConnectorId.orElse(null)`.
         */
        fun directoryConnectorId(directoryConnectorId: Optional<String>) =
            directoryConnectorId(directoryConnectorId.getOrNull())

        /** Only these members' requests (user IDs, prefixed `user_`); at most 100. */
        fun actorIds(actorIds: List<String>?) = apply { this.actorIds = actorIds?.toMutableList() }

        /** Alias for calling [Builder.actorIds] with `actorIds.orElse(null)`. */
        fun actorIds(actorIds: Optional<List<String>>) = actorIds(actorIds.getOrNull())

        /**
         * Adds a single [String] to [actorIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addActorId(actorId: String) = apply {
            actorIds = (actorIds ?: mutableListOf()).apply { add(actorId) }
        }

        /** Page size; default 20, max 100. */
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
         * For a `read:compliance_org_data` or `read:org_audit` key created for all of a parent
         * organization's linked organizations: a child organization of that parent to read instead
         * of the organization the key was created in, given as the organization's UUID or its
         * `org_`-prefixed ID. A value that is neither returns a 400; an organization that is not a
         * child of the key's parent, or where the Connectors API is not available, returns a 404.
         * Any other key may pass only its own organization's ID here; another organization returns
         * a 404. A key with no organization of its own must always pass `organization_id`.
         */
        fun organizationId(organizationId: String?) = apply { this.organizationId = organizationId }

        /** Alias for calling [Builder.organizationId] with `organizationId.orElse(null)`. */
        fun organizationId(organizationId: Optional<String>) =
            organizationId(organizationId.getOrNull())

        /** Opaque cursor from a previous response's `next_page`. */
        fun page(page: String?) = apply { this.page = page }

        /** Alias for calling [Builder.page] with `page.orElse(null)`. */
        fun page(page: Optional<String>) = page(page.getOrNull())

        /**
         * Only the requests these decisions answered (`resolution_id` values, prefixed `rsln_`); at
         * most 100.
         */
        fun resolutionIds(resolutionIds: List<String>?) = apply {
            this.resolutionIds = resolutionIds?.toMutableList()
        }

        /** Alias for calling [Builder.resolutionIds] with `resolutionIds.orElse(null)`. */
        fun resolutionIds(resolutionIds: Optional<List<String>>) =
            resolutionIds(resolutionIds.getOrNull())

        /**
         * Adds a single [String] to [resolutionIds].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addResolutionId(resolutionId: String) = apply {
            resolutionIds = (resolutionIds ?: mutableListOf()).apply { add(resolutionId) }
        }

        /** Only requests with these statuses. Omit for all. */
        fun status(status: List<BetaConnectorRequestStatus>?) = apply {
            this.status = status?.toMutableList()
        }

        /** Alias for calling [Builder.status] with `status.orElse(null)`. */
        fun status(status: Optional<List<BetaConnectorRequestStatus>>) = status(status.getOrNull())

        /**
         * Adds a single [BetaConnectorRequestStatus] to [Builder.status].
         *
         * @throws IllegalStateException if the field was previously set to a non-list.
         */
        fun addStatus(status: BetaConnectorRequestStatus) = apply {
            this.status = (this.status ?: mutableListOf()).apply { add(status) }
        }

        /**
         * This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header.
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
         * Returns an immutable instance of [RequesterListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): RequesterListParams =
            RequesterListParams(
                directoryConnectorId,
                actorIds?.toImmutable(),
                limit,
                organizationId,
                page,
                resolutionIds?.toImmutable(),
                status?.toImmutable(),
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> directoryConnectorId ?: ""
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
                                .let { it + (listOf("ce-connectors-2026-09-16") - it) }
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
                actorIds?.forEach { put("actor_ids[]", it) }
                limit?.let { put("limit", it.toString()) }
                organizationId?.let { put("organization_id", it) }
                page?.let { put("page", it) }
                resolutionIds?.forEach { put("resolution_ids[]", it) }
                status?.forEach { put("status[]", it.toString()) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.connector_requests.requesters.list",
            route = "/v1/organizations/connector_requests/{directory_connector_id}/requesters",
            attributes = mapOf("anthropic.organization.connector_request.id" to _pathParam(0)),
            queryParams =
                listOf("actor_ids", "limit", "organization_id", "page", "resolution_ids", "status"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RequesterListParams &&
            directoryConnectorId == other.directoryConnectorId &&
            actorIds == other.actorIds &&
            limit == other.limit &&
            organizationId == other.organizationId &&
            page == other.page &&
            resolutionIds == other.resolutionIds &&
            status == other.status &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            directoryConnectorId,
            actorIds,
            limit,
            organizationId,
            page,
            resolutionIds,
            status,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "RequesterListParams{directoryConnectorId=$directoryConnectorId, actorIds=$actorIds, limit=$limit, organizationId=$organizationId, page=$page, resolutionIds=$resolutionIds, status=$status, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
