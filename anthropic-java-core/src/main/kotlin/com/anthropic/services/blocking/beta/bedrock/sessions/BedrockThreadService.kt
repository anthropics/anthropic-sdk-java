package com.anthropic.services.blocking.beta.bedrock.sessions

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPage
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsBedrockSessionThread
import com.anthropic.services.blocking.beta.bedrock.sessions.threads.BedrockEventService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockThreadService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockThreadService

    fun events(): BedrockEventService

    /** Get Session Thread */
    fun retrieve(
        threadId: String,
        params: BedrockThreadRetrieveParams,
    ): BetaManagedAgentsBedrockSessionThread = retrieve(threadId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        threadId: String,
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSessionThread =
        retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(params: BedrockThreadRetrieveParams): BetaManagedAgentsBedrockSessionThread =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSessionThread

    /** List Session Threads */
    fun list(sessionId: String): BedrockThreadListPage =
        list(sessionId, BedrockThreadListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockThreadListParams = BedrockThreadListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockThreadListPage = list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockThreadListParams = BedrockThreadListParams.none(),
    ): BedrockThreadListPage = list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockThreadListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockThreadListPage

    /** @see list */
    fun list(params: BedrockThreadListParams): BedrockThreadListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(sessionId: String, requestOptions: RequestOptions): BedrockThreadListPage =
        list(sessionId, BedrockThreadListParams.none(), requestOptions)

    /** Archive Session Thread */
    fun archive(
        threadId: String,
        params: BedrockThreadArchiveParams,
    ): BetaManagedAgentsBedrockSessionThread = archive(threadId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        threadId: String,
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSessionThread =
        archive(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see archive */
    fun archive(params: BedrockThreadArchiveParams): BetaManagedAgentsBedrockSessionThread =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockSessionThread

    /**
     * A view of [BedrockThreadService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockThreadService.WithRawResponse

        fun events(): BedrockEventService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/threads/{thread_id}`, but
         * is otherwise the same as [BedrockThreadService.retrieve].
         */
        @MustBeClosed
        fun retrieve(
            threadId: String,
            params: BedrockThreadRetrieveParams,
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            retrieve(threadId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            threadId: String,
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockThreadRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/threads`, but is otherwise
         * the same as [BedrockThreadService.list].
         */
        @MustBeClosed
        fun list(sessionId: String): HttpResponseFor<BedrockThreadListPage> =
            list(sessionId, BedrockThreadListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: BedrockThreadListParams = BedrockThreadListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockThreadListPage> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: BedrockThreadListParams = BedrockThreadListParams.none(),
        ): HttpResponseFor<BedrockThreadListPage> = list(sessionId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockThreadListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockThreadListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: BedrockThreadListParams): HttpResponseFor<BedrockThreadListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockThreadListPage> =
            list(sessionId, BedrockThreadListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/sessions/{session_id}/threads/{thread_id}/archive`, but is otherwise the same as
         * [BedrockThreadService.archive].
         */
        @MustBeClosed
        fun archive(
            threadId: String,
            params: BedrockThreadArchiveParams,
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            archive(threadId, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            threadId: String,
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            archive(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockThreadArchiveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread>
    }
}
