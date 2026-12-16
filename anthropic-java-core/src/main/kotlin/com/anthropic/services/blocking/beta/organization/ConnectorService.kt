package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectors.BetaConnector
import com.anthropic.models.beta.organization.connectors.ConnectorListPage
import com.anthropic.models.beta.organization.connectors.ConnectorListParams
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import com.anthropic.services.blocking.beta.organization.connectors.RbacRoleService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface ConnectorService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorService

    fun rbacRoles(): RbacRoleService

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
    fun retrieve(connectorId: String): BetaConnector =
        retrieve(connectorId, ConnectorRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        connectorId: String,
        params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnector = retrieve(params.toBuilder().connectorId(connectorId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        connectorId: String,
        params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
    ): BetaConnector = retrieve(connectorId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ConnectorRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnector

    /** @see retrieve */
    fun retrieve(params: ConnectorRetrieveParams): BetaConnector =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(connectorId: String, requestOptions: RequestOptions): BetaConnector =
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
    fun list(): ConnectorListPage = list(ConnectorListParams.none())

    /** @see list */
    fun list(
        params: ConnectorListParams = ConnectorListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ConnectorListPage

    /** @see list */
    fun list(params: ConnectorListParams = ConnectorListParams.none()): ConnectorListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ConnectorListPage =
        list(ConnectorListParams.none(), requestOptions)

    /** A view of [ConnectorService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorService.WithRawResponse

        fun rbacRoles(): RbacRoleService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connectors/{connector_id}`, but is
         * otherwise the same as [ConnectorService.retrieve].
         */
        @MustBeClosed
        fun retrieve(connectorId: String): HttpResponseFor<BetaConnector> =
            retrieve(connectorId, ConnectorRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            connectorId: String,
            params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnector> =
            retrieve(params.toBuilder().connectorId(connectorId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            connectorId: String,
            params: ConnectorRetrieveParams = ConnectorRetrieveParams.none(),
        ): HttpResponseFor<BetaConnector> = retrieve(connectorId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnector>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ConnectorRetrieveParams): HttpResponseFor<BetaConnector> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            connectorId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnector> =
            retrieve(connectorId, ConnectorRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connectors`, but is otherwise the
         * same as [ConnectorService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<ConnectorListPage> = list(ConnectorListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ConnectorListParams = ConnectorListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ConnectorListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ConnectorListParams = ConnectorListParams.none()
        ): HttpResponseFor<ConnectorListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ConnectorListPage> =
            list(ConnectorListParams.none(), requestOptions)
    }
}
