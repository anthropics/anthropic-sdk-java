package com.anthropic.services.blocking.beta.bedrock.sessions.threads

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.StreamResponse
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsStreamBedrockSessionThreadEvents
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListPage
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventStreamParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockEventService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockEventService

    /**
     * Lists the thread's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun list(threadId: String, params: BedrockEventListParams): BedrockEventListPage =
        list(threadId, params, RequestOptions.none())

    /** @see list */
    fun list(
        threadId: String,
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockEventListPage = list(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see list */
    fun list(params: BedrockEventListParams): BedrockEventListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockEventListPage

    /**
     * Streams the thread's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    @MustBeClosed
    fun streamStreaming(
        threadId: String,
        params: BedrockEventStreamParams,
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(threadId, params, RequestOptions.none())

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        threadId: String,
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(params.toBuilder().threadId(threadId).build(), requestOptions)

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        params: BedrockEventStreamParams
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        streamStreaming(params, RequestOptions.none())

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>

    /**
     * A view of [BedrockEventService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockEventService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get
         * /v1/sessions/{session_id}/threads/{thread_id}/events`, but is otherwise the same as
         * [BedrockEventService.list].
         */
        @MustBeClosed
        fun list(
            threadId: String,
            params: BedrockEventListParams,
        ): HttpResponseFor<BedrockEventListPage> = list(threadId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            threadId: String,
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockEventListPage> =
            list(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(params: BedrockEventListParams): HttpResponseFor<BedrockEventListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockEventListPage>

        /**
         * Returns a raw HTTP response for `get
         * /v1/sessions/{session_id}/threads/{thread_id}/stream`, but is otherwise the same as
         * [BedrockEventService.streamStreaming].
         */
        @MustBeClosed
        fun streamStreaming(
            threadId: String,
            params: BedrockEventStreamParams,
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>> =
            streamStreaming(threadId, params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            threadId: String,
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>> =
            streamStreaming(params.toBuilder().threadId(threadId).build(), requestOptions)

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>> =
            streamStreaming(params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>>
    }
}
