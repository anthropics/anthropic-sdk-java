package com.anthropic.services.async.beta.organization.academy

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPageAsync
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface EnrollmentServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EnrollmentServiceAsync

    /**
     * List the Academy Enrollments of the organization's members. Each one shows a member's
     * progress in one Claude Academy course.
     *
     * The list includes only current members' enrollments that count toward the organization. An
     * enrollment usually counts toward the organization that the member was signed in to when they
     * enrolled. An enrollment can leave the list without notice, such as when a member leaves the
     * organization or deletes their Claude Academy data.
     *
     * **Accepted credentials:** an Admin API key with the `read:academy` scope.
     *
     * This endpoint is available to Claude Enterprise organizations only. It is not available to
     * Claude Platform (Claude Console) organizations, or to organizations with HIPAA readiness
     * enabled.
     */
    fun list(): CompletableFuture<EnrollmentListPageAsync> = list(EnrollmentListParams.none())

    /** @see list */
    fun list(
        params: EnrollmentListParams = EnrollmentListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<EnrollmentListPageAsync>

    /** @see list */
    fun list(
        params: EnrollmentListParams = EnrollmentListParams.none()
    ): CompletableFuture<EnrollmentListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<EnrollmentListPageAsync> =
        list(EnrollmentListParams.none(), requestOptions)

    /**
     * A view of [EnrollmentServiceAsync] that provides access to raw HTTP responses for each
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
        ): EnrollmentServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/academy/enrollments`, but is
         * otherwise the same as [EnrollmentServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<EnrollmentListPageAsync>> =
            list(EnrollmentListParams.none())

        /** @see list */
        fun list(
            params: EnrollmentListParams = EnrollmentListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<EnrollmentListPageAsync>>

        /** @see list */
        fun list(
            params: EnrollmentListParams = EnrollmentListParams.none()
        ): CompletableFuture<HttpResponseFor<EnrollmentListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<EnrollmentListPageAsync>> =
            list(EnrollmentListParams.none(), requestOptions)
    }
}
