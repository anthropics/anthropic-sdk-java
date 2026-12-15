package com.anthropic.services.blocking.beta.organization.connectorrequests

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectorrequests.requesters.RequesterListPage
import com.anthropic.models.beta.organization.connectorrequests.requesters.RequesterListParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface RequesterService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RequesterService

    /**
     * List the members who asked for one directory connector, one entry per request, newest first.
     *
     * A member who asked again after a decision has one entry per request, and only current
     * members' requests are listed. The entries that one decision answered share its
     * `resolution_id`, so filter by `resolution_ids[]` to list the members one decision answered.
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
    fun list(directoryConnectorId: String): RequesterListPage =
        list(directoryConnectorId, RequesterListParams.none())

    /** @see list */
    fun list(
        directoryConnectorId: String,
        params: RequesterListParams = RequesterListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RequesterListPage =
        list(params.toBuilder().directoryConnectorId(directoryConnectorId).build(), requestOptions)

    /** @see list */
    fun list(
        directoryConnectorId: String,
        params: RequesterListParams = RequesterListParams.none(),
    ): RequesterListPage = list(directoryConnectorId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: RequesterListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): RequesterListPage

    /** @see list */
    fun list(params: RequesterListParams): RequesterListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(directoryConnectorId: String, requestOptions: RequestOptions): RequesterListPage =
        list(directoryConnectorId, RequesterListParams.none(), requestOptions)

    /** A view of [RequesterService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): RequesterService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/connector_requests/{directory_connector_id}/requesters`, but is
         * otherwise the same as [RequesterService.list].
         */
        @MustBeClosed
        fun list(directoryConnectorId: String): HttpResponseFor<RequesterListPage> =
            list(directoryConnectorId, RequesterListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            directoryConnectorId: String,
            params: RequesterListParams = RequesterListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RequesterListPage> =
            list(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see list */
        @MustBeClosed
        fun list(
            directoryConnectorId: String,
            params: RequesterListParams = RequesterListParams.none(),
        ): HttpResponseFor<RequesterListPage> =
            list(directoryConnectorId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: RequesterListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<RequesterListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: RequesterListParams): HttpResponseFor<RequesterListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RequesterListPage> =
            list(directoryConnectorId, RequesterListParams.none(), requestOptions)
    }
}
