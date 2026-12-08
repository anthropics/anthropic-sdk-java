package com.anthropic.services.blocking.beta.organization.claudetag.bundles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.BetaClaudeTagBundlePlugins
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.plugins.PluginUpdateParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface PluginService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PluginService

    /**
     * Get the identifiers of the Plugins a Bundle holds.
     *
     * @throws com.anthropic.models.beta.organization.claudetag.BetaApiKeyScopeMissingException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaClaudeTagWritesNotEnabledException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaComplianceConfigurationRestrictedException
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaOrganizationLevelScopedApiKeyRequiredException
     */
    fun retrieve(bundleId: String): BetaClaudeTagBundlePlugins =
        retrieve(bundleId, PluginRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: PluginRetrieveParams = PluginRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundlePlugins =
        retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        bundleId: String,
        params: PluginRetrieveParams = PluginRetrieveParams.none(),
    ): BetaClaudeTagBundlePlugins = retrieve(bundleId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PluginRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundlePlugins

    /** @see retrieve */
    fun retrieve(params: PluginRetrieveParams): BetaClaudeTagBundlePlugins =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(bundleId: String, requestOptions: RequestOptions): BetaClaudeTagBundlePlugins =
        retrieve(bundleId, PluginRetrieveParams.none(), requestOptions)

    /**
     * Replace the Plugins a Bundle holds. `plugin_ids` replaces the whole list, null or an empty
     * list clears it, and leaving it out changes nothing. Each Plugin the update adds must be
     * available to the organization; one the Bundle already holds can always be kept. The later of
     * two updates wins. Some Bundles are managed in claude.ai, and an update of one returns 400.
     *
     * @throws
     *   com.anthropic.models.beta.organization.claudetag.BetaBundleAttachmentNotSupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaBundleOnCallException
     * @throws com.anthropic.models.beta.BetaCmekNotRuledOutException
     * @throws com.anthropic.models.beta.BetaCmekOperationUnsupportedException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaPluginLimitExceededException
     * @throws com.anthropic.models.beta.organization.claudetag.BetaPluginNotAvailableException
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
    fun update(bundleId: String): BetaClaudeTagBundlePlugins =
        update(bundleId, PluginUpdateParams.none())

    /** @see update */
    fun update(
        bundleId: String,
        params: PluginUpdateParams = PluginUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundlePlugins =
        update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

    /** @see update */
    fun update(
        bundleId: String,
        params: PluginUpdateParams = PluginUpdateParams.none(),
    ): BetaClaudeTagBundlePlugins = update(bundleId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PluginUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaClaudeTagBundlePlugins

    /** @see update */
    fun update(params: PluginUpdateParams): BetaClaudeTagBundlePlugins =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(bundleId: String, requestOptions: RequestOptions): BetaClaudeTagBundlePlugins =
        update(bundleId, PluginUpdateParams.none(), requestOptions)

    /** A view of [PluginService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): PluginService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/claude_tag/bundles/{bundle_id}/plugins`, but is otherwise the same as
         * [PluginService.retrieve].
         */
        @MustBeClosed
        fun retrieve(bundleId: String): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            retrieve(bundleId, PluginRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            params: PluginRetrieveParams = PluginRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            retrieve(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            params: PluginRetrieveParams = PluginRetrieveParams.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            retrieve(bundleId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: PluginRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: PluginRetrieveParams): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            bundleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            retrieve(bundleId, PluginRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/claude_tag/bundles/{bundle_id}/plugins`, but is otherwise the same as
         * [PluginService.update].
         */
        @MustBeClosed
        fun update(bundleId: String): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            update(bundleId, PluginUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            params: PluginUpdateParams = PluginUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            update(params.toBuilder().bundleId(bundleId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            params: PluginUpdateParams = PluginUpdateParams.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            update(bundleId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: PluginUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaClaudeTagBundlePlugins>

        /** @see update */
        @MustBeClosed
        fun update(params: PluginUpdateParams): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            bundleId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundlePlugins> =
            update(bundleId, PluginUpdateParams.none(), requestOptions)
    }
}
