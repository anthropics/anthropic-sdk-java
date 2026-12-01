package com.anthropic.services.blocking.beta.bedrock.agents

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListPage
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListParams
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockVersionService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockVersionService

    /** List Agent Versions */
    fun list(agentId: String): BedrockVersionListPage =
        list(agentId, BedrockVersionListParams.none())

    /** @see list */
    fun list(
        agentId: String,
        params: BedrockVersionListParams = BedrockVersionListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockVersionListPage = list(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see list */
    fun list(
        agentId: String,
        params: BedrockVersionListParams = BedrockVersionListParams.none(),
    ): BedrockVersionListPage = list(agentId, params, RequestOptions.none())

    /** @see list */
    fun list(
        params: BedrockVersionListParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockVersionListPage

    /** @see list */
    fun list(params: BedrockVersionListParams): BedrockVersionListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(agentId: String, requestOptions: RequestOptions): BedrockVersionListPage =
        list(agentId, BedrockVersionListParams.none(), requestOptions)

    /**
     * A view of [BedrockVersionService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockVersionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `get /v1/agents/{agent_id}/versions`, but is otherwise
         * the same as [BedrockVersionService.list].
         */
        @MustBeClosed
        fun list(agentId: String): HttpResponseFor<BedrockVersionListPage> =
            list(agentId, BedrockVersionListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            agentId: String,
            params: BedrockVersionListParams = BedrockVersionListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockVersionListPage> =
            list(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see list */
        @MustBeClosed
        fun list(
            agentId: String,
            params: BedrockVersionListParams = BedrockVersionListParams.none(),
        ): HttpResponseFor<BedrockVersionListPage> = list(agentId, params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockVersionListParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockVersionListPage>

        /** @see list */
        @MustBeClosed
        fun list(params: BedrockVersionListParams): HttpResponseFor<BedrockVersionListPage> =
            list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(
            agentId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockVersionListPage> =
            list(agentId, BedrockVersionListParams.none(), requestOptions)
    }
}
