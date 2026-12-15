package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaConnectorRequestBlock
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaDeletedConnectorRequestBlock
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockDeleteParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockListPageAsync
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockListParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockRetrieveParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockSetParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ConnectorRequestBlockServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorRequestBlockServiceAsync

    /**
     * Retrieve the organization's Connector Request Block for one directory connector.
     *
     * Returns `404` when the connector is not blocked.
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
    fun retrieve(directoryConnectorId: String): CompletableFuture<BetaConnectorRequestBlock> =
        retrieve(directoryConnectorId, ConnectorRequestBlockRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        params: ConnectorRequestBlockRetrieveParams = ConnectorRequestBlockRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnectorRequestBlock> =
        retrieve(
            params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
            requestOptions,
        )

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        params: ConnectorRequestBlockRetrieveParams = ConnectorRequestBlockRetrieveParams.none(),
    ): CompletableFuture<BetaConnectorRequestBlock> =
        retrieve(directoryConnectorId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ConnectorRequestBlockRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnectorRequestBlock>

    /** @see retrieve */
    fun retrieve(
        params: ConnectorRequestBlockRetrieveParams
    ): CompletableFuture<BetaConnectorRequestBlock> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequestBlock> =
        retrieve(directoryConnectorId, ConnectorRequestBlockRetrieveParams.none(), requestOptions)

    /**
     * List the organization's Connector Request Blocks, the most recently set first.
     *
     * A Connector Request Block stops the organization's members from asking for one directory
     * connector in claude.ai. It is identified by `directory_connector.id` and has no ID of its
     * own. A block is set with the Set Connector Request Block endpoint, by denying a Connector
     * Request with `block`, or by an owner who declines the connector with a block in claude.ai,
     * and it does not expire. It is removed with the Delete Connector Request Block endpoint, by
     * approving the connector's Connector Request, or when an owner enables the connector in
     * claude.ai. A block can exist for a connector that nobody asked for, and is independent of a
     * Connector Request's `status`.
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
    fun list(): CompletableFuture<ConnectorRequestBlockListPageAsync> =
        list(ConnectorRequestBlockListParams.none())

    /** @see list */
    fun list(
        params: ConnectorRequestBlockListParams = ConnectorRequestBlockListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ConnectorRequestBlockListPageAsync>

    /** @see list */
    fun list(
        params: ConnectorRequestBlockListParams = ConnectorRequestBlockListParams.none()
    ): CompletableFuture<ConnectorRequestBlockListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        requestOptions: RequestOptions
    ): CompletableFuture<ConnectorRequestBlockListPageAsync> =
        list(ConnectorRequestBlockListParams.none(), requestOptions)

    /**
     * Remove the organization's Connector Request Block for one directory connector, so that
     * members can ask for the connector again.
     *
     * Nothing else changes: members waiting on the connector keep waiting, and the connector is not
     * enabled. Returns `404` when the connector is not blocked, including when its block was
     * already removed.
     *
     * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A
     * request without it returns `404`, exactly as if the endpoint did not exist. The Connectors
     * API is in beta and is available to Claude Enterprise organizations only. It is not available
     * to Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     *
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun delete(directoryConnectorId: String): CompletableFuture<BetaDeletedConnectorRequestBlock> =
        delete(directoryConnectorId, ConnectorRequestBlockDeleteParams.none())

    /** @see delete */
    fun delete(
        directoryConnectorId: String,
        params: ConnectorRequestBlockDeleteParams = ConnectorRequestBlockDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedConnectorRequestBlock> =
        delete(
            params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
            requestOptions,
        )

    /** @see delete */
    fun delete(
        directoryConnectorId: String,
        params: ConnectorRequestBlockDeleteParams = ConnectorRequestBlockDeleteParams.none(),
    ): CompletableFuture<BetaDeletedConnectorRequestBlock> =
        delete(directoryConnectorId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: ConnectorRequestBlockDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedConnectorRequestBlock>

    /** @see delete */
    fun delete(
        params: ConnectorRequestBlockDeleteParams
    ): CompletableFuture<BetaDeletedConnectorRequestBlock> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaDeletedConnectorRequestBlock> =
        delete(directoryConnectorId, ConnectorRequestBlockDeleteParams.none(), requestOptions)

    /**
     * Block one directory connector for the organization, whether or not any member asked for it.
     *
     * Members can no longer ask for the connector, and every member waiting on it is denied, as the
     * Deny Connector Request endpoint does. The block is set whatever the Connector Request's
     * `status`. A block that is already present is left as it is and returned. Only a connector
     * that the connector directory lists and shows to the organization can be blocked with this
     * endpoint, and any other returns `404`. To block one that it no longer shows, deny its
     * Connector Request with `block`. A block on a connector that the organization has enabled
     * takes effect once the connector is removed.
     *
     * Setting a block is done in steps that each take effect on their own. A `503` means the call
     * may have stopped part of the way: members it denied stay denied, no block was recorded, and
     * repeating the call finishes it. A `503` with error code `block_not_recorded` means that every
     * waiting member was denied but the block was not recorded. Repeat the call to finish. If the
     * directory has stopped showing the connector meanwhile, the repeat returns `404`, and denying
     * its Connector Request with `block` sets the block instead.
     *
     * **Accepted credentials:** an Admin API key with the `write:connector_requests` scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-connectors-2026-09-16`. A
     * request without it returns `404`, exactly as if the endpoint did not exist. The Connectors
     * API is in beta and is available to Claude Enterprise organizations only. It is not available
     * to Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     *
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.connectorrequestblocks.BetaBlockNotRecordedException
     */
    fun set(directoryConnectorId: String): CompletableFuture<BetaConnectorRequestBlock> =
        set(directoryConnectorId, ConnectorRequestBlockSetParams.none())

    /** @see set */
    fun set(
        directoryConnectorId: String,
        params: ConnectorRequestBlockSetParams = ConnectorRequestBlockSetParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnectorRequestBlock> =
        set(params.toBuilder().directoryConnectorId(directoryConnectorId).build(), requestOptions)

    /** @see set */
    fun set(
        directoryConnectorId: String,
        params: ConnectorRequestBlockSetParams = ConnectorRequestBlockSetParams.none(),
    ): CompletableFuture<BetaConnectorRequestBlock> =
        set(directoryConnectorId, params, RequestOptions.none())

    /** @see set */
    fun set(
        params: ConnectorRequestBlockSetParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaConnectorRequestBlock>

    /** @see set */
    fun set(params: ConnectorRequestBlockSetParams): CompletableFuture<BetaConnectorRequestBlock> =
        set(params, RequestOptions.none())

    /** @see set */
    fun set(
        directoryConnectorId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequestBlock> =
        set(directoryConnectorId, ConnectorRequestBlockSetParams.none(), requestOptions)

    /**
     * A view of [ConnectorRequestBlockServiceAsync] that provides access to raw HTTP responses for
     * each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorRequestBlockServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/connector_request_blocks/{directory_connector_id}`, but is otherwise
         * the same as [ConnectorRequestBlockServiceAsync.retrieve].
         */
        fun retrieve(
            directoryConnectorId: String
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieve(directoryConnectorId, ConnectorRequestBlockRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            directoryConnectorId: String,
            params: ConnectorRequestBlockRetrieveParams =
                ConnectorRequestBlockRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieve(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see retrieve */
        fun retrieve(
            directoryConnectorId: String,
            params: ConnectorRequestBlockRetrieveParams = ConnectorRequestBlockRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieve(directoryConnectorId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ConnectorRequestBlockRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>>

        /** @see retrieve */
        fun retrieve(
            params: ConnectorRequestBlockRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieve(
                directoryConnectorId,
                ConnectorRequestBlockRetrieveParams.none(),
                requestOptions,
            )

        /**
         * Returns a raw HTTP response for `get /v1/organizations/connector_request_blocks`, but is
         * otherwise the same as [ConnectorRequestBlockServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ConnectorRequestBlockListPageAsync>> =
            list(ConnectorRequestBlockListParams.none())

        /** @see list */
        fun list(
            params: ConnectorRequestBlockListParams = ConnectorRequestBlockListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ConnectorRequestBlockListPageAsync>>

        /** @see list */
        fun list(
            params: ConnectorRequestBlockListParams = ConnectorRequestBlockListParams.none()
        ): CompletableFuture<HttpResponseFor<ConnectorRequestBlockListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ConnectorRequestBlockListPageAsync>> =
            list(ConnectorRequestBlockListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/organizations/connector_request_blocks/{directory_connector_id}`, but is otherwise
         * the same as [ConnectorRequestBlockServiceAsync.delete].
         */
        fun delete(
            directoryConnectorId: String
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            delete(directoryConnectorId, ConnectorRequestBlockDeleteParams.none())

        /** @see delete */
        fun delete(
            directoryConnectorId: String,
            params: ConnectorRequestBlockDeleteParams = ConnectorRequestBlockDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            delete(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see delete */
        fun delete(
            directoryConnectorId: String,
            params: ConnectorRequestBlockDeleteParams = ConnectorRequestBlockDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            delete(directoryConnectorId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: ConnectorRequestBlockDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>>

        /** @see delete */
        fun delete(
            params: ConnectorRequestBlockDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            delete(directoryConnectorId, ConnectorRequestBlockDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/connector_request_blocks/{directory_connector_id}`, but is otherwise
         * the same as [ConnectorRequestBlockServiceAsync.set].
         */
        fun set(
            directoryConnectorId: String
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            set(directoryConnectorId, ConnectorRequestBlockSetParams.none())

        /** @see set */
        fun set(
            directoryConnectorId: String,
            params: ConnectorRequestBlockSetParams = ConnectorRequestBlockSetParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            set(
                params.toBuilder().directoryConnectorId(directoryConnectorId).build(),
                requestOptions,
            )

        /** @see set */
        fun set(
            directoryConnectorId: String,
            params: ConnectorRequestBlockSetParams = ConnectorRequestBlockSetParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            set(directoryConnectorId, params, RequestOptions.none())

        /** @see set */
        fun set(
            params: ConnectorRequestBlockSetParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>>

        /** @see set */
        fun set(
            params: ConnectorRequestBlockSetParams
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            set(params, RequestOptions.none())

        /** @see set */
        fun set(
            directoryConnectorId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            set(directoryConnectorId, ConnectorRequestBlockSetParams.none(), requestOptions)
    }
}
