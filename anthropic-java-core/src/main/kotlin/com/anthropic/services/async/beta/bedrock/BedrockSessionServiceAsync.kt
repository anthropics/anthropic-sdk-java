package com.anthropic.services.async.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionArchiveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionCreateParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionDeleteParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPageAsync
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionUpdateParams
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSession
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeletedSession
import com.anthropic.services.async.beta.bedrock.sessions.BedrockEventServiceAsync
import com.anthropic.services.async.beta.bedrock.sessions.BedrockThreadServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockSessionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockSessionServiceAsync

    fun events(): BedrockEventServiceAsync

    fun threads(): BedrockThreadServiceAsync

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
    fun create(
        params: BedrockSessionCreateParams
    ): CompletableFuture<BetaManagedAgentsBedrockSession> = create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockSessionCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession>

    /** Get Session */
    fun retrieve(sessionId: String): CompletableFuture<BetaManagedAgentsBedrockSession> =
        retrieve(sessionId, BedrockSessionRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        retrieve(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        retrieve(sessionId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockSessionRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession>

    /** @see retrieve */
    fun retrieve(
        params: BedrockSessionRetrieveParams
    ): CompletableFuture<BetaManagedAgentsBedrockSession> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        retrieve(sessionId, BedrockSessionRetrieveParams.none(), requestOptions)

    /** Update Session */
    fun update(sessionId: String): CompletableFuture<BetaManagedAgentsBedrockSession> =
        update(sessionId, BedrockSessionUpdateParams.none())

    /** @see update */
    fun update(
        sessionId: String,
        params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        update(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see update */
    fun update(
        sessionId: String,
        params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        update(sessionId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockSessionUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession>

    /** @see update */
    fun update(
        params: BedrockSessionUpdateParams
    ): CompletableFuture<BetaManagedAgentsBedrockSession> = update(params, RequestOptions.none())

    /** @see update */
    fun update(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        update(sessionId, BedrockSessionUpdateParams.none(), requestOptions)

    /** List Sessions */
    fun list(): CompletableFuture<BedrockSessionListPageAsync> =
        list(BedrockSessionListParams.none())

    /** @see list */
    fun list(
        params: BedrockSessionListParams = BedrockSessionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockSessionListPageAsync>

    /** @see list */
    fun list(
        params: BedrockSessionListParams = BedrockSessionListParams.none()
    ): CompletableFuture<BedrockSessionListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<BedrockSessionListPageAsync> =
        list(BedrockSessionListParams.none(), requestOptions)

    /** Delete Session */
    fun delete(sessionId: String): CompletableFuture<BetaManagedAgentsDeletedSession> =
        delete(sessionId, BedrockSessionDeleteParams.none())

    /** @see delete */
    fun delete(
        sessionId: String,
        params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedSession> =
        delete(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see delete */
    fun delete(
        sessionId: String,
        params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedSession> =
        delete(sessionId, params, RequestOptions.none())

    /** @see delete */
    fun delete(
        params: BedrockSessionDeleteParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsDeletedSession>

    /** @see delete */
    fun delete(
        params: BedrockSessionDeleteParams
    ): CompletableFuture<BetaManagedAgentsDeletedSession> = delete(params, RequestOptions.none())

    /** @see delete */
    fun delete(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsDeletedSession> =
        delete(sessionId, BedrockSessionDeleteParams.none(), requestOptions)

    /** Archive Session */
    fun archive(sessionId: String): CompletableFuture<BetaManagedAgentsBedrockSession> =
        archive(sessionId, BedrockSessionArchiveParams.none())

    /** @see archive */
    fun archive(
        sessionId: String,
        params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        archive(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see archive */
    fun archive(
        sessionId: String,
        params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        archive(sessionId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockSessionArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSession>

    /** @see archive */
    fun archive(
        params: BedrockSessionArchiveParams
    ): CompletableFuture<BetaManagedAgentsBedrockSession> = archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        archive(sessionId, BedrockSessionArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockSessionServiceAsync] that provides access to raw HTTP responses for each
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
        ): BedrockSessionServiceAsync.WithRawResponse

        fun events(): BedrockEventServiceAsync.WithRawResponse

        fun threads(): BedrockThreadServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/sessions`, but is otherwise the same as
         * [BedrockSessionServiceAsync.create].
         */
        fun create(
            params: BedrockSessionCreateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BedrockSessionCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionServiceAsync.retrieve].
         */
        fun retrieve(
            sessionId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            retrieve(sessionId, BedrockSessionRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            sessionId: String,
            params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            retrieve(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            sessionId: String,
            params: BedrockSessionRetrieveParams = BedrockSessionRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            retrieve(sessionId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockSessionRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>>

        /** @see retrieve */
        fun retrieve(
            params: BedrockSessionRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            retrieve(sessionId, BedrockSessionRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionServiceAsync.update].
         */
        fun update(
            sessionId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            update(sessionId, BedrockSessionUpdateParams.none())

        /** @see update */
        fun update(
            sessionId: String,
            params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            update(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see update */
        fun update(
            sessionId: String,
            params: BedrockSessionUpdateParams = BedrockSessionUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            update(sessionId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BedrockSessionUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>>

        /** @see update */
        fun update(
            params: BedrockSessionUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            update(sessionId, BedrockSessionUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/sessions`, but is otherwise the same as
         * [BedrockSessionServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<BedrockSessionListPageAsync>> =
            list(BedrockSessionListParams.none())

        /** @see list */
        fun list(
            params: BedrockSessionListParams = BedrockSessionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockSessionListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockSessionListParams = BedrockSessionListParams.none()
        ): CompletableFuture<HttpResponseFor<BedrockSessionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BedrockSessionListPageAsync>> =
            list(BedrockSessionListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `delete /v1/sessions/{session_id}`, but is otherwise the
         * same as [BedrockSessionServiceAsync.delete].
         */
        fun delete(
            sessionId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> =
            delete(sessionId, BedrockSessionDeleteParams.none())

        /** @see delete */
        fun delete(
            sessionId: String,
            params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> =
            delete(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see delete */
        fun delete(
            sessionId: String,
            params: BedrockSessionDeleteParams = BedrockSessionDeleteParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> =
            delete(sessionId, params, RequestOptions.none())

        /** @see delete */
        fun delete(
            params: BedrockSessionDeleteParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>>

        /** @see delete */
        fun delete(
            params: BedrockSessionDeleteParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> =
            delete(params, RequestOptions.none())

        /** @see delete */
        fun delete(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> =
            delete(sessionId, BedrockSessionDeleteParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}/archive`, but is
         * otherwise the same as [BedrockSessionServiceAsync.archive].
         */
        fun archive(
            sessionId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            archive(sessionId, BedrockSessionArchiveParams.none())

        /** @see archive */
        fun archive(
            sessionId: String,
            params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            archive(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see archive */
        fun archive(
            sessionId: String,
            params: BedrockSessionArchiveParams = BedrockSessionArchiveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            archive(sessionId, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: BedrockSessionArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>>

        /** @see archive */
        fun archive(
            params: BedrockSessionArchiveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> =
            archive(sessionId, BedrockSessionArchiveParams.none(), requestOptions)
    }
}
