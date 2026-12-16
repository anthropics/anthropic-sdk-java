package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionArchiveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionCreateParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionDeleteParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPage
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionUpdateParams
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSession
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeletedSession
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockEventService
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockThreadService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockSessionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockSessionService

    fun events(): BedrockEventService

    fun threads(): BedrockThreadService

    /**
     * Creates a session. In a session that has an `s3_mount` or `s3_object` resource, a request
     * with `initial_events` tries to start the sandbox and does not wait for it: if the sandbox
     * does not start, the session is still created. In such a session, `session.error` events
     * report a failed mount or copy, or a `working_directory` that cannot be created, and can
     * report other causes. Messages the session accepted in `initial_events` are kept if the
     * sandbox does not start, so do not send them again. In a session with no S3 resource and no S3
     * skills folder, a request with `initial_events` can wait for the sandbox and fail if it does
     * not start.
     */
    fun create(params: BedrockSessionCreateParams): BetaManagedAgentsBedrockSession =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockSessionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession

    /** Get Session */
    fun retrieve(sessionId: String): BetaManagedAgentsBedrockSession =
        retrieve(sessionId, BedrockSessionRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession =
        retrieve(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
    ): BetaManagedAgentsBedrockSession = retrieve(sessionId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockSessionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession

    /** @see retrieve */
    fun retrieve(params: BedrockSessionRetrieveParams): BetaManagedAgentsBedrockSession =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        retrieve(sessionId, BedrockSessionRetrieveParams.none(), requestOptions)

    /** Update Session */
    fun update(sessionId: String): BetaManagedAgentsBedrockSession =
        update(sessionId, BedrockSessionUpdateParams.none())

    /** @see update */
    fun update(
        sessionId: String,
        params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession =
        update(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see update */
    fun update(
        sessionId: String,
        params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
    ): BetaManagedAgentsBedrockSession = update(sessionId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockSessionUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession

    /** @see update */
    fun update(params: BedrockSessionUpdateParams): BetaManagedAgentsBedrockSession =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(sessionId: String, requestOptions: RequestOptions): BetaManagedAgentsBedrockSession =
        update(sessionId, BedrockSessionUpdateParams.none(), requestOptions)

    /** List Sessions */
    fun list(): BedrockSessionListPage = list(BedrockSessionListParams.none())

    /** @see list */
    fun list(
        params: BedrockSessionListParams = BedrockSessionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockSessionListPage

    /** @see list */
    fun list(
        params: BedrockSessionListParams = BedrockSessionListParams.none()
    ): BedrockSessionListPage = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): BedrockSessionListPage =
        list(BedrockSessionListParams.none(), requestOptions)

    /** Delete Session */
    fun delete(sessionId: String): BetaManagedAgentsDeletedSession =
        delete(sessionId, BedrockSessionDeleteParams.none())

    /** @see delete */
    fun delete(
        sessionId: String,
        params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedSession =
        delete(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see delete */
    fun delete(
        sessionId: String,
        params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
    ): BetaManagedAgentsDeletedSession = delete(sessionId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockSessionDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsDeletedSession

    /** @see delete */
    fun delete(params: BedrockSessionDeleteParams): BetaManagedAgentsDeletedSession =
        delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(sessionId: String, requestOptions: RequestOptions): BetaManagedAgentsDeletedSession =
        delete(sessionId, BedrockSessionDeleteParams.none(), requestOptions)

    /** Archive Session */
    fun archive(sessionId: String): BetaManagedAgentsBedrockSession =
        archive(sessionId, BedrockSessionArchiveParams.none())

    /** @see archive */
    fun archive(
        sessionId: String,
        params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession =
        archive(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see archive */
    fun archive(
        sessionId: String,
        params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
    ): BetaManagedAgentsBedrockSession = archive(sessionId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockSessionArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSession

    /** @see archive */
    fun archive(params: BedrockSessionArchiveParams): BetaManagedAgentsBedrockSession =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        sessionId: String,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        archive(sessionId, BedrockSessionArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockSessionService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockSessionService.WithRawResponse

        fun events(): BedrockEventService.WithRawResponse

        fun threads(): BedrockThreadService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/sessions`, but is otherwise the same as
         * [BedrockSessionService.create].
         */
        @MustBeClosed
        fun create(
            params: BedrockSessionCreateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BedrockSessionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionService.retrieve].
         */
        @MustBeClosed
        fun retrieve(sessionId: String): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieve(sessionId, BedrockSessionRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            sessionId: String,
            params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieve(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            sessionId: String,
            params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieve(sessionId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockSessionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockSessionRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieve(sessionId, BedrockSessionRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionService.update].
         */
        @MustBeClosed
        fun update(sessionId: String): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            update(sessionId, BedrockSessionUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            sessionId: String,
            params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            update(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            sessionId: String,
            params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            update(sessionId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockSessionUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession>

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockSessionUpdateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            update(sessionId, BedrockSessionUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/sessions`, but is otherwise the same as
         * [BedrockSessionService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<BedrockSessionListPage> = list(BedrockSessionListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockSessionListParams = BedrockSessionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockSessionListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockSessionListParams = BedrockSessionListParams.none()
        ): HttpResponseFor<BedrockSessionListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<BedrockSessionListPage> =
            list(BedrockSessionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionService.delete].
         */
        @MustBeClosed
        fun delete(sessionId: String): HttpResponseFor<BetaManagedAgentsDeletedSession> =
            delete(sessionId, BedrockSessionDeleteParams.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            sessionId: String,
            params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedSession> =
            delete(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see delete */
        @MustBeClosed
        fun delete(
            sessionId: String,
            params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedSession> =
            delete(sessionId, params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockSessionDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsDeletedSession>

        /** @see delete */
        @MustBeClosed
        fun delete(
            params: BedrockSessionDeleteParams
        ): HttpResponseFor<BetaManagedAgentsDeletedSession> = delete(params, RequestOptions.none())

        /** @see delete */
        @MustBeClosed
        fun delete(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeletedSession> =
            delete(sessionId, BedrockSessionDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}/archive`, but is
         * otherwise the same as [BedrockSessionService.archive].
         */
        @MustBeClosed
        fun archive(sessionId: String): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            archive(sessionId, BedrockSessionArchiveParams.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            sessionId: String,
            params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            archive(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            sessionId: String,
            params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            archive(sessionId, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockSessionArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSession>

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockSessionArchiveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> = archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            archive(sessionId, BedrockSessionArchiveParams.none(), requestOptions)
    }
}
