package com.anthropic.services.async.beta.bedrock.sessions

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPageAsync
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsBedrockSessionThread
import com.anthropic.services.async.beta.bedrock.sessions.threads.BedrockEventServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockThreadServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockThreadServiceAsync

    fun events(): BedrockEventServiceAsync

    /** Get Session Thread */
    fun retrieve(
        threadId: String,
        params: BedrockThreadRetrieveParams,
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        retrieve(threadId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        threadId: String,
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        params: BedrockThreadRetrieveParams
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread>

    /** List Session Threads */
    fun list(sessionId: String): CompletableFuture<BedrockThreadListPageAsync> =
        list(sessionId, BedrockThreadListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockThreadListParams = BedrockThreadListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockThreadListPageAsync> =
        list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockThreadListParams = BedrockThreadListParams.none(),
    ): CompletableFuture<BedrockThreadListPageAsync> =
        list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockThreadListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockThreadListPageAsync>

    /** @see list */
    fun list(params: BedrockThreadListParams): CompletableFuture<BedrockThreadListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockThreadListPageAsync> =
        list(sessionId, BedrockThreadListParams.none(), requestOptions)

    /** Archive Session Thread */
    fun archive(
        threadId: String,
        params: BedrockThreadArchiveParams,
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        archive(threadId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        threadId: String,
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        archive(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see archive */
    fun archive(
        params: BedrockThreadArchiveParams
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread>

    /**
     * A view of [BedrockThreadServiceAsync] that provides access to raw HTTP responses for each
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
        ): BedrockThreadServiceAsync.WithRawResponse

        fun events(): BedrockEventServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/threads/{thread_id}`, but
         * is otherwise the same as [BedrockThreadServiceAsync.retrieve].
         */
        fun retrieve(
            threadId: String,
            params: BedrockThreadRetrieveParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            retrieve(threadId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            threadId: String,
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            retrieve(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            params: BedrockThreadRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/threads`, but is otherwise
         * the same as [BedrockThreadServiceAsync.list].
         */
        fun list(
            sessionId: String
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> =
            list(sessionId, BedrockThreadListParams.none())

        /** @see list */
        fun list(
            sessionId: String,
            params: BedrockThreadListParams = BedrockThreadListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        fun list(
            sessionId: String,
            params: BedrockThreadListParams = BedrockThreadListParams.none(),
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> =
            list(sessionId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockThreadListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockThreadListParams
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> =
            list(sessionId, BedrockThreadListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post
         * /v1/sessions/{session_id}/threads/{thread_id}/archive`, but is otherwise the same as
         * [BedrockThreadServiceAsync.archive].
         */
        fun archive(
            threadId: String,
            params: BedrockThreadArchiveParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            archive(threadId, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            threadId: String,
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            archive(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see archive */
        fun archive(
            params: BedrockThreadArchiveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> =
            archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>>
    }
}
