package com.anthropic.services.async.beta.organization.apps.projecttagkeys

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.BetaProjectTagValue
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueCreateParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueListPageAsync
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface ValueServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): ValueServiceAsync

    /**
     * Add a value to a tag key's list. A value that's already on the list is returned unchanged. If
     * it's archived, it stays archived, so check `archived_at` in the response.
     *
     * If the key's `allow_any_value` is `true`, the request returns a `400` with error code
     * `tag_key_not_list`. If the key is archived, it returns a `400` with error code
     * `tag_key_archived`.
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
     * @throws com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyNotListException
     * @throws
     *   com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTooManyListedTagValuesException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun create(
        projectTagKeyId: String,
        params: ValueCreateParams,
    ): CompletableFuture<BetaProjectTagValue> =
        create(projectTagKeyId, params, RequestOptions.none())

    /** @see create */
    fun create(
        projectTagKeyId: String,
        params: ValueCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTagValue> =
        create(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

    /** @see create */
    fun create(params: ValueCreateParams): CompletableFuture<BetaProjectTagValue> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: ValueCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaProjectTagValue>

    /**
     * List the values on a tag key's list, ordered by their lower-case form.
     *
     * If the key's `allow_any_value` is `true`, the request returns a `400` with error code
     * `tag_key_not_list`, even if the key still has a list from before it was switched to allow any
     * value.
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
     * @throws com.anthropic.models.beta.organization.apps.projecttagkeys.BetaTagKeyNotListException
     * @throws com.anthropic.models.SandboxEgressRestrictedException
     */
    fun list(projectTagKeyId: String): CompletableFuture<ValueListPageAsync> =
        list(projectTagKeyId, ValueListParams.none())

    /** @see list */
    fun list(
        projectTagKeyId: String,
        params: ValueListParams = ValueListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ValueListPageAsync> =
        list(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

    /** @see list */
    fun list(
        projectTagKeyId: String,
        params: ValueListParams = ValueListParams.none(),
    ): CompletableFuture<ValueListPageAsync> = list(projectTagKeyId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: ValueListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<ValueListPageAsync>

    /** @see list */
    fun list(params: ValueListParams): CompletableFuture<ValueListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        projectTagKeyId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<ValueListPageAsync> =
        list(projectTagKeyId, ValueListParams.none(), requestOptions)

    /** A view of [ValueServiceAsync] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ValueServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post
         * /v1/organizations/apps/project_tag_keys/{project_tag_key_id}/values`, but is otherwise
         * the same as [ValueServiceAsync.create].
         */
        fun create(
            projectTagKeyId: String,
            params: ValueCreateParams,
        ): CompletableFuture<HttpResponseFor<BetaProjectTagValue>> =
            create(projectTagKeyId, params, RequestOptions.none())

        /** @see create */
        fun create(
            projectTagKeyId: String,
            params: ValueCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTagValue>> =
            create(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

        /** @see create */
        fun create(
            params: ValueCreateParams
        ): CompletableFuture<HttpResponseFor<BetaProjectTagValue>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: ValueCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaProjectTagValue>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/organizations/apps/project_tag_keys/{project_tag_key_id}/values`, but is otherwise
         * the same as [ValueServiceAsync.list].
         */
        fun list(projectTagKeyId: String): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            list(projectTagKeyId, ValueListParams.none())

        /** @see list */
        fun list(
            projectTagKeyId: String,
            params: ValueListParams = ValueListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            list(params.toBuilder().projectTagKeyId(projectTagKeyId).build(), requestOptions)

        /** @see list */
        fun list(
            projectTagKeyId: String,
            params: ValueListParams = ValueListParams.none(),
        ): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            list(projectTagKeyId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: ValueListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<ValueListPageAsync>>

        /** @see list */
        fun list(params: ValueListParams): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            projectTagKeyId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            list(projectTagKeyId, ValueListParams.none(), requestOptions)
    }
}
