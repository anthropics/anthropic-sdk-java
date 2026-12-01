package com.anthropic.services.async.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.agents.BedrockAgentArchiveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentCreateParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPageAsync
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentRetrieveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentUpdateParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgent
import com.anthropic.services.async.beta.bedrock.agents.BedrockVersionServiceAsync
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

interface BedrockAgentServiceAsync {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockAgentServiceAsync

    fun versions(): BedrockVersionServiceAsync

    /** Create Agent */
    fun create(params: BedrockAgentCreateParams): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockAgentCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent>

    /** Get Agent */
    fun retrieve(agentId: String): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        retrieve(agentId, BedrockAgentRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        retrieve(agentId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockAgentRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent>

    /** @see retrieve */
    fun retrieve(
        params: BedrockAgentRetrieveParams
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> = retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        retrieve(agentId, BedrockAgentRetrieveParams.none(), requestOptions)

    /** Update Agent */
    fun update(agentId: String): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        update(agentId, BedrockAgentUpdateParams.none())

    /** @see update */
    fun update(
        agentId: String,
        params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        update(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see update */
    fun update(
        agentId: String,
        params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        update(agentId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockAgentUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent>

    /** @see update */
    fun update(params: BedrockAgentUpdateParams): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(
        agentId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        update(agentId, BedrockAgentUpdateParams.none(), requestOptions)

    /** List Agents */
    fun list(): CompletableFuture<BedrockAgentListPageAsync> = list(BedrockAgentListParams.none())

    /** @see list */
    fun list(
        params: BedrockAgentListParams = BedrockAgentListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BedrockAgentListPageAsync>

    /** @see list */
    fun list(
        params: BedrockAgentListParams = BedrockAgentListParams.none()
    ): CompletableFuture<BedrockAgentListPageAsync> = list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): CompletableFuture<BedrockAgentListPageAsync> =
        list(BedrockAgentListParams.none(), requestOptions)

    /** Archive Agent */
    fun archive(agentId: String): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        archive(agentId, BedrockAgentArchiveParams.none())

    /** @see archive */
    fun archive(
        agentId: String,
        params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        archive(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see archive */
    fun archive(
        agentId: String,
        params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        archive(agentId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockAgentArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): CompletableFuture<BetaManagedAgentsBedrockAgent>

    /** @see archive */
    fun archive(
        params: BedrockAgentArchiveParams
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> = archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(
        agentId: String,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        archive(agentId, BedrockAgentArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockAgentServiceAsync] that provides access to raw HTTP responses for each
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
        ): BedrockAgentServiceAsync.WithRawResponse

        fun versions(): BedrockVersionServiceAsync.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/agents`, but is otherwise the same as
         * [BedrockAgentServiceAsync.create].
         */
        fun create(
            params: BedrockAgentCreateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            create(params, RequestOptions.none())

        /** @see create */
        fun create(
            params: BedrockAgentCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>>

        /**
         * Returns a raw HTTP response for `get /v1/agents/{agent_id}`, but is otherwise the same as
         * [BedrockAgentServiceAsync.retrieve].
         */
        fun retrieve(
            agentId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            retrieve(agentId, BedrockAgentRetrieveParams.none())

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            retrieve(agentId, params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            params: BedrockAgentRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>>

        /** @see retrieve */
        fun retrieve(
            params: BedrockAgentRetrieveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            retrieve(params, RequestOptions.none())

        /** @see retrieve */
        fun retrieve(
            agentId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            retrieve(agentId, BedrockAgentRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/agents/{agent_id}`, but is otherwise the same
         * as [BedrockAgentServiceAsync.update].
         */
        fun update(
            agentId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            update(agentId, BedrockAgentUpdateParams.none())

        /** @see update */
        fun update(
            agentId: String,
            params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            update(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see update */
        fun update(
            agentId: String,
            params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            update(agentId, params, RequestOptions.none())

        /** @see update */
        fun update(
            params: BedrockAgentUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>>

        /** @see update */
        fun update(
            params: BedrockAgentUpdateParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            update(params, RequestOptions.none())

        /** @see update */
        fun update(
            agentId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            update(agentId, BedrockAgentUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/agents`, but is otherwise the same as
         * [BedrockAgentServiceAsync.list].
         */
        fun list(): CompletableFuture<HttpResponseFor<BedrockAgentListPageAsync>> =
            list(BedrockAgentListParams.none())

        /** @see list */
        fun list(
            params: BedrockAgentListParams = BedrockAgentListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BedrockAgentListPageAsync>>

        /** @see list */
        fun list(
            params: BedrockAgentListParams = BedrockAgentListParams.none()
        ): CompletableFuture<HttpResponseFor<BedrockAgentListPageAsync>> =
            list(params, RequestOptions.none())

        /** @see list */
        fun list(
            requestOptions: RequestOptions
        ): CompletableFuture<HttpResponseFor<BedrockAgentListPageAsync>> =
            list(BedrockAgentListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/agents/{agent_id}/archive`, but is otherwise
         * the same as [BedrockAgentServiceAsync.archive].
         */
        fun archive(
            agentId: String
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            archive(agentId, BedrockAgentArchiveParams.none())

        /** @see archive */
        fun archive(
            agentId: String,
            params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            archive(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see archive */
        fun archive(
            agentId: String,
            params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            archive(agentId, params, RequestOptions.none())

        /** @see archive */
        fun archive(
            params: BedrockAgentArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>>

        /** @see archive */
        fun archive(
            params: BedrockAgentArchiveParams
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            archive(params, RequestOptions.none())

        /** @see archive */
        fun archive(
            agentId: String,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> =
            archive(agentId, BedrockAgentArchiveParams.none(), requestOptions)
    }
}
