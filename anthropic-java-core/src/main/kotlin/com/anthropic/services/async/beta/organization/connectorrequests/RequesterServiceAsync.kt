package com.anthropic.services.async.beta.organization.connectorrequests

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectorrequests.requesters.RequesterListPageAsync
import com.anthropic.models.beta.organization.connectorrequests.requesters.RequesterListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface RequesterServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RequesterServiceAsync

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
    fun list(directoryConnectorId: String): CompletableFuture<RequesterListPageAsync> =
        list(directoryConnectorId, RequesterListParams.none())

    /** @see list */
    fun list(
        directoryConnectorId: String,
        params: RequesterListParams = RequesterListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RequesterListPageAsync> =
        list(params.toBuilder().directoryConnectorId(directoryConnectorId).build(), requestOptions)

    /** @see list */
    fun list(
        directoryConnectorId: String,
        params: RequesterListParams = RequesterListParams.none(),
    ): CompletableFuture<RequesterListPageAsync> =
        list(directoryConnectorId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: RequesterListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<RequesterListPageAsync>

    /** @see list */
    fun list(params: RequesterListParams): CompletableFuture<RequesterListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<RequesterListPageAsync> =
        list(directoryConnectorId, RequesterListParams.none(), requestOptions)

    /**
     * A view of [RequesterServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RequesterServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/connector_requests/{directory_connector_id}/requesters`, but is
         * otherwise the same as [RequesterServiceAsync.list].
         */
        fun list(
            directoryConnectorId: String
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>> =
            list(directoryConnectorId, RequesterListParams.none())

        /** @see list */
        fun list(
            directoryConnectorId: String,
            params: RequesterListParams = RequesterListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>> =
            list(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see list */
        fun list(
            directoryConnectorId: String,
            params: RequesterListParams = RequesterListParams.none(),
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>> =
            list(directoryConnectorId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: RequesterListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>>

        /** @see list */
        fun list(
            params: RequesterListParams
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<RequesterListPageAsync>> =
            list(directoryConnectorId, RequesterListParams.none(), requestOptions)
    }
}
