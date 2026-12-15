package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequest
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestApproveParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestDenyParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListPage
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestRetrieveParams
import com.anthropic.services.blocking.beta.organization.connectorrequests.RequesterService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface ConnectorRequestService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorRequestService

    fun requesters(): RequesterService

    /**
     * Retrieve the organization's Connector Request for one directory connector.
     *
     * Returns `404` when no current member of the organization has asked for the connector.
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
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsException
     */
    fun retrieve(directoryConnectorId: String): BetaConnectorRequest =
        retrieve(directoryConnectorId, ConnectorRequestRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        params: ConnectorRequestRetrieveParams = ConnectorRequestRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest =
        retrieve(
            params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
            requestOptions,
        )

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        params: ConnectorRequestRetrieveParams = ConnectorRequestRetrieveParams.none(),
    ): BetaConnectorRequest = retrieve(directoryConnectorId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ConnectorRequestRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest

    /** @see retrieve */
    fun retrieve(params: ConnectorRequestRetrieveParams): BetaConnectorRequest =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): BetaConnectorRequest =
        retrieve(directoryConnectorId, ConnectorRequestRetrieveParams.none(), requestOptions)

    /**
     * List the organization's Connector Requests, the most recently requested first.
     *
     * A Connector Request gathers the requests that the organization's members make, in claude.ai's
     * connector directory, for one connector. There is one per directory connector that a current
     * member has asked for, identified by `directory_connector.id`, with no ID of its own. Its
     * `status` is `pending` while any member is waiting for a decision, and otherwise reports the
     * most recent decision, made through this API or by an owner in claude.ai. When a member asks
     * again after a decision, the same Connector Request returns to `pending`. Only current
     * members' requests count: when a member leaves, their requests stop counting, and a Connector
     * Request with no requester left is no longer returned.
     *
     * Filters combine, and apply again on every page, so a Connector Request decided while you page
     * through `status[]=pending` drops out of later pages, and one asked for again while you page
     * can appear twice or be skipped. A recent decision or block change, made through this API or
     * in claude.ai, may not show in reads right away.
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
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsException
     */
    fun list(): ConnectorRequestListPage = list(ConnectorRequestListParams.none())

    /** @see list */
    fun list(
        params: ConnectorRequestListParams = ConnectorRequestListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ConnectorRequestListPage

    /** @see list */
    fun list(
        params: ConnectorRequestListParams = ConnectorRequestListParams.none()
    ): ConnectorRequestListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ConnectorRequestListPage =
        list(ConnectorRequestListParams.none(), requestOptions)

    /**
     * Approve the organization's Connector Request for one directory connector: enable the
     * connector for the organization and approve every member waiting on it.
     *
     * The connector is enabled exactly as when an owner enables it in claude.ai with no options:
     * under the listing's name and URL, without managed sign-in, and with no RBAC Role assignment,
     * so members whose role grants all connectors can use it at once. Every waiting member is
     * approved, with this key as `resolved_by` and one new `resolution_id`, any Connector Request
     * Block on the connector is removed, and the returned Connector Request's `connector_id` is the
     * enabled Connector's ID. If the organization already has a Connector for the listing, nothing
     * is created and the members are approved against it.
     *
     * The call is accepted while the Connector Request is `pending` or `approved`. While it is
     * `approved` and the organization still has the Connector, the call enables nothing and only
     * removes any block. While it is `denied`, the call returns a `400` with error code
     * `connector_request_denied`, because enabling a connector with nobody waiting would leave the
     * status `denied`. Enable the connector in claude.ai's settings instead, or remove any
     * Connector Request Block and approve after a member asks again.
     *
     * Some connectors cannot be enabled through this API while the organization has no Connector
     * for the listing, and return a `400`: one that needs input at enable time that only
     * claude.ai's settings can take (`connector_requires_setup`, whose `details.setup` says which
     * input), one the organization enabled earlier and has since removed
     * (`connector_previously_removed`), any connector while the organization must accept legal
     * terms each time it enables one (`legal_attestation_required`), and one that cannot be enabled
     * in claude.ai either (`connector_unavailable`). In the first three cases an owner can enable
     * the connector in claude.ai, which approves this request; in the last, deny the request so
     * that the members waiting on it are answered. Approvals that enable a connector are also rate
     * limited for each organization, beyond the Admin API's request limits, and a `429` means
     * nothing changed.
     *
     * Approving is done in steps that each take effect on their own. A `503` means the call may
     * have stopped part of the way: a Connector it enabled stays enabled, members it approved stay
     * approved, and repeating the call finishes it. A `503` with error code `block_not_removed`
     * means that everything but removing the block was done. Repeat the call, or delete the
     * Connector Request Block, to finish.
     *
     * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A
     * request without it returns `404`, exactly as if the endpoint did not exist. The Connectors
     * API is in beta and is available to Claude Enterprise organizations only. It is not available
     * to Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     *
     * @throws com.anthropic.models.CmekKeyDisabledException
     * @throws
     *   com.anthropic.models.beta.organization.connectors.BetaConnectorPreviouslyRemovedException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestDeniedException
     * @throws com.anthropic.models.beta.organization.connectors.BetaConnectorRequiresSetupException
     * @throws com.anthropic.models.beta.organization.connectors.BetaConnectorUnavailableException
     * @throws com.anthropic.models.beta.organization.BetaLegalAttestationRequiredException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRemovedException
     */
    fun approve(directoryConnectorId: String): BetaConnectorRequest =
        approve(directoryConnectorId, ConnectorRequestApproveParams.none())

    /** @see approve */
    fun approve(
        directoryConnectorId: String,
        params: ConnectorRequestApproveParams = ConnectorRequestApproveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest =
        approve(
            params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
            requestOptions,
        )

    /** @see approve */
    fun approve(
        directoryConnectorId: String,
        params: ConnectorRequestApproveParams = ConnectorRequestApproveParams.none(),
    ): BetaConnectorRequest = approve(directoryConnectorId, params, RequestOptions.none())

    /** @see approve */
    fun approve(
        params: ConnectorRequestApproveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest

    /** @see approve */
    fun approve(params: ConnectorRequestApproveParams): BetaConnectorRequest =
        approve(params, RequestOptions.none())

    /** @see approve */
    fun approve(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): BetaConnectorRequest =
        approve(directoryConnectorId, ConnectorRequestApproveParams.none(), requestOptions)

    /**
     * Deny the organization's Connector Request for one directory connector: every member waiting
     * on it is denied, and with `block` the connector is also blocked, so that members can no
     * longer ask for it.
     *
     * The denial uses this key as `resolved_by` and one new `resolution_id`. Members are not
     * emailed, and claude.ai shows them the outcome. The call is also accepted as a retry while the
     * Connector Request is `denied`, and then sets the block if `block` is true and no block is set
     * yet. While the Connector Request is `approved`, the call returns a `400` with error code
     * `connector_request_approved`. Set a Connector Request Block instead if members should not be
     * able to ask for the connector again.
     *
     * Denying is done in steps that each take effect on their own. A `503` means the call may have
     * stopped part of the way: members it denied stay denied, and repeating the call finishes it. A
     * `503` with error code `block_not_recorded` means that the members were denied but the block
     * was not recorded. Repeat the call to finish.
     *
     * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A
     * request without it returns `404`, exactly as if the endpoint did not exist. The Connectors
     * API is in beta and is available to Claude Enterprise organizations only. It is not available
     * to Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     *
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequestApprovedException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequests.BetaTooManyConnectorRequestsException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRecordedException
     */
    fun deny(directoryConnectorId: String): BetaConnectorRequest =
        deny(directoryConnectorId, ConnectorRequestDenyParams.none())

    /** @see deny */
    fun deny(
        directoryConnectorId: String,
        params: ConnectorRequestDenyParams = ConnectorRequestDenyParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest =
        deny(params.toBuilder().directoryConnectorId(directoryConnectorId).build(), requestOptions)

    /** @see deny */
    fun deny(
        directoryConnectorId: String,
        params: ConnectorRequestDenyParams = ConnectorRequestDenyParams.none(),
    ): BetaConnectorRequest = deny(directoryConnectorId, params, RequestOptions.none())

    /** @see deny */
    fun deny(
        params: ConnectorRequestDenyParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaConnectorRequest

    /** @see deny */
    fun deny(params: ConnectorRequestDenyParams): BetaConnectorRequest =
        deny(params, RequestOptions.none())

    /** @see deny */
    fun deny(directoryConnectorId: String, requestOptions: RequestOptions): BetaConnectorRequest =
        deny(directoryConnectorId, ConnectorRequestDenyParams.none(), requestOptions)

    /**
     * A view of [ConnectorRequestService] that provides access to raw HTTP responses for each
     * method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorRequestService.WithRawResponse

        fun requesters(): RequesterService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/connector_requests/{directory_connector_id}`, but is otherwise the same
         * as [ConnectorRequestService.retrieve].
         */
        @MustBeClosed
        fun retrieve(directoryConnectorId: String): HttpResponseFor<BetaConnectorRequest> =
            retrieve(directoryConnectorId, ConnectorRequestRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            directoryConnectorId: String,
            params: ConnectorRequestRetrieveParams = ConnectorRequestRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            retrieve(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            directoryConnectorId: String,
            params: ConnectorRequestRetrieveParams = ConnectorRequestRetrieveParams.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            retrieve(directoryConnectorId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ConnectorRequestRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ConnectorRequestRetrieveParams
        ): HttpResponseFor<BetaConnectorRequest> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnectorRequest> =
            retrieve(directoryConnectorId, ConnectorRequestRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connector_requests`, but is
         * otherwise the same as [ConnectorRequestService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<ConnectorRequestListPage> =
            list(ConnectorRequestListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ConnectorRequestListParams = ConnectorRequestListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ConnectorRequestListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ConnectorRequestListParams = ConnectorRequestListParams.none()
        ): HttpResponseFor<ConnectorRequestListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ConnectorRequestListPage> =
            list(ConnectorRequestListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/connector_requests/{directory_connector_id}/approve`, but is otherwise
         * the same as [ConnectorRequestService.approve].
         */
        @MustBeClosed
        fun approve(directoryConnectorId: String): HttpResponseFor<BetaConnectorRequest> =
            approve(directoryConnectorId, ConnectorRequestApproveParams.none())

        /** @see approve */
        @MustBeClosed
        fun approve(
            directoryConnectorId: String,
            params: ConnectorRequestApproveParams = ConnectorRequestApproveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            approve(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see approve */
        @MustBeClosed
        fun approve(
            directoryConnectorId: String,
            params: ConnectorRequestApproveParams = ConnectorRequestApproveParams.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            approve(directoryConnectorId, params, RequestOptions.none())

        /** @see approve */
        @MustBeClosed
        fun approve(
            params: ConnectorRequestApproveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest>

        /** @see approve */
        @MustBeClosed
        fun approve(params: ConnectorRequestApproveParams): HttpResponseFor<BetaConnectorRequest> =
            approve(params, RequestOptions.none())

        /** @see approve */
        @MustBeClosed
        fun approve(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnectorRequest> =
            approve(directoryConnectorId, ConnectorRequestApproveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/connector_requests/{directory_connector_id}/deny`, but is otherwise the
         * same as [ConnectorRequestService.deny].
         */
        @MustBeClosed
        fun deny(directoryConnectorId: String): HttpResponseFor<BetaConnectorRequest> =
            deny(directoryConnectorId, ConnectorRequestDenyParams.none())

        /** @see deny */
        @MustBeClosed
        fun deny(
            directoryConnectorId: String,
            params: ConnectorRequestDenyParams = ConnectorRequestDenyParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            deny(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see deny */
        @MustBeClosed
        fun deny(
            directoryConnectorId: String,
            params: ConnectorRequestDenyParams = ConnectorRequestDenyParams.none(),
        ): HttpResponseFor<BetaConnectorRequest> =
            deny(directoryConnectorId, params, RequestOptions.none())

        /** @see deny */
        @MustBeClosed
        fun deny(
            params: ConnectorRequestDenyParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaConnectorRequest>

        /** @see deny */
        @MustBeClosed
        fun deny(params: ConnectorRequestDenyParams): HttpResponseFor<BetaConnectorRequest> =
            deny(params, RequestOptions.none())

        /** @see deny */
        @MustBeClosed
        fun deny(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnectorRequest> =
            deny(directoryConnectorId, ConnectorRequestDenyParams.none(), requestOptions)
    }
}
