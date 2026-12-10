package com.anthropic.services.async.beta.organization.apps

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaProjectTagKey
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPageAsync
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import com.anthropic.services.async.beta.organization.apps.projecttagkeys.ValueServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ProjectTagKeyServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProjectTagKeyServiceAsync

    fun values(): ValueServiceAsync

    /**
     * Retrieve a tag key, archived or not.
     *
     * **Accepted credentials:** an organization-level Admin API key with the `read:project_tags`
     * scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-project-tags-2026-10-09`. The
     * SDKs and the `ant` CLI send it for you. A request without it, or from an organization that
     * doesn't have access to project tags, returns `404`. The Admin API for project tags is in beta
     * for eligible Claude Enterprise organizations. See
     * [Before you begin](/docs/en/manage-claude/project-tags#before-you-begin).
     *
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun retrieve(projectTagKeyId: String): CompletableFuture<BetaProjectTagKey> =
        retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        projectTagKeyId: String,
        params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTagKey> =
        retrieve(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        projectTagKeyId: String,
        params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
    ): CompletableFuture<BetaProjectTagKey> =
        retrieve(projectTagKeyId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ProjectTagKeyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTagKey>

    /** @see retrieve */
    fun retrieve(params: ProjectTagKeyRetrieveParams): CompletableFuture<BetaProjectTagKey> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        projectTagKeyId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaProjectTagKey> =
        retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none(), requestOptions)

    /**
     * List the organization's tag keys, newest first.
     *
     * **Accepted credentials:** an organization-level Admin API key with the `read:project_tags`
     * scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-project-tags-2026-10-09`. The
     * SDKs and the `ant` CLI send it for you. A request without it, or from an organization that
     * doesn't have access to project tags, returns `404`. The Admin API for project tags is in beta
     * for eligible Claude Enterprise organizations. See
     * [Before you begin](/docs/en/manage-claude/project-tags#before-you-begin).
     *
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun list(): CompletableFuture<ProjectTagKeyListPageAsync> = list(ProjectTagKeyListParams.none())

    /** @see list */
    fun list(
        params: ProjectTagKeyListParams = ProjectTagKeyListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ProjectTagKeyListPageAsync>

    /** @see list */
    fun list(
        params: ProjectTagKeyListParams = ProjectTagKeyListParams.none()
    ): CompletableFuture<ProjectTagKeyListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<ProjectTagKeyListPageAsync> =
        list(ProjectTagKeyListParams.none(), requestOptions)

    /**
     * A view of [ProjectTagKeyServiceAsync] that provides access to raw HTTP responses for each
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
        ): ProjectTagKeyServiceAsync.WithRawResponse

        fun values(): ValueServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/apps/project_tag_keys/{project_tag_key_id}`, but is otherwise the same
         * as [ProjectTagKeyServiceAsync.retrieve].
         */
        fun retrieve(
            projectTagKeyId: String
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            projectTagKeyId: String,
            params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieve(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            projectTagKeyId: String,
            params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieve(projectTagKeyId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>>

        /** @see retrieve */
        fun retrieve(
            params: ProjectTagKeyRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            projectTagKeyId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/apps/project_tag_keys`, but is
         * otherwise the same as [ProjectTagKeyServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<ProjectTagKeyListPageAsync>> =
            list(ProjectTagKeyListParams.none())

        /** @see list */
        fun list(
            params: ProjectTagKeyListParams = ProjectTagKeyListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ProjectTagKeyListPageAsync>>

        /** @see list */
        fun list(
            params: ProjectTagKeyListParams = ProjectTagKeyListParams.none()
        ): CompletableFuture<HttpResponseFor<ProjectTagKeyListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<ProjectTagKeyListPageAsync>> =
            list(ProjectTagKeyListParams.none(), requestOptions)
    }
}
