package com.anthropic.services.async.beta.organization.claudetag

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.claudetag.bundles.BetaClaudeTagBundle
import com.anthropic.models.beta.organization.claudetag.bundles.BundleCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListPageAsync
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleUpdateParams
import com.anthropic.services.async.beta.organization.claudetag.bundles.CredentialServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.DomainServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.PluginServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.RepositoryServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.TargetServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BundleServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BundleServiceAsync

    fun plugins(): PluginServiceAsync

    fun repositories(): RepositoryServiceAsync

    fun credentials(): CredentialServiceAsync

    fun domains(): DomainServiceAsync

    fun targets(): TargetServiceAsync

    /**
     * Create a Bundle. The new Bundle grants nothing and is not attached to anything. Two Bundles
     * can have the same `display_name`, so sending the request again creates a second Bundle. After
     * a timeout or a 5xx error, wait briefly, then list the Bundles before you send the request
     * again. The request returns 400 if the organization already has 400 or more Bundles.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleLimitExceededException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     */
    fun create(params: BundleCreateParams): CompletableFuture<BetaClaudeTagBundle> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BundleCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundle>

    /**
     * Get one Bundle. What the Bundle grants is not returned. Get Bundle Plugins, Get Bundle
     * Repositories, List Bundle Credentials, and List Bundle Domains return its Plugins,
     * repositories, credentials (without any secret), and domains.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun retrieve(bundleId: String): CompletableFuture<BetaClaudeTagBundle> =
        retrieve(bundleId, BundleRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: BundleRetrieveParams = BundleRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundle> =
        retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: BundleRetrieveParams = BundleRetrieveParams.none(),
    ): CompletableFuture<BetaClaudeTagBundle> = retrieve(bundleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BundleRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundle>

    /** @see retrieve */
    fun retrieve(params: BundleRetrieveParams): CompletableFuture<BetaClaudeTagBundle> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaClaudeTagBundle> =
        retrieve(bundleId, BundleRetrieveParams.none(), requestOptions)

    /**
     * Change a Bundle's name, description, or instructions. The update is partial: a field left out
     * is unchanged. To clear `description` or `instructions`, send null or an empty string. The
     * later of two updates wins. Sessions that start after the change use the new instructions;
     * sessions already running keep the ones they started with. Some Bundles are managed in
     * claude.ai, and an update of one returns 400.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
     */
    fun update(bundleId: String): CompletableFuture<BetaClaudeTagBundle> =
        update(bundleId, BundleUpdateParams.none())

    /** @see update */
    fun update(
        bundleId: String,
        params: BundleUpdateParams = BundleUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundle> =
        update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see update */
    fun update(
        bundleId: String,
        params: BundleUpdateParams = BundleUpdateParams.none(),
    ): CompletableFuture<BetaClaudeTagBundle> = update(bundleId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BundleUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundle>

    /** @see update */
    fun update(params: BundleUpdateParams): CompletableFuture<BetaClaudeTagBundle> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        bundleId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaClaudeTagBundle> =
        update(bundleId, BundleUpdateParams.none(), requestOptions)

    /**
     * List the organization's Bundles, newest first by `created_at`. A Bundle that Claude Tag
     * manages for itself is not listed.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun list(): CompletableFuture<BundleListPageAsync> = list(BundleListParams.none())

    /** @see list */
    fun list(
        params: BundleListParams = BundleListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BundleListPageAsync>

    /** @see list */
    fun list(
        params: BundleListParams = BundleListParams.none()
    ): CompletableFuture<BundleListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<BundleListPageAsync> =
        list(BundleListParams.none(), requestOptions)

    /**
     * A view of [BundleServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BundleServiceAsync.WithRawResponse

        fun plugins(): PluginServiceAsync.WithRawResponse

        fun repositories(): RepositoryServiceAsync.WithRawResponse

        fun credentials(): CredentialServiceAsync.WithRawResponse

        fun domains(): DomainServiceAsync.WithRawResponse

        fun targets(): TargetServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/organizations/claude_tag/bundles`, but is
         * otherwise the same as [BundleServiceAsync.create].
         */
        fun create(
            params: BundleCreateParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BundleCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>>

        /**
         * Returns a raw HTTP response for `get /v1/organizations/claude_tag/bundles/{bundle_id}`,
         * but is otherwise the same as [BundleServiceAsync.retrieve].
         */
        fun retrieve(bundleId: String): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieve(bundleId, BundleRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            bundleId: String,
            params: BundleRetrieveParams = BundleRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            bundleId: String,
            params: BundleRetrieveParams = BundleRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieve(bundleId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BundleRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>>

        /** @see retrieve */
        fun retrieve(
            params: BundleRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            bundleId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieve(bundleId, BundleRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/organizations/claude_tag/bundles/{bundle_id}`,
         * but is otherwise the same as [BundleServiceAsync.update].
         */
        fun update(bundleId: String): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            update(bundleId, BundleUpdateParams.none())

        /** @see update */
        fun update(
            bundleId: String,
            params: BundleUpdateParams = BundleUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see update */
        fun update(
            bundleId: String,
            params: BundleUpdateParams = BundleUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            update(bundleId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BundleUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>>

        /** @see update */
        fun update(
            params: BundleUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            bundleId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            update(bundleId, BundleUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/claude_tag/bundles`, but is
         * otherwise the same as [BundleServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<BundleListPageAsync>> =
            list(BundleListParams.none())

        /** @see list */
        fun list(
            params: BundleListParams = BundleListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BundleListPageAsync>>

        /** @see list */
        fun list(
            params: BundleListParams = BundleListParams.none()
        ): CompletableFuture<HttpResponseFor<BundleListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BundleListPageAsync>> =
            list(BundleListParams.none(), requestOptions)
    }
}
