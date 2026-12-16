package com.anthropic.models.beta.organization.connectors.rbacroles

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
 * List what each of the organization's RBAC Roles grants for one Connector.
 *
 * There is one entry per RBAC Role the organization has, whether or not the role grants the
 * connector, in the order the List RBAC Roles endpoint returns the roles. RBAC Roles limit only
 * members whose organization role is `managed`. Such a member may use the connector when any RBAC
 * Role they hold grants it, and the Connector's `enabled` switch and `tool_policies` still apply.
 * An organization with no RBAC Roles gets an empty list. Read a role's `display_name` with the Get
 * RBAC Role endpoint, which needs its own scopes.
 *
 * An entry's `permission` is `unknown` when this endpoint did not determine that role's access,
 * because the role holds more permissions than this endpoint reads or was no longer found when its
 * permissions were read. Do not read `unknown` as `blocked`. Read the page again, and if the value
 * persists, list that role's permissions with the List RBAC Role Permissions endpoint, which needs
 * one of its own scopes, such as `read:org_audit`.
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
class RbacRoleListParams
private constructor(
    private val connectorId: String?,
    private val limit: Long?,
    private val organizationId: String?,
    private val page: String?,
    private val betas: List<AnthropicBeta>?,
    private val additionalHeaders: Headers,
    private val additionalQueryParams: QueryParams,
) : Params {

    /** ID of the Connector (prefixed `mcpsrv_`). */
    fun connectorId(): Optional<String> = Optional.ofNullable(connectorId)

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

    /** This endpoint is in beta: requests must send `ce-connectors-2026-09-16` in this header. */
    fun betas(): Optional<List<AnthropicBeta>> = Optional.ofNullable(betas)

    /** Additional headers to send with the request. */
    fun _additionalHeaders(): Headers = additionalHeaders

    /** Additional query param to send with the request. */
    fun _additionalQueryParams(): QueryParams = additionalQueryParams

    fun toBuilder() = Builder().from(this)

    companion object {

        @JvmStatic fun none(): RbacRoleListParams = builder().build()

        /** Returns a mutable builder for constructing an instance of [RbacRoleListParams]. */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [RbacRoleListParams]. */
    class Builder internal constructor() {

        private var connectorId: String? = null
        private var limit: Long? = null
        private var organizationId: String? = null
        private var page: String? = null
        private var betas: MutableList<AnthropicBeta>? = null
        private var additionalHeaders: Headers.Builder = Headers.builder()
        private var additionalQueryParams: QueryParams.Builder = QueryParams.builder()

        @JvmSynthetic
        internal fun from(rbacRoleListParams: RbacRoleListParams) = apply {
            connectorId = rbacRoleListParams.connectorId
            limit = rbacRoleListParams.limit
            organizationId = rbacRoleListParams.organizationId
            page = rbacRoleListParams.page
            betas = rbacRoleListParams.betas?.toMutableList()
            additionalHeaders = rbacRoleListParams.additionalHeaders.toBuilder()
            additionalQueryParams = rbacRoleListParams.additionalQueryParams.toBuilder()
        }

        /** ID of the Connector (prefixed `mcpsrv_`). */
        fun connectorId(connectorId: String?) = apply { this.connectorId = connectorId }

        /** Alias for calling [Builder.connectorId] with `connectorId.orElse(null)`. */
        fun connectorId(connectorId: Optional<String>) = connectorId(connectorId.getOrNull())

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
         * Returns an immutable instance of [RbacRoleListParams].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         */
        fun build(): RbacRoleListParams =
            RbacRoleListParams(
                connectorId,
                limit,
                organizationId,
                page,
                betas?.toImmutable(),
                additionalHeaders.build(),
                additionalQueryParams.build(),
            )
    }

    fun _pathParam(index: Int): String =
        when (index) {
            0 -> connectorId ?: ""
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
                limit?.let { put("limit", it.toString()) }
                organizationId?.let { put("organization_id", it) }
                page?.let { put("page", it) }
                putAll(additionalQueryParams)
            }
            .build()

    override fun _spanData(): SpanData =
        SpanData(
            name = "anthropic.organization.connectors.rbac_roles.list",
            route = "/v1/organizations/connectors/{connector_id}/rbac_roles",
            attributes = mapOf("anthropic.organization.connector.id" to _pathParam(0)),
            queryParams = listOf("limit", "organization_id", "page"),
        )

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is RbacRoleListParams &&
            connectorId == other.connectorId &&
            limit == other.limit &&
            organizationId == other.organizationId &&
            page == other.page &&
            betas == other.betas &&
            additionalHeaders == other.additionalHeaders &&
            additionalQueryParams == other.additionalQueryParams
    }

    override fun hashCode(): Int =
        Objects.hash(
            connectorId,
            limit,
            organizationId,
            page,
            betas,
            additionalHeaders,
            additionalQueryParams,
        )

    override fun toString() =
        "RbacRoleListParams{connectorId=$connectorId, limit=$limit, organizationId=$organizationId, page=$page, betas=$betas, additionalHeaders=$additionalHeaders, additionalQueryParams=$additionalQueryParams}"
}
