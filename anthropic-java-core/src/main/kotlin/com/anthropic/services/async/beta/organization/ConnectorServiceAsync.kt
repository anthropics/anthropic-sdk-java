package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectors.BetaConnector
import com.anthropic.models.beta.organization.connectors.ConnectorListPageAsync
import com.anthropic.models.beta.organization.connectors.ConnectorListParams
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import com.anthropic.services.async.beta.organization.connectors.RbacRoleServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ConnectorServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorServiceAsync

    fun rbacRoles(): RbacRoleServiceAsync

    /**
     * Retrieve one of the organization's Connectors by ID.
     *
     * A connector the organization has removed returns `404`.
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
    fun retrieve(connectorId: String): CompletableFuture<BetaConnector> =
        retrieve(connectorId, ConnectorRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        connectorId: String,
        params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnector> =
        retrieve(params.toBuilder().connectorId(connectorId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        connectorId: String,
        params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
    ): CompletableFuture<BetaConnector> = retrieve(connectorId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ConnectorRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnector>

    /** @see retrieve */
    fun retrieve(params: ConnectorRetrieveParams): CompletableFuture<BetaConnector> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        connectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnector> =
        retrieve(connectorId, ConnectorRetrieveParams.none(), requestOptions)

    /**
     * List the organization's Connectors, the most recently added first.
     *
     * A Connector is a remote MCP server the organization has added for its members: from the
     * connector directory in claude.ai, as a custom connector by URL, by approving a Connector
     * Request, or added by Anthropic (see `created_by`). A removed connector is not listed.
     * `enabled` is the owner's on/off switch, and `tool_policies` are the most the owner lets
     * members allow for each tool, with `*` as the connector-wide default. What each RBAC Role
     * grants for a connector is on the List Connector RBAC Roles endpoint.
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
     *
     * @throws com.anthropic.models.beta.organization.connectors.BetaTooManyConnectorsException
     */
    fun list(): CompletableFuture<ConnectorListPageAsync> = list(ConnectorListParams.none())

    /** @see list */
    fun list(
        params: ConnectorListParams = ConnectorListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConnectorListPageAsync>

    /** @see list */
    fun list(
        params: ConnectorListParams = ConnectorListParams.none()
    ): CompletableFuture<ConnectorListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ConnectorListPageAsync> =
        list(ConnectorListParams.none(), requestOptions)

    /**
     * A view of [ConnectorServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorServiceAsync.WithRawResponse

        fun rbacRoles(): RbacRoleServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connectors/{connector_id}`, but is
         * otherwise the same as [ConnectorServiceAsync.retrieve].
         */
        fun retrieve(connectorId: String): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieve(connectorId, ConnectorRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            connectorId: String,
            params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieve(params.toBuilder().connectorId(connectorId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            connectorId: String,
            params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieve(connectorId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnector>>

        /** @see retrieve */
        fun retrieve(
            params: ConnectorRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            connectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieve(connectorId, ConnectorRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connectors`, but is otherwise the
         * same as [ConnectorServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ConnectorListPageAsync>> =
            list(ConnectorListParams.none())

        /** @see list */
        fun list(
            params: ConnectorListParams = ConnectorListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConnectorListPageAsync>>

        /** @see list */
        fun list(
            params: ConnectorListParams = ConnectorListParams.none()
        ): CompletableFuture<HttpResponseFor<ConnectorListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ConnectorListPageAsync>> =
            list(ConnectorListParams.none(), requestOptions)
    }
}
