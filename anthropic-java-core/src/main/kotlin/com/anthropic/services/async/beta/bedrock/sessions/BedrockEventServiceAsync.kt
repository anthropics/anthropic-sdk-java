package com.anthropic.services.async.beta.bedrock.sessions

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.AsyncStreamResponse
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.StreamResponse
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventListPageAsync
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventSendParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventStreamParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsSendBedrockSessionEvents
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsStreamBedrockSessionEvents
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
     * Lists the session's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun list(sessionId: String): CompletableFuture<BedrockEventListPageAsync> =
        list(sessionId, BedrockEventListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockEventListParams = BedrockEventListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockEventListPageAsync> =
        list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockEventListParams = BedrockEventListParams.none(),
    ): CompletableFuture<BedrockEventListPageAsync> = list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockEventListPageAsync>

    /** @see list */
    fun list(params: BedrockEventListParams): CompletableFuture<BedrockEventListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        sessionId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockEventListPageAsync> =
        list(sessionId, BedrockEventListParams.none(), requestOptions)

    /**
     * Sends events to the session. Unless it holds only `user.interrupt` events, the request tries
     * to start the session's sandbox if none is running. In a session that has an `s3_mount` or
     * `s3_object` resource, the request does not wait for the sandbox: if the sandbox does not
     * start, the request still succeeds. In such a session, `session.error` events report a failed
     * mount or copy, or a `working_directory` that cannot be created, and can report other causes.
     * Messages the session accepted are kept if the sandbox does not start, so do not send them
     * again. In a session with no S3 resource and no S3 skills folder, the request can wait for the
     * sandbox and fail if it does not start.
     */
    fun send(
        sessionId: String,
        params: BedrockEventSendParams,
    ): CompletableFuture<BetaManagedAgentsSendBedrockSessionEvents> =
        send(sessionId, params, RequestOptions.none())

    /** @see send */
    fun send(
        sessionId: String,
        params: BedrockEventSendParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsSendBedrockSessionEvents> =
        send(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see send */
    fun send(
        params: BedrockEventSendParams
    ): CompletableFuture<BetaManagedAgentsSendBedrockSessionEvents> =
        send(params, RequestOptions.none())

    /** @see send */
    fun send(
        params: BedrockEventSendParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsSendBedrockSessionEvents>

    /**
     * Streams the session's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun streamStreaming(
        sessionId: String
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, BedrockEventStreamParams.none())

    /** @see streamStreaming */
    fun streamStreaming(
        sessionId: String,
        params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see streamStreaming */
    fun streamStreaming(
        sessionId: String,
        params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, params, RequestOptions.none())

    /** @see streamStreaming */
    fun streamStreaming(
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>

    /** @see streamStreaming */
    fun streamStreaming(
        params: BedrockEventStreamParams
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(params, RequestOptions.none())

    /** @see streamStreaming */
    fun streamStreaming(
        sessionId: String,
        requestOptions: RequestOptions,
    ): AsyncStreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, BedrockEventStreamParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/events`, but is otherwise
         * the same as [BedrockEventServiceAsync.list].
         */
        fun list(sessionId: String): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(sessionId, BedrockEventListParams.none())

        /** @see list */
        fun list(
            sessionId: String,
            params: BedrockEventListParams = BedrockEventListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        fun list(
            sessionId: String,
            params: BedrockEventListParams = BedrockEventListParams.none(),
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(sessionId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockEventListParams
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockEventListPageAsync>> =
            list(sessionId, BedrockEventListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}/events`, but is otherwise
         * the same as [BedrockEventServiceAsync.send].
         */
        fun send(
            sessionId: String,
            params: BedrockEventSendParams,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents>> =
            send(sessionId, params, RequestOptions.none())

        /** @see send */
        fun send(
            sessionId: String,
            params: BedrockEventSendParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents>> =
            send(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see send */
        fun send(
            params: BedrockEventSendParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents>> =
            send(params, RequestOptions.none())

        /** @see send */
        fun send(
            params: BedrockEventSendParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents>>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/events/stream`, but is
         * otherwise the same as [BedrockEventServiceAsync.streamStreaming].
         */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        > = streamStreaming(sessionId, BedrockEventStreamParams.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        > = streamStreaming(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        > = streamStreaming(sessionId, params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        >

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        > = streamStreaming(params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<
            HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>
        > = streamStreaming(sessionId, BedrockEventStreamParams.none(), requestOptions)
    }
}
