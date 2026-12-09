package com.anthropic.services.async.beta.organization.apps.projects

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.apps.projects.tags.BetaProjectTags
import com.anthropic.models.beta.organization.apps.projects.tags.TagRetrieveParams
import com.anthropic.models.beta.organization.apps.projects.tags.TagUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface TagServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagServiceAsync

    /**
     * Retrieve a project's tags.
     *
     * Not every project can have tags. See
     * [Which projects can have tags](/docs/en/manage-claude/project-tags#which-projects-can-have-tags).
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
    fun retrieve(claudeProjectId: String): CompletableFuture<BetaProjectTags> =
        retrieve(claudeProjectId, TagRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        claudeProjectId: String,
        params: TagRetrieveParams = TagRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTags> =
        retrieve(params.toBuilder().claudeProjectId(claudeProjectId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        claudeProjectId: String,
        params: TagRetrieveParams = TagRetrieveParams.none(),
    ): CompletableFuture<BetaProjectTags> = retrieve(claudeProjectId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: TagRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTags>

    /** @see retrieve */
    fun retrieve(params: TagRetrieveParams): CompletableFuture<BetaProjectTags> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        claudeProjectId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaProjectTags> =
        retrieve(claudeProjectId, TagRetrieveParams.none(), requestOptions)

    /**
     * Set or remove a project's tags, merging the changes into the tags it has. Values for keys you
     * don't name are kept.
     *
     * Not every project can have tags. See
     * [Which projects can have tags](/docs/en/manage-claude/project-tags#which-projects-can-have-tags).
     *
     * A tag set with an upgraded project's classic ID stays on the classic project and doesn't
     * reach the upgraded project.
     *
     * On the project that the request names, all of the changes apply, or none do. A project can
     * have values for at most 16 tag keys, archived keys included. The limit applies to the result,
     * so one request can remove a tag and add another.
     *
     * **Accepted credentials:** an organization-level Admin API key with the `write:project_tags`
     * scope.
     *
     * Every request must include the beta header `anthropic-beta: ce-project-tags-2026-10-09`. The
     * SDKs and the `ant` CLI send it for you. A request without it, or from an organization that
     * doesn't have access to project tags, returns `404`. The Admin API for project tags is in beta
     * for eligible Claude Enterprise organizations. See
     * [Before you begin](/docs/en/manage-claude/project-tags#before-you-begin).
     *
     * A write that returns `503` may have applied. Retrying it is safe.
     *
     * @throws com.anthropic.models.beta.organization.BetaInvalidTagValueException
     * @throws
     *   com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyArchivedException
     * @throws
     *   com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueArchivedException
     * @throws
     *   com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagValueNotOnListException
     * @throws
     *   com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyUnlistedTagValuesException
     * @throws com.anthropic.models.beta.organization.apps.projecttagkeys.BetaUnknownTagKeyException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun update(
        claudeProjectId: String,
        params: TagUpdateParams,
    ): CompletableFuture<BetaProjectTags> = update(claudeProjectId, params, RequestOptions.none())

    /** @see update */
    fun update(
        claudeProjectId: String,
        params: TagUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTags> =
        update(params.toBuilder().claudeProjectId(claudeProjectId).build(), requestOptions)

    /** @see update */
    fun update(params: TagUpdateParams): CompletableFuture<BetaProjectTags> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        params: TagUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTags>

    /** A view of [TagServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/apps/projects/{claude_project_id}/tags`, but is otherwise the same as
         * [TagServiceAsync.retrieve].
         */
        fun retrieve(claudeProjectId: String): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            retrieve(claudeProjectId, TagRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            claudeProjectId: String,
            params: TagRetrieveParams = TagRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            retrieve(params.toBuilder().claudeProjectId(claudeProjectId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            claudeProjectId: String,
            params: TagRetrieveParams = TagRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            retrieve(claudeProjectId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: TagRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>>

        /** @see retrieve */
        fun retrieve(
            params: TagRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            claudeProjectId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            retrieve(claudeProjectId, TagRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/apps/projects/{claude_project_id}/tags`, but is otherwise the same as
         * [TagServiceAsync.update].
         */
        fun update(
            claudeProjectId: String,
            params: TagUpdateParams,
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            update(claudeProjectId, params, RequestOptions.none())

        /** @see update */
        fun update(
            claudeProjectId: String,
            params: TagUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            update(params.toBuilder().claudeProjectId(claudeProjectId).build(), requestOptions)

        /** @see update */
        fun update(params: TagUpdateParams): CompletableFuture<HttpResponseFor<BetaProjectTags>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            params: TagUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTags>>
    }
}
