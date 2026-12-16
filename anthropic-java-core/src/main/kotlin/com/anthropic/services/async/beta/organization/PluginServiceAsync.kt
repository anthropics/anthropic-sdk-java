package com.anthropic.services.async.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.plugins.BetaDeletedPlugin
import com.anthropic.models.beta.organization.plugins.BetaPlugin
import com.anthropic.models.beta.organization.plugins.PluginCreateParams
import com.anthropic.models.beta.organization.plugins.PluginDeleteParams
import com.anthropic.models.beta.organization.plugins.PluginListPageAsync
import com.anthropic.models.beta.organization.plugins.PluginListParams
import com.anthropic.models.beta.organization.plugins.PluginRetrieveParams
import com.anthropic.models.beta.organization.plugins.PluginUpdateParams
import com.anthropic.services.async.beta.organization.plugins.InstallationSettingServiceAsync
import com.anthropic.services.async.beta.organization.plugins.ShareServiceAsync
import com.anthropic.services.async.beta.organization.plugins.VersionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface PluginServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): PluginServiceAsync

    fun versions(): VersionServiceAsync

    fun installationSettings(): InstallationSettingServiceAsync

    fun shares(): ShareServiceAsync

    /**
     * Create an organization-owned Plugin and its first version by uploading the version's files.
     *
     * The upload is `multipart/form-data`: the version's files (`files`, each part sent as
     * `files[]`), with an optional `marketplace_id` and `release_notes`. The manifest's `name`
     * becomes the Plugin's `name`, and `display_name`, `description` and `manifest_version` come
     * from the manifest too.
     *
     * `name` may contain lowercase letters (from any alphabet), digits, and hyphens, up to 64
     * characters. Uppercase letters, spaces, underscores, and other punctuation are rejected.
     *
     * The `name` must be unique within the marketplace: a name already taken returns a 409 with
     * `error_code` `plugin_name_taken` and, when a Plugin holds it, that Plugin's ID in
     * `details.plugin_id`. A Plugin going into the organization's library marketplace is also
     * refused with a 409 when one of its skills has the name of an organization skill that this API
     * does not list: `error_code` `skill_name_taken`, with that name in `details.skill_name`;
     * rename the skill, or remove the organization skill in claude.ai. A 503 with `error_code`
     * `registration_pending` means the Plugin and its version were stored (their IDs are in
     * `details`) but are not yet usable in claude.ai: do not retry the create (the retry would
     * return `plugin_name_taken`); create a version on the stored Plugin instead, which completes
     * it.
     *
     * For a worked example, see
     * [Create a plugin](/docs/en/manage-claude/plugins-api#create-a-plugin) in the Plugins API
     * guide.
     *
     * **Accepted credentials:** an Admin API key with the `write:plugins` scope.
     *
     * **Rate limit:** 60 requests per minute per organization, shared by all Plugins API requests
     * that create, change, or delete something.
     *
     * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
     * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
     * organizations only. It is not available to Claude Platform (Claude Console) organizations, or
     * to organizations with HIPAA readiness enabled.
     *
     * @throws com.anthropic.models.CmekKeyDisabledException
     * @throws com.anthropic.models.CmekKeyNetworkBlockedException
     * @throws com.anthropic.models.UnsupportedCharsetException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws com.anthropic.models.organization.plugins.PluginNameTakenException
     * @throws com.anthropic.models.SkillNameTakenException
     * @throws com.anthropic.models.organization.plugins.RegistrationPendingException
     */
    fun create(params: PluginCreateParams): CompletableFuture<BetaPlugin> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: PluginCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPlugin>

    /**
     * Retrieve a Plugin by ID.
     *
     * **Accepted credentials:** an Admin API key with the `read:plugins` or `read:org_audit` scope,
     * or a Compliance Access Key with the `read:compliance_org_data` scope. That scope is accepted
     * only while the Compliance API is enabled.
     *
     * **Rate limit:** 300 requests per minute for the organization the key was created in (the
     * parent organization, if the key has no organization of its own), shared by all Plugins API
     * `GET` and validation requests.
     *
     * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
     * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
     * organizations only. It is not available to Claude Platform (Claude Console) organizations, or
     * to organizations with HIPAA readiness enabled.
     */
    fun retrieve(pluginId: String): CompletableFuture<BetaPlugin> =
        retrieve(pluginId, PluginRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        pluginId: String,
        params: PluginRetrieveParams = PluginRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPlugin> =
        retrieve(params.toBuilder().pluginId(pluginId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        pluginId: String,
        params: PluginRetrieveParams = PluginRetrieveParams.none(),
    ): CompletableFuture<BetaPlugin> = retrieve(pluginId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: PluginRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPlugin>

    /** @see retrieve */
    fun retrieve(params: PluginRetrieveParams): CompletableFuture<BetaPlugin> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(pluginId: String, requestOptions: RequestOptions): CompletableFuture<BetaPlugin> =
        retrieve(pluginId, PluginRetrieveParams.none(), requestOptions)

    /**
     * Change which stored version of an organization-owned Plugin is served to members, for example
     * to roll back to an earlier one. This pins the served version: later uploads through this API
     * are stored but no longer change what is served, and pinning cannot currently be undone, here
     * or in claude.ai.
     *
     * A version from claude.ai might still change what is served: see
     * [Versions and the served version](/docs/en/manage-claude/plugins-api#versions-and-the-served-version)
     * in the Plugins API guide.
     *
     * Pass the version as `served_version_id`: an earlier one to roll back, a later one to start
     * serving a version that was stored without being served, or the one already served to pin it
     * without changing what is served. No new version is created.
     *
     * When the organization has content scanning enabled, a version whose `content_scan.status` is
     * `processing` is refused with a 409 (`error_code` `scan_pending`; retry once the scan
     * finishes). A version whose `content_scan.status` is `errored`, or whose
     * `content_scan.assessment` is `fail` or `unknown`, is refused with a 400 (`error_code`
     * `scan_failed`); a `warn` is accepted. If the scan outcome cannot be read at that moment, the
     * request fails with a retryable 503 instead. When the Plugin is in the organization's library
     * marketplace, a version other than the one served is also refused with a 409 when it would add
     * a skill with the name of an organization skill that this API does not list: `error_code`
     * `skill_name_taken`, with that name in `details.skill_name`. A member-owned Plugin cannot be
     * updated here (403).
     *
     * This endpoint does not write installation settings; they are written at
     * `/v1/organizations/plugins/{plugin_id}/installation_settings/{target}`.
     *
     * **Accepted credentials:** an Admin API key with the `write:plugins` scope.
     *
     * **Rate limit:** 60 requests per minute per organization, shared by all Plugins API requests
     * that create, change, or delete something.
     *
     * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
     * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
     * organizations only. It is not available to Claude Platform (Claude Console) organizations, or
     * to organizations with HIPAA readiness enabled.
     *
     * @throws com.anthropic.models.CmekKeyDisabledException
     * @throws com.anthropic.models.CmekKeyNetworkBlockedException
     * @throws com.anthropic.models.organization.plugins.ScanFailedException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     * @throws com.anthropic.models.organization.plugins.ScanPendingException
     * @throws com.anthropic.models.SkillNameTakenException
     */
    fun update(pluginId: String, params: PluginUpdateParams): CompletableFuture<BetaPlugin> =
        update(pluginId, params, RequestOptions.none())

    /** @see update */
    fun update(
        pluginId: String,
        params: PluginUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPlugin> =
        update(params.toBuilder().pluginId(pluginId).build(), requestOptions)

    /** @see update */
    fun update(params: PluginUpdateParams): CompletableFuture<BetaPlugin> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: PluginUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPlugin>

    /**
     * List the Plugins created under the organization, newest first: those in the organization's
     * own plugin marketplaces and those in members' personal plugin marketplaces.
     *
     * Plugins in members' personal marketplaces are listed with the same detail as the
     * organization's own, and their files can be downloaded through the version archive endpoint.
     * Those downloads can be recorded on the Compliance API activity feed; the version archive
     * endpoint says when.
     *
     * **Accepted credentials:** an Admin API key with the `read:plugins` or `read:org_audit` scope,
     * or a Compliance Access Key with the `read:compliance_org_data` scope. That scope is accepted
     * only while the Compliance API is enabled.
     *
     * **Rate limit:** 300 requests per minute for the organization the key was created in (the
     * parent organization, if the key has no organization of its own), shared by all Plugins API
     * `GET` and validation requests.
     *
     * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
     * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
     * organizations only. It is not available to Claude Platform (Claude Console) organizations, or
     * to organizations with HIPAA readiness enabled.
     */
    fun list(): CompletableFuture<PluginListPageAsync> = list(PluginListParams.none())

    /** @see list */
    fun list(
        params: PluginListParams = PluginListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<PluginListPageAsync>

    /** @see list */
    fun list(
        params: PluginListParams = PluginListParams.none()
    ): CompletableFuture<PluginListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<PluginListPageAsync> =
        list(PluginListParams.none(), requestOptions)

    /**
     * Permanently delete a Plugin and every version it holds, exactly as when an administrator
     * deletes it in claude.ai. The Plugin may belong to the organization or to a member, including
     * a member who has since left the organization. Do not delete a Plugin only because your
     * pipeline did not create it: a member or an administrator might have added it in claude.ai.
     *
     * An organization-owned Plugin's installation settings go with it; a member-owned Plugin's
     * shares are withdrawn and its owner no longer has it.
     *
     * To take an organization-owned Plugin out of use reversibly, set its organization-wide
     * installation setting to `not_available` instead (and remove or change any group settings,
     * which override it for their members). Only a Plugin in a `manual` marketplace can be deleted
     * here; one synchronized from a repository is removed by removing it from the repository (400).
     *
     * **Accepted credentials:** an Admin API key with the `write:plugins` scope.
     *
     * **Rate limit:** 60 requests per minute per organization, shared by all Plugins API requests
     * that create, change, or delete something.
     *
     * The `anthropic-beta: ce-plugins-2026-09-01` header is accepted but not required. A request
     * without it must send `anthropic-version`. The Plugins API is available to Claude Enterprise
     * organizations only. It is not available to Claude Platform (Claude Console) organizations, or
     * to organizations with HIPAA readiness enabled.
     *
     * @throws com.anthropic.models.CmekKeyDisabledException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun delete(pluginId: String): CompletableFuture<BetaDeletedPlugin> =
        delete(pluginId, PluginDeleteParams.none())

    /** @see delete */
    fun delete(
        pluginId: String,
        params: PluginDeleteParams = PluginDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedPlugin> =
        delete(params.toBuilder().pluginId(pluginId).build(), requestOptions)

    /** @see delete */
    fun delete(
        pluginId: String,
        params: PluginDeleteParams = PluginDeleteParams.none(),
    ): CompletableFuture<BetaDeletedPlugin> = delete(pluginId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: PluginDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedPlugin>

    /** @see delete */
    fun delete(params: PluginDeleteParams): CompletableFuture<BetaDeletedPlugin> =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        pluginId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaDeletedPlugin> =
        delete(pluginId, PluginDeleteParams.none(), requestOptions)

    /**
     * A view of [PluginServiceAsync] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PluginServiceAsync.WithRawResponse

        fun versions(): VersionServiceAsync.WithRawResponse

        fun installationSettings(): InstallationSettingServiceAsync.WithRawResponse

        fun shares(): ShareServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/organizations/plugins`, but is otherwise the
         * same as [PluginServiceAsync.create].
         */
        fun create(params: PluginCreateParams): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: PluginCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>>

        /**
         * Returns a raw HTTP response for `get /v1/organizations/plugins/{plugin_id}`, but is
         * otherwise the same as [PluginServiceAsync.retrieve].
         */
        fun retrieve(pluginId: String): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            retrieve(pluginId, PluginRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            pluginId: String,
            params: PluginRetrieveParams = PluginRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            retrieve(params.toBuilder().pluginId(pluginId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            pluginId: String,
            params: PluginRetrieveParams = PluginRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            retrieve(pluginId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: PluginRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>>

        /** @see retrieve */
        fun retrieve(params: PluginRetrieveParams): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            pluginId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            retrieve(pluginId, PluginRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/organizations/plugins/{plugin_id}`, but is
         * otherwise the same as [PluginServiceAsync.update].
         */
        fun update(
            pluginId: String,
            params: PluginUpdateParams,
        ): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            update(pluginId, params, RequestOptions.none())

        /** @see update */
        fun update(
            pluginId: String,
            params: PluginUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            update(params.toBuilder().pluginId(pluginId).build(), requestOptions)

        /** @see update */
        fun update(params: PluginUpdateParams): CompletableFuture<HttpResponseFor<BetaPlugin>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: PluginUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPlugin>>

        /**
         * Returns a raw HTTP response for `get /v1/organizations/plugins`, but is otherwise the
         * same as [PluginServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<PluginListPageAsync>> =
            list(PluginListParams.none())

        /** @see list */
        fun list(
            params: PluginListParams = PluginListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<PluginListPageAsync>>

        /** @see list */
        fun list(
            params: PluginListParams = PluginListParams.none()
        ): CompletableFuture<HttpResponseFor<PluginListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<PluginListPageAsync>> =
            list(PluginListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/organizations/plugins/{plugin_id}`, but is
         * otherwise the same as [PluginServiceAsync.delete].
         */
        fun delete(pluginId: String): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>> =
            delete(pluginId, PluginDeleteParams.none())

        /** @see delete */
        fun delete(
            pluginId: String,
            params: PluginDeleteParams = PluginDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>> =
            delete(params.toBuilder().pluginId(pluginId).build(), requestOptions)

        /** @see delete */
        fun delete(
            pluginId: String,
            params: PluginDeleteParams = PluginDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>> =
            delete(pluginId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: PluginDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>>

        /** @see delete */
        fun delete(
            params: PluginDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            pluginId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaDeletedPlugin>> =
            delete(pluginId, PluginDeleteParams.none(), requestOptions)
    }
}
