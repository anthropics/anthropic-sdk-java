package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomain
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagDeletedBundleDomain
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainListPage
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainListParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainUpdateParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface DomainService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): DomainService

    /**
     * Allow or block requests in the sessions that can use a Bundle. In an Anthropic-hosted
     * environment, this does not apply to Claude's fetch tool or to API requests and Git operations
     * on GitHub. A Bundle attached closer to the channel can override a block. Allowing a named
     * host covers only `GET`, `HEAD`, and `OPTIONS` by default and stops other methods that only
     * the environment allowed. The request can be sent again after a timeout or a 5xx: it returns
     * 409 if the Bundle Domain was stored.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.BetaCredentialHostRestrictedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainLimitExceededException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainAlreadyExistsException
     */
    fun create(bundleId: String, params: DomainCreateParams): BetaClaudeTagBundleDomain =
        create(bundleId, params, RequestOptions.none())

    /** @see create */
    fun create(
        bundleId: String,
        params: DomainCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain =
        create(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see create */
    fun create(params: DomainCreateParams): BetaClaudeTagBundleDomain =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: DomainCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain

    /**
     * Get one Bundle Domain.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun retrieve(domainId: String, params: DomainRetrieveParams): BetaClaudeTagBundleDomain =
        retrieve(domainId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        domainId: String,
        params: DomainRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain =
        retrieve(params.toBuilder().domainId(domainId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: DomainRetrieveParams): BetaClaudeTagBundleDomain =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: DomainRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain

    /**
     * Change a Bundle Domain. It keeps its identifier. A field left out is unchanged, also inside
     * `match`. A change of `action` must also send `ports`, `methods`, and `path_patterns`.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.BetaCredentialHostRestrictedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainLimitExceededException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainReadOnlyException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainAlreadyExistsException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
     */
    fun update(domainId: String, params: DomainUpdateParams): BetaClaudeTagBundleDomain =
        update(domainId, params, RequestOptions.none())

    /** @see update */
    fun update(
        domainId: String,
        params: DomainUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain =
        update(params.toBuilder().domainId(domainId).build(), requestOptions)

    /** @see update */
    fun update(params: DomainUpdateParams): BetaClaudeTagBundleDomain =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: DomainUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundleDomain

    /**
     * List the hosts that a Bundle allows or blocks, newest first by `created_at`.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun list(bundleId: String): DomainListPage = list(bundleId, DomainListParams.none())

    /** @see list */
    fun list(
        bundleId: String,
        params: DomainListParams = DomainListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DomainListPage = list(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see list */
    fun list(bundleId: String, params: DomainListParams = DomainListParams.none()): DomainListPage =
        list(bundleId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: DomainListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): DomainListPage

    /** @see list */
    fun list(params: DomainListParams): DomainListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(bundleId: String, requestOptions: RequestOptions): DomainListPage =
        list(bundleId, DomainListParams.none(), requestOptions)

    /**
     * Delete a Bundle Domain. Requests that it allowed or blocked are then decided by what else
     * covers them.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaDomainReadOnlyException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
     */
    fun delete(domainId: String, params: DomainDeleteParams): BetaClaudeTagDeletedBundleDomain =
        delete(domainId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        domainId: String,
        params: DomainDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagDeletedBundleDomain =
        delete(params.toBuilder().domainId(domainId).build(), requestOptions)

    /** @see delete */
    fun delete(params: DomainDeleteParams): BetaClaudeTagDeletedBundleDomain =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: DomainDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagDeletedBundleDomain

    /** A view of [DomainService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): DomainService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/domains`, but is otherwise the same as
         * [DomainService.create].
         */
        @MustBeClosed
        fun create(
            bundleId: String,
            params: DomainCreateParams,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            create(bundleId, params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            bundleId: String,
            params: DomainCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            create(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see create */
        @MustBeClosed
        fun create(params: DomainCreateParams): HttpResponseFor<BetaClaudeTagBundleDomain> =
            create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: DomainCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}`, but is otherwise
         * the same as [DomainService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            domainId: String,
            params: DomainRetrieveParams,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            retrieve(domainId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            domainId: String,
            params: DomainRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            retrieve(params.toBuilder().domainId(domainId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: DomainRetrieveParams): HttpResponseFor<BetaClaudeTagBundleDomain> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: DomainRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain>

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}`, but is otherwise
         * the same as [DomainService.update].
         */
        @MustBeClosed
        fun update(
            domainId: String,
            params: DomainUpdateParams,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            update(domainId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            domainId: String,
            params: DomainUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain> =
            update(params.toBuilder().domainId(domainId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(params: DomainUpdateParams): HttpResponseFor<BetaClaudeTagBundleDomain> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: DomainUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundleDomain>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/domains`, but is otherwise the same as
         * [DomainService.list].
         */
        @MustBeClosed
        fun list(bundleId: String): HttpResponseFor<DomainListPage> =
            list(bundleId, DomainListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            bundleId: String,
            params: DomainListParams = DomainListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DomainListPage> =
            list(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            bundleId: String,
            params: DomainListParams = DomainListParams.none(),
        ): HttpResponseFor<DomainListPage> = list(bundleId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: DomainListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<DomainListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: DomainListParams): HttpResponseFor<DomainListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            bundleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DomainListPage> = list(bundleId, DomainListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}`, but is otherwise
         * the same as [DomainService.delete].
         */
        @MustBeClosed
        fun delete(
            domainId: String,
            params: DomainDeleteParams,
        ): HttpResponseFor<BetaClaudeTagDeletedBundleDomain> =
            delete(domainId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            domainId: String,
            params: DomainDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagDeletedBundleDomain> =
            delete(params.toBuilder().domainId(domainId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(params: DomainDeleteParams): HttpResponseFor<BetaClaudeTagDeletedBundleDomain> =
            delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: DomainDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagDeletedBundleDomain>
    }
}
