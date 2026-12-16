package com.anthropic.services.blocking.beta.bedrock.sessions

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.StreamResponse
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventListPage
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventSendParams
import com.anthropic.models.beta.bedrock.sessions.events.BedrockEventStreamParams
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsSendBedrockSessionEvents
import com.anthropic.models.beta.bedrock.sessions.events.BetaManagedAgentsStreamBedrockSessionEvents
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
     * Lists the session's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    fun list(sessionId: String): BedrockEventListPage =
        list(sessionId, BedrockEventListParams.none())

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockEventListParams = BedrockEventListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockEventListPage = list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see list */
    fun list(
        sessionId: String,
        params: BedrockEventListParams = BedrockEventListParams.none(),
    ): BedrockEventListPage = list(sessionId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockEventListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockEventListPage

    /** @see list */
    fun list(params: BedrockEventListParams): BedrockEventListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(sessionId: String, requestOptions: RequestOptions): BedrockEventListPage =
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
    ): BetaManagedAgentsSendBedrockSessionEvents = send(sessionId, params, RequestOptions.none())

    /** @see send */
    fun send(
        sessionId: String,
        params: BedrockEventSendParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsSendBedrockSessionEvents =
        send(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see send */
    fun send(params: BedrockEventSendParams): BetaManagedAgentsSendBedrockSessionEvents =
        send(params, RequestOptions.none())

    /** @see send */
    fun send(
        params: BedrockEventSendParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsSendBedrockSessionEvents

    /**
     * Streams the session's events. The result of a built-in tool call can be a `user.tool_result`
     * event or an `agent.tool_result` event, so handle both.
     */
    @MustBeClosed
    fun streamStreaming(
        sessionId: String
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, BedrockEventStreamParams.none())

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        sessionId: String,
        params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(params.toBuilder().sessionId(sessionId).build(), requestOptions)

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        sessionId: String,
        params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, params, RequestOptions.none())

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        params: BedrockEventStreamParams
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(params, RequestOptions.none())

    /** @see streamStreaming */
    @MustBeClosed
    fun streamStreaming(
        sessionId: String,
        requestOptions: RequestOptions,
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents> =
        streamStreaming(sessionId, BedrockEventStreamParams.none(), requestOptions)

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
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/events`, but is otherwise
         * the same as [BedrockEventService.list].
         */
        @MustBeClosed
        fun list(sessionId: String): HttpResponseFor<BedrockEventListPage> =
            list(sessionId, BedrockEventListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: BedrockEventListParams = BedrockEventListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockEventListPage> =
            list(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            params: BedrockEventListParams = BedrockEventListParams.none(),
        ): HttpResponseFor<BedrockEventListPage> = list(sessionId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockEventListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockEventListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: BedrockEventListParams): HttpResponseFor<BedrockEventListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockEventListPage> =
            list(sessionId, BedrockEventListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/sessions/{session_id}/events`, but is otherwise
         * the same as [BedrockEventService.send].
         */
        @MustBeClosed
        fun send(
            sessionId: String,
            params: BedrockEventSendParams,
        ): HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents> =
            send(sessionId, params, RequestOptions.none())

        /** @see send */
        @MustBeClosed
        fun send(
            sessionId: String,
            params: BedrockEventSendParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents> =
            send(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see send */
        @MustBeClosed
        fun send(
            params: BedrockEventSendParams
        ): HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents> =
            send(params, RequestOptions.none())

        /** @see send */
        @MustBeClosed
        fun send(
            params: BedrockEventSendParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsSendBedrockSessionEvents>

        /**
         * Returns a raw HTTP response for `get /v1/sessions/{session_id}/events/stream`, but is
         * otherwise the same as [BedrockEventService.streamStreaming].
         */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>> =
            streamStreaming(sessionId, BedrockEventStreamParams.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>> =
            streamStreaming(params.toBuilder().sessionId(sessionId).build(), requestOptions)

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            params: BedrockEventStreamParams = BedrockEventStreamParams.none(),
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>> =
            streamStreaming(sessionId, params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>>

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            params: BedrockEventStreamParams
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>> =
            streamStreaming(params, RequestOptions.none())

        /** @see streamStreaming */
        @MustBeClosed
        fun streamStreaming(
            sessionId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionEvents>> =
            streamStreaming(sessionId, BedrockEventStreamParams.none(), requestOptions)
    }
}
