package com.anthropic.services.blocking.beta.organization.academy

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPage
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface EnrollmentService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): EnrollmentService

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
    fun list(): EnrollmentListPage = list(EnrollmentListParams.none())

    /** @see list */
    fun list(
        params: EnrollmentListParams = EnrollmentListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): EnrollmentListPage

    /** @see list */
    fun list(params: EnrollmentListParams = EnrollmentListParams.none()): EnrollmentListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): EnrollmentListPage =
        list(EnrollmentListParams.none(), requestOptions)

    /** A view of [EnrollmentService] that provides access to raw HTTP responses for each method. */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EnrollmentService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/organizations/academy/enrollments`, but is
         * otherwise the same as [EnrollmentService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<EnrollmentListPage> = list(EnrollmentListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: EnrollmentListParams = EnrollmentListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<EnrollmentListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: EnrollmentListParams = EnrollmentListParams.none()
        ): HttpResponseFor<EnrollmentListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<EnrollmentListPage> =
            list(EnrollmentListParams.none(), requestOptions)
    }
}
