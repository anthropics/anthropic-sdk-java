package com.anthropic.services.async.beta.bedrock.sessions.threads

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.AsyncStreamResponse
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.StreamResponse
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsStreamBedrockSessionThreadEvents
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListPageAsync
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventStreamParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockEventServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockEventServiceAsync

    /**
     * Lists the thread's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun list(
        threadId: String,
        params: BedrockEventListParams,
    ): CompletableFuture<BedrockEventListPageAsync> = list(threadId, params, RequestOptions.none())

    /** @see list */
    fun list(
        threadId: String,
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockEventListPageAsync> =
        list(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see list */
    fun list(params: BedrockEventListParams): CompletableFuture<BedrockEventListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockEventListPageAsync>

    /**
     * Streams the thread's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun streamStreaming(
        threadId: String,
        params: BedrockEventStreamParams,
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(threadId, params, RequestOptions.none())

    /** @see streamStreaming */
    fun streamStreaming(
        threadId: String,
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see streamStreaming */
    fun streamStreaming(
        params: BedrockEventStreamParams
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(params, RequestOptions.none())

    /** @see streamStreaming */
    fun streamStreaming(
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>

    /**
     * A view of [BedrockEventServiceAsync] that provides access to raw HTTP responses for each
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
        ): BedrockEventServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/sessions/{session_id}/threads/{thread_id}/events`, but is otherwise the same as
         * [BedrockEventServiceAsync.list].
         */
        fun list(
            threadId: String,
            params: BedrockEventListParams,
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(threadId, params, RequestOptions.none())

        /** @see list */
        fun list(
            threadId: String,
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see list */
        fun list(
            params: BedrockEventListParams
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>>

        /**
         * Returns a raw HTTP response for `get
         * /v1/sessions/{session_id}/threads/{thread_id}/stream`, but is otherwise the same as
         * [BedrockEventServiceAsync.streamStreaming].
         */
        @MustBeClosed
        fun streamStreaming(
            threadId: String,
            params: BedrockEventStreamParams,
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>>
        > = streamStreaming(threadId, params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            threadId: String,
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>>
        > = streamStreaming(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>>
        > = streamStreaming(params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>>
        >
    }
}
