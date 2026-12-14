package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.BetaClaudeTagBundleRepositories
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.repositories.RepositoryUpdateParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface RepositoryService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): RepositoryService

    /**
     * Get the GitHub repositories a Bundle grants Claude write access or read-only access to, by
     * their current names. Access to a personal account's repositories and access that Claude's
     * GitHub App cannot use now are not returned.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun retrieve(bundleId: String): BetaClaudeTagBundleRepositories =
        retrieve(bundleId, RepositoryRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: RepositoryRetrieveParams = RepositoryRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleRepositories =
        retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: RepositoryRetrieveParams = RepositoryRetrieveParams.none(),
    ): BetaClaudeTagBundleRepositories = retrieve(bundleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: RepositoryRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleRepositories

    /** @see retrieve */
    fun retrieve(params: RepositoryRetrieveParams): BetaClaudeTagBundleRepositories =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundleRepositories =
        retrieve(bundleId, RepositoryRetrieveParams.none(), requestOptions)

    /**
     * Replace the GitHub repositories a Bundle grants Claude write access or read-only access to. A
     * list left out is unchanged, and null or an empty list clears it. To move a repository from
     * one list to the other, send both lists. An entry the list does not hold must be available to
     * the organization. Access that a read does not return is left as it is, except that adding
     * `owner&#47;*` removes access to a repository that Claude's GitHub App no longer reaches in
     * that GitHub organization. The later of two updates wins. Some Bundles are managed in
     * claude.ai, and an update of one returns 400.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaRepositoryLimitExceededException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaRepositoryNotAvailableException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaRepositoryReadOnlyException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaRepositoryRenamedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaRepositoryWritableException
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
    fun update(bundleId: String): BetaClaudeTagBundleRepositories =
        update(bundleId, RepositoryUpdateParams.none())

    /** @see update */
    fun update(
        bundleId: String,
        params: RepositoryUpdateParams = RepositoryUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleRepositories =
        update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see update */
    fun update(
        bundleId: String,
        params: RepositoryUpdateParams = RepositoryUpdateParams.none(),
    ): BetaClaudeTagBundleRepositories = update(bundleId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: RepositoryUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleRepositories

    /** @see update */
    fun update(params: RepositoryUpdateParams): BetaClaudeTagBundleRepositories =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(bundleId: String, requestOptions: RequestOptions): BetaClaudeTagBundleRepositories =
        update(bundleId, RepositoryUpdateParams.none(), requestOptions)

    /** A view of [RepositoryService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RepositoryService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/repositories`, but is otherwise the same
         * as [RepositoryService.retrieve].
         */
        @MustBeClosed
        fun retrieve(bundleId: String): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            retrieve(bundleId, RepositoryRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            params: RepositoryRetrieveParams = RepositoryRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            params: RepositoryRetrieveParams = RepositoryRetrieveParams.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            retrieve(bundleId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: RepositoryRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: RepositoryRetrieveParams
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            retrieve(bundleId, RepositoryRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/repositories`, but is otherwise the same
         * as [RepositoryService.update].
         */
        @MustBeClosed
        fun update(bundleId: String): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            update(bundleId, RepositoryUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            params: RepositoryUpdateParams = RepositoryUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            params: RepositoryUpdateParams = RepositoryUpdateParams.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            update(bundleId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: RepositoryUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleRepositories>

        /** @see update */
        @MustBeClosed
        fun update(
            params: RepositoryUpdateParams
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundleRepositories> =
            update(bundleId, RepositoryUpdateParams.none(), requestOptions)
    }
}
