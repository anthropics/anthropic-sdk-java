package com.anthropic.services.async.beta.organization.plugins

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.plugins.installationsettings.BetaDeletedPluginInstallationSetting
import com.anthropic.models.beta.organization.plugins.installationsettings.BetaPluginInstallationSetting
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingListPageAsync
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingListParams
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingRemoveParams
import com.anthropic.models.beta.organization.plugins.installationsettings.InstallationSettingUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface InstallationSettingServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): InstallationSettingServiceAsync

    /**
     * Set or change an organization-owned Plugin's installation setting for the whole organization
     * or for one RBAC Group.
     *
     * Writing the value a target already holds of its own changes nothing.
     *
     * A member-owned Plugin has shares instead of installation settings, so this path returns 404
     * for one.
     *
     * Send a Plugin's installation-setting writes one at a time. If several writes for the same
     * Plugin arrive at the same time, the server handles them one after another and can answer some
     * of them with `503` instead of applying them. That `503` carries `x-should-retry: true`, and
     * the write is safe to repeat: wait a second or two, then send it again.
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
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun update(
        target: String,
        params: InstallationSettingUpdateParams,
    ): CompletableFuture<BetaPluginInstallationSetting> =
        update(target, params, RequestOptions.none())

    /** @see update */
    fun update(
        target: String,
        params: InstallationSettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPluginInstallationSetting> =
        update(params.toBuilder().target(target).build(), requestOptions)

    /** @see update */
    fun update(
        params: InstallationSettingUpdateParams
    ): CompletableFuture<BetaPluginInstallationSetting> = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: InstallationSettingUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaPluginInstallationSetting>

    /**
     * List an organization-owned Plugin's installation settings, which say which members it is for,
     * most recently created first.
     *
     * The list holds the Plugin's own organization-wide setting (absent while the Plugin inherits
     * its marketplace's default) and each RBAC Group's own setting. A member-owned Plugin has
     * shares instead, so this path returns 404 for one.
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
    fun list(pluginId: String): CompletableFuture<InstallationSettingListPageAsync> =
        list(pluginId, InstallationSettingListParams.none())

    /** @see list */
    fun list(
        pluginId: String,
        params: InstallationSettingListParams = InstallationSettingListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InstallationSettingListPageAsync> =
        list(params.toBuilder().pluginId(pluginId).build(), requestOptions)

    /** @see list */
    fun list(
        pluginId: String,
        params: InstallationSettingListParams = InstallationSettingListParams.none(),
    ): CompletableFuture<InstallationSettingListPageAsync> =
        list(pluginId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: InstallationSettingListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<InstallationSettingListPageAsync>

    /** @see list */
    fun list(
        params: InstallationSettingListParams
    ): CompletableFuture<InstallationSettingListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(
        pluginId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<InstallationSettingListPageAsync> =
        list(pluginId, InstallationSettingListParams.none(), requestOptions)

    /**
     * Remove an organization-owned Plugin's own installation setting for the whole organization or
     * for one RBAC Group.
     *
     * Removing the `organization` target returns the Plugin to its marketplace's default
     * installation setting and leaves the groups' settings in place. Removing a group's setting
     * makes the group's members fall back to the Plugin's organization-wide setting or to the
     * settings of their other groups.
     *
     * A target that holds no setting of its own returns 404 (a Plugin that already inherits its
     * marketplace's default holds no `organization` setting), and so does a member-owned Plugin.
     *
     * A removal counts as one of the Plugin's installation-setting writes: send all of those writes
     * one at a time. If several arrive for the same Plugin at the same time, the server handles
     * them one after another and can answer some of them with `503` and `x-should-retry: true`
     * instead of applying them; wait a second or two and send the removal again. A `404` on the
     * repeat means the setting is already gone.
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
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun remove(
        target: String,
        params: InstallationSettingRemoveParams,
    ): CompletableFuture<BetaDeletedPluginInstallationSetting> =
        remove(target, params, RequestOptions.none())

    /** @see remove */
    fun remove(
        target: String,
        params: InstallationSettingRemoveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedPluginInstallationSetting> =
        remove(params.toBuilder().target(target).build(), requestOptions)

    /** @see remove */
    fun remove(
        params: InstallationSettingRemoveParams
    ): CompletableFuture<BetaDeletedPluginInstallationSetting> =
        remove(params, RequestOptions.none())

    /** @see remove */
    fun remove(
        params: InstallationSettingRemoveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaDeletedPluginInstallationSetting>

    /**
     * A view of [InstallationSettingServiceAsync] that provides access to raw HTTP responses for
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
        ): InstallationSettingServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/plugins/{plugin_id}/installation_settings/{target}`, but is otherwise
         * the same as [InstallationSettingServiceAsync.update].
         */
        fun update(
            target: String,
            params: InstallationSettingUpdateParams,
        ): CompletableFuture<HttpResponseFor<BetaPluginInstallationSetting>> =
            update(target, params, RequestOptions.none())

        /** @see update */
        fun update(
            target: String,
            params: InstallationSettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPluginInstallationSetting>> =
            update(params.toBuilder().target(target).build(), requestOptions)

        /** @see update */
        fun update(
            params: InstallationSettingUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaPluginInstallationSetting>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: InstallationSettingUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaPluginInstallationSetting>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/plugins/{plugin_id}/installation_settings`, but is otherwise the same
         * as [InstallationSettingServiceAsync.list].
         */
        fun list(
            pluginId: String
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>> =
            list(pluginId, InstallationSettingListParams.none())

        /** @see list */
        fun list(
            pluginId: String,
            params: InstallationSettingListParams = InstallationSettingListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>> =
            list(params.toBuilder().pluginId(pluginId).build(), requestOptions)

        /** @see list */
        fun list(
            pluginId: String,
            params: InstallationSettingListParams = InstallationSettingListParams.none(),
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>> =
            list(pluginId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: InstallationSettingListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>>

        /** @see list */
        fun list(
            params: InstallationSettingListParams
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            pluginId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<InstallationSettingListPageAsync>> =
            list(pluginId, InstallationSettingListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete
         * /v1/organizations/plugins/{plugin_id}/installation_settings/{target}`, but is otherwise
         * the same as [InstallationSettingServiceAsync.remove].
         */
        fun remove(
            target: String,
            params: InstallationSettingRemoveParams,
        ): CompletableFuture<HttpResponseFor<BetaDeletedPluginInstallationSetting>> =
            remove(target, params, RequestOptions.none())

        /** @see remove */
        fun remove(
            target: String,
            params: InstallationSettingRemoveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedPluginInstallationSetting>> =
            remove(params.toBuilder().target(target).build(), requestOptions)

        /** @see remove */
        fun remove(
            params: InstallationSettingRemoveParams
        ): CompletableFuture<HttpResponseFor<BetaDeletedPluginInstallationSetting>> =
            remove(params, RequestOptions.none())

        /** @see remove */
        fun remove(
            params: InstallationSettingRemoveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaDeletedPluginInstallationSetting>>
    }
}
