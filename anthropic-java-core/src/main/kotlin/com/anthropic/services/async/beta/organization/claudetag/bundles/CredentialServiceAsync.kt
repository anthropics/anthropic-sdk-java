package com.anthropic.services.async.beta.organization.claudetag.bundles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.BetaClaudeTagBundleCredential
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.BetaClaudeTagDeletedBundleCredential
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialListPageAsync
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialListParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.credentials.CredentialUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface CredentialServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): CredentialServiceAsync

    /**
     * Add a credential to a Bundle. Sessions that use the Bundle can then reach the credential's
     * hosts and paths with any HTTP method. Claude Tag adds the credential to those requests. In an
     * Anthropic-hosted environment, this does not apply to Claude's fetch tool or to API requests
     * and Git operations on GitHub. The secret is not tried against the service, and no response
     * returns it. The request can be sent again after a timeout or a 5xx: it returns 409 if the
     * credential was stored.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.BetaCredentialAuthRequiredException
     * @throws com.anthropic.models.beta.BetaCredentialHostNotAllowedException
     * @throws com.anthropic.models.beta.BetaCredentialHostRestrictedException
     * @throws com.anthropic.models.beta.BetaCredentialLimitExceededException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     * @throws com.anthropic.models.beta.BetaCredentialAlreadyExistsException
     * @throws com.anthropic.models.beta.BetaCredentialHostInUseException
     */
    fun create(
        bundleId: String,
        params: CredentialCreateParams,
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        create(bundleId, params, RequestOptions.none())

    /** @see create */
    fun create(
        bundleId: String,
        params: CredentialCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        create(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see create */
    fun create(params: CredentialCreateParams): CompletableFuture<BetaClaudeTagBundleCredential> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: CredentialCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential>

    /**
     * Get one credential of a Bundle. No secret is returned.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun retrieve(
        credentialId: String,
        params: CredentialRetrieveParams,
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        retrieve(credentialId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        credentialId: String,
        params: CredentialRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        retrieve(params.toBuilder().credentialId(credentialId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: CredentialRetrieveParams
    ): CompletableFuture<BetaClaudeTagBundleCredential> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: CredentialRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential>

    /**
     * Change a credential of a Bundle. It keeps its identifier. If any field is refused, no field
     * is stored. A field left out is unchanged. You must include the secret if the update lets the
     * credential match requests that it did not match before or changes a setting in `auth`. A
     * credential whose `read_only` is true is changed in claude.ai.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.BetaCredentialAuthRequiredException
     * @throws com.anthropic.models.beta.BetaCredentialHostNotAllowedException
     * @throws com.anthropic.models.beta.BetaCredentialHostRestrictedException
     * @throws com.anthropic.models.beta.BetaCredentialLimitExceededException
     * @throws com.anthropic.models.beta.BetaCredentialReadOnlyException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws com.anthropic.models.beta.BetaRemoteSessionsNotEnabledException
     * @throws com.anthropic.models.beta.BetaCredentialAlreadyExistsException
     * @throws com.anthropic.models.beta.BetaCredentialHostInUseException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
     */
    fun update(
        credentialId: String,
        params: CredentialUpdateParams,
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        update(credentialId, params, RequestOptions.none())

    /** @see update */
    fun update(
        credentialId: String,
        params: CredentialUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential> =
        update(params.toBuilder().credentialId(credentialId).build(), requestOptions)

    /** @see update */
    fun update(params: CredentialUpdateParams): CompletableFuture<BetaClaudeTagBundleCredential> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: CredentialUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagBundleCredential>

    /**
     * List the credentials a Bundle holds, newest first by `created_at`. No secret is returned.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun list(bundleId: String): CompletableFuture<CredentialListPageAsync> =
        list(bundleId, CredentialListParams.none())

    /** @see list */
    fun list(
        bundleId: String,
        params: CredentialListParams = CredentialListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CredentialListPageAsync> =
        list(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see list */
    fun list(
        bundleId: String,
        params: CredentialListParams = CredentialListParams.none(),
    ): CompletableFuture<CredentialListPageAsync> = list(bundleId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: CredentialListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<CredentialListPageAsync>

    /** @see list */
    fun list(params: CredentialListParams): CompletableFuture<CredentialListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        bundleId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<CredentialListPageAsync> =
        list(bundleId, CredentialListParams.none(), requestOptions)

    /**
     * Delete a credential and the access to hosts that it gave. Claude Tag stops sending it within
     * about a minute. This does not revoke the secret at the service. You cannot undo a deletion.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCredentialReadOnlyException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagCredentialsNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaSlackChannelSetUpSettingsConflictException
     */
    fun delete(
        credentialId: String,
        params: CredentialDeleteParams,
    ): CompletableFuture<BetaClaudeTagDeletedBundleCredential> =
        delete(credentialId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        credentialId: String,
        params: CredentialDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagDeletedBundleCredential> =
        delete(params.toBuilder().credentialId(credentialId).build(), requestOptions)

    /** @see delete */
    fun delete(
        params: CredentialDeleteParams
    ): CompletableFuture<BetaClaudeTagDeletedBundleCredential> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: CredentialDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaClaudeTagDeletedBundleCredential>

    /**
     * A view of [CredentialServiceAsync] that provides access to raw HTTP responses for each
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
        ): CredentialServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/credentials`, but is otherwise the same
         * as [CredentialServiceAsync.create].
         */
        fun create(
            bundleId: String,
            params: CredentialCreateParams,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            create(bundleId, params, RequestOptions.none())

        /** @see create */
        fun create(
            bundleId: String,
            params: CredentialCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            create(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see create */
        fun create(
            params: CredentialCreateParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: CredentialCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/credentials/{credential_id}`, but is
         * otherwise the same as [CredentialServiceAsync.retrieve].
         */
        fun retrieve(
            credentialId: String,
            params: CredentialRetrieveParams,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            retrieve(credentialId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            credentialId: String,
            params: CredentialRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            retrieve(params.toBuilder().credentialId(credentialId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: CredentialRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: CredentialRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>>

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/credentials/{credential_id}`, but is
         * otherwise the same as [CredentialServiceAsync.update].
         */
        fun update(
            credentialId: String,
            params: CredentialUpdateParams,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            update(credentialId, params, RequestOptions.none())

        /** @see update */
        fun update(
            credentialId: String,
            params: CredentialUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            update(params.toBuilder().credentialId(credentialId).build(), requestOptions)

        /** @see update */
        fun update(
            params: CredentialUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: CredentialUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundleCredential>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/credentials`, but is otherwise the same
         * as [CredentialServiceAsync.list].
         */
        fun list(bundleId: String): CompletableFuture<HttpResponseFor<CredentialListPageAsync>> =
            list(bundleId, CredentialListParams.none())

        /** @see list */
        fun list(
            bundleId: String,
            params: CredentialListParams = CredentialListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CredentialListPageAsync>> =
            list(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see list */
        fun list(
            bundleId: String,
            params: CredentialListParams = CredentialListParams.none(),
        ): CompletableFuture<HttpResponseFor<CredentialListPageAsync>> =
            list(bundleId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: CredentialListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<CredentialListPageAsync>>

        /** @see list */
        fun list(
            params: CredentialListParams
        ): CompletableFuture<HttpResponseFor<CredentialListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            bundleId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<CredentialListPageAsync>> =
            list(bundleId, CredentialListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/organizations/claude_tag/bundles/{bundle_id}/credentials/{credential_id}`, but is
         * otherwise the same as [CredentialServiceAsync.delete].
         */
        fun delete(
            credentialId: String,
            params: CredentialDeleteParams,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagDeletedBundleCredential>> =
            delete(credentialId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            credentialId: String,
            params: CredentialDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagDeletedBundleCredential>> =
            delete(params.toBuilder().credentialId(credentialId).build(), requestOptions)

        /** @see delete */
        fun delete(
            params: CredentialDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagDeletedBundleCredential>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: CredentialDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagDeletedBundleCredential>>
    }
}
