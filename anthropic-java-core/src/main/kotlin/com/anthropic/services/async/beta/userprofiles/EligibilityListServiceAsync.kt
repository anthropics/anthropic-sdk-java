package com.anthropic.services.async.beta.userprofiles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityList
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListDownloadParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListPageAsync
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface EligibilityListServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EligibilityListServiceAsync

    /**
     * Read one version of an eligibility list. Only platforms that Anthropic has approved for this
     * can call it.
     *
     * @throws
     *   com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListNotFoundException
     * @throws com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableException
     */
    fun retrieve(eligibilityListId: String): CompletableFuture<BetaEligibilityList> =
        retrieve(eligibilityListId, EligibilityListRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        eligibilityListId: String,
        params: EligibilityListRetrieveParams = EligibilityListRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaEligibilityList> =
        retrieve(params.toBuilder().eligibilityListId(eligibilityListId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        eligibilityListId: String,
        params: EligibilityListRetrieveParams = EligibilityListRetrieveParams.none(),
    ): CompletableFuture<BetaEligibilityList> =
        retrieve(eligibilityListId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: EligibilityListRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaEligibilityList>

    /** @see retrieve */
    fun retrieve(params: EligibilityListRetrieveParams): CompletableFuture<BetaEligibilityList> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        eligibilityListId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaEligibilityList> =
        retrieve(eligibilityListId, EligibilityListRetrieveParams.none(), requestOptions)

    /**
     * List the versions of the eligibility list that `policy` names, newest first. To learn whether
     * the newest version has changed from the one you hold, send `limit=1` and compare the `id`.
     * Only platforms that Anthropic has approved for this can call it.
     *
     * @throws com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableException
     */
    fun list(params: EligibilityListListParams): CompletableFuture<EligibilityListListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: EligibilityListListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EligibilityListListPageAsync>

    /**
     * Download the file of one version of an eligibility list. Compare the copy's length and
     * SHA-256 with the version's `file.size_bytes` and `file.sha256`, and download again if either
     * differs. Only platforms that Anthropic has approved for this can call it.
     *
     * @throws
     *   com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListFileRetiredException
     * @throws
     *   com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityListNotFoundException
     * @throws com.anthropic.models.beta.organization.BetaAuthorizationCheckUnavailableException
     */
    fun download(eligibilityListId: String): CompletableFuture<HttpResponse> =
        download(eligibilityListId, EligibilityListDownloadParams.none())

    /** @see download */
    fun download(
        eligibilityListId: String,
        params: EligibilityListDownloadParams = EligibilityListDownloadParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse> =
        download(params.toBuilder().eligibilityListId(eligibilityListId).build(), requestOptions)

    /** @see download */
    fun download(
        eligibilityListId: String,
        params: EligibilityListDownloadParams = EligibilityListDownloadParams.none(),
    ): CompletableFuture<HttpResponse> = download(eligibilityListId, params, RequestOptions.none())

    /** @see download */
    fun download(
        params: EligibilityListDownloadParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<HttpResponse>

    /** @see download */
    fun download(params: EligibilityListDownloadParams): CompletableFuture<HttpResponse> =
        download(params, RequestOptions.none())

    /** @see download */
    fun download(
        eligibilityListId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        download(eligibilityListId, EligibilityListDownloadParams.none(), requestOptions)

    /**
     * A view of [EligibilityListServiceAsync] that provides access to raw HTTP responses for each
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
        ): EligibilityListServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/user_profiles/eligibility_lists/{eligibility_list_id}`, but is otherwise the same as
         * [EligibilityListServiceAsync.retrieve].
         */
        fun retrieve(
            eligibilityListId: String
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> =
            retrieve(eligibilityListId, EligibilityListRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            eligibilityListId: String,
            params: EligibilityListRetrieveParams = EligibilityListRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> =
            retrieve(
                params.toBuilder().eligibilityListId(eligibilityListId).build(),
                requestOptions,
            )

        /** @see retrieve */
        fun retrieve(
            eligibilityListId: String,
            params: EligibilityListRetrieveParams = EligibilityListRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> =
            retrieve(eligibilityListId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: EligibilityListRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>>

        /** @see retrieve */
        fun retrieve(
            params: EligibilityListRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            eligibilityListId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> =
            retrieve(eligibilityListId, EligibilityListRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/user_profiles/eligibility_lists`, but is
         * otherwise the same as [EligibilityListServiceAsync.list].
         */
        fun list(
            params: EligibilityListListParams
        ): CompletableFuture<HttpResponseFor<EligibilityListListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: EligibilityListListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EligibilityListListPageAsync>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/user_profiles/eligibility_lists/{eligibility_list_id}/content`, but is otherwise the
         * same as [EligibilityListServiceAsync.download].
         */
        fun download(eligibilityListId: String): CompletableFuture<HttpResponse> =
            download(eligibilityListId, EligibilityListDownloadParams.none())

        /** @see download */
        fun download(
            eligibilityListId: String,
            params: EligibilityListDownloadParams = EligibilityListDownloadParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse> =
            download(
                params.toBuilder().eligibilityListId(eligibilityListId).build(),
                requestOptions,
            )

        /** @see download */
        fun download(
            eligibilityListId: String,
            params: EligibilityListDownloadParams = EligibilityListDownloadParams.none(),
        ): CompletableFuture<HttpResponse> =
            download(eligibilityListId, params, RequestOptions.none())

        /** @see download */
        fun download(
            params: EligibilityListDownloadParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponse>

        /** @see download */
        fun download(params: EligibilityListDownloadParams): CompletableFuture<HttpResponse> =
            download(params, RequestOptions.none())

        /** @see download */
        fun download(
            eligibilityListId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> =
            download(eligibilityListId, EligibilityListDownloadParams.none(), requestOptions)
    }
}
