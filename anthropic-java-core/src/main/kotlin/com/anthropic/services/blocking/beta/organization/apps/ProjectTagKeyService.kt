package com.anthropic.services.blocking.beta.organization.apps

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaProjectTagKey
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPage
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import com.anthropic.services.blocking.beta.organization.apps.projecttagkeys.ValueService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface ProjectTagKeyService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProjectTagKeyService

    fun values(): ValueService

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
    fun retrieve(projectTagKeyId: String): BetaProjectTagKey =
        retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        projectTagKeyId: String,
        params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaProjectTagKey =
        retrieve(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        projectTagKeyId: String,
        params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
    ): BetaProjectTagKey = retrieve(projectTagKeyId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: ProjectTagKeyRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaProjectTagKey

    /** @see retrieve */
    fun retrieve(params: ProjectTagKeyRetrieveParams): BetaProjectTagKey =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(projectTagKeyId: String, requestOptions: RequestOptions): BetaProjectTagKey =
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
    fun list(): ProjectTagKeyListPage = list(ProjectTagKeyListParams.none())

    /** @see list */
    fun list(
        params: ProjectTagKeyListParams = ProjectTagKeyListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): ProjectTagKeyListPage

    /** @see list */
    fun list(
        params: ProjectTagKeyListParams = ProjectTagKeyListParams.none()
    ): ProjectTagKeyListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): ProjectTagKeyListPage =
        list(ProjectTagKeyListParams.none(), requestOptions)

    /**
     * A view of [ProjectTagKeyService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProjectTagKeyService.WithRawResponse

        fun values(): ValueService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/apps/project_tag_keys/{project_tag_key_id}`, but is otherwise the same
         * as [ProjectTagKeyService.retrieve].
         */
        @MustBeClosed
        fun retrieve(projectTagKeyId: String): HttpResponseFor<BetaProjectTagKey> =
            retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            projectTagKeyId: String,
            params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaProjectTagKey> =
            retrieve(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            projectTagKeyId: String,
            params: ProjectTagKeyRetrieveParams = ProjectTagKeyRetrieveParams.none(),
        ): HttpResponseFor<BetaProjectTagKey> =
            retrieve(projectTagKeyId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaProjectTagKey>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(params: ProjectTagKeyRetrieveParams): HttpResponseFor<BetaProjectTagKey> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            projectTagKeyId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaProjectTagKey> =
            retrieve(projectTagKeyId, ProjectTagKeyRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/organizations/apps/project_tag_keys`, but is
         * otherwise the same as [ProjectTagKeyService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<ProjectTagKeyListPage> = list(ProjectTagKeyListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: ProjectTagKeyListParams = ProjectTagKeyListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<ProjectTagKeyListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: ProjectTagKeyListParams = ProjectTagKeyListParams.none()
        ): HttpResponseFor<ProjectTagKeyListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<ProjectTagKeyListPage> =
            list(ProjectTagKeyListParams.none(), requestOptions)
    }
}
