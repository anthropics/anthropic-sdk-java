package com.anthropic.services.async.beta.organization.connectors

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectors.rbacroles.RbacRoleListPageAsync
import com.anthropic.models.beta.organization.connectors.rbacroles.RbacRoleListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface RbacRoleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RbacRoleServiceAsync

    /**
     * List what each of the organization's RBAC Roles grants for one Connector.
     *
     * There is one entry per RBAC Role the organization has, whether or not the role grants the
     * connector, in the order the List RBAC Roles endpoint returns the roles. RBAC Roles limit only
     * members whose organization role is `managed`. Such a member may use the connector when any
     * RBAC Role they hold grants it, and the Connector's `enabled` switch and `tool_policies` still
     * apply. An organization with no RBAC Roles gets an empty list. Read a role's `display_name`
     * with the Get RBAC Role endpoint, which needs its own scopes.
     *
     * An entry's `permission` is `unknown` when this endpoint did not determine that role's access,
     * because the role holds more permissions than this endpoint reads or was no longer found when
     * its permissions were read. Do not read `unknown` as `blocked`. Read the page again, and if
     * the value persists, list that role's permissions with the List RBAC Role Permissions
     * endpoint, which needs one of its own scopes, such as `read:org_audit`.
     *
     * **Accepted credentials:** an Admin API key with the `read:connectors` or `read:org_audit`
     * scope, or a Compliance Access Key with the `read:compliance_org_data` scope. That scope is
     * accepted only while the Compliance API is enabled.
     *
     * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A
     * request without it returns `404`, exactly as if the endpoint did not exist. The Connectors
     * API is in beta and is available to Claude Enterprise organizations only. It is not available
     * to Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     */
    fun list(connectorId: String): CompletableFuture<RbacRoleListPageAsync> =
        list(connectorId, RbacRoleListParams.none())

    /** @see list */
    fun list(
        connectorId: String,
        params: RbacRoleListParams = RbacRoleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RbacRoleListPageAsync> =
        list(params.toBuilder().connectorId(connectorId).build(), requestOptions)

    /** @see list */
    fun list(
        connectorId: String,
        params: RbacRoleListParams = RbacRoleListParams.none(),
    ): CompletableFuture<RbacRoleListPageAsync> = list(connectorId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: RbacRoleListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RbacRoleListPageAsync>

    /** @see list */
    fun list(params: RbacRoleListParams): CompletableFuture<RbacRoleListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        connectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<RbacRoleListPageAsync> =
        list(connectorId, RbacRoleListParams.none(), requestOptions)

    /**
     * A view of [RbacRoleServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RbacRoleServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/connectors/{connector_id}/rbac_roles`, but is otherwise the same as
         * [RbacRoleServiceAsync.list].
         */
        fun list(connectorId: String): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>> =
            list(connectorId, RbacRoleListParams.none())

        /** @see list */
        fun list(
            connectorId: String,
            params: RbacRoleListParams = RbacRoleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>> =
            list(params.toBuilder().connectorId(connectorId).build(), requestOptions)

        /** @see list */
        fun list(
            connectorId: String,
            params: RbacRoleListParams = RbacRoleListParams.none(),
        ): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>> =
            list(connectorId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: RbacRoleListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>>

        /** @see list */
        fun list(
            params: RbacRoleListParams
        ): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            connectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RbacRoleListPageAsync>> =
            list(connectorId, RbacRoleListParams.none(), requestOptions)
    }
}
