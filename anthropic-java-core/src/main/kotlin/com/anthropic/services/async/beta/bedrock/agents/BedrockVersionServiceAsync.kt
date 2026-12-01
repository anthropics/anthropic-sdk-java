package com.anthropic.services.async.beta.bedrock.agents

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListPageAsync
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockVersionServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockVersionServiceAsync

    /** List Agent Versions */
    fun list(agentId: String): CompletableFuture<BedrockVersionListPageAsync> =
        list(agentId, BedrockVersionListParams.none())

    /** @see list */
    fun list(
        agentId: String,
        params: BedrockVersionListParams = BedrockVersionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockVersionListPageAsync> =
        list(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see list */
    fun list(
        agentId: String,
        params: BedrockVersionListParams = BedrockVersionListParams.none(),
    ): CompletableFuture<BedrockVersionListPageAsync> = list(agentId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockVersionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockVersionListPageAsync>

    /** @see list */
    fun list(params: BedrockVersionListParams): CompletableFuture<BedrockVersionListPageAsync> =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(
        agentId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockVersionListPageAsync> =
        list(agentId, BedrockVersionListParams.none(), requestOptions)

    /**
     * A view of [BedrockVersionServiceAsync] that provides access to raw HTTP responses for each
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
        ): BedrockVersionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/agents/{agent_id}/versions`, but is otherwise
         * the same as [BedrockVersionServiceAsync.list].
         */
        fun list(agentId: String): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>> =
            list(agentId, BedrockVersionListParams.none())

        /** @see list */
        fun list(
            agentId: String,
            params: BedrockVersionListParams = BedrockVersionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>> =
            list(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see list */
        fun list(
            agentId: String,
            params: BedrockVersionListParams = BedrockVersionListParams.none(),
        ): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>> =
            list(agentId, params, RequestOptions.none())

        /** @see list */
        fun list(
            params: BedrockVersionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockVersionListParams
        ): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            agentId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockVersionListPageAsync>> =
            list(agentId, BedrockVersionListParams.none(), requestOptions)
    }
}
