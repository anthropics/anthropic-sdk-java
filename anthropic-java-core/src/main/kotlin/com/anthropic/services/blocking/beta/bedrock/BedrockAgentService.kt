package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.models.beta.bedrock.agents.BedrockAgentArchiveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentCreateParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPage
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentRetrieveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentUpdateParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgent
import com.anthropic.services.blocking.beta.bedrock.agents.BedrockVersionService
import com.google.errorprone.annotations.MustBeClosed
import java.util.function.Consumer

interface BedrockAgentService {

    /**
     * Returns a view of this service that provides access to raw HTTP responses for each method.
     */
    fun withRawResponse(): WithRawResponse

    /**
     * Returns a view of this service with the given option modifications applied.
     *
     * The original service is not modified.
     */
    fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockAgentService

    fun versions(): BedrockVersionService

    /** Create Agent */
    fun create(params: BedrockAgentCreateParams): BetaManagedAgentsBedrockAgent =
        create(params, RequestOptions.none())

    /** @see create */
    fun create(
        params: BedrockAgentCreateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent

    /** Get Agent */
    fun retrieve(agentId: String): BetaManagedAgentsBedrockAgent =
        retrieve(agentId, BedrockAgentRetrieveParams.none())

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent =
        retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see retrieve */
    fun retrieve(
        agentId: String,
        params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
    ): BetaManagedAgentsBedrockAgent = retrieve(agentId, params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(
        params: BedrockAgentRetrieveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent

    /** @see retrieve */
    fun retrieve(params: BedrockAgentRetrieveParams): BetaManagedAgentsBedrockAgent =
        retrieve(params, RequestOptions.none())

    /** @see retrieve */
    fun retrieve(agentId: String, requestOptions: RequestOptions): BetaManagedAgentsBedrockAgent =
        retrieve(agentId, BedrockAgentRetrieveParams.none(), requestOptions)

    /** Update Agent */
    fun update(agentId: String): BetaManagedAgentsBedrockAgent =
        update(agentId, BedrockAgentUpdateParams.none())

    /** @see update */
    fun update(
        agentId: String,
        params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent =
        update(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see update */
    fun update(
        agentId: String,
        params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
    ): BetaManagedAgentsBedrockAgent = update(agentId, params, RequestOptions.none())

    /** @see update */
    fun update(
        params: BedrockAgentUpdateParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent

    /** @see update */
    fun update(params: BedrockAgentUpdateParams): BetaManagedAgentsBedrockAgent =
        update(params, RequestOptions.none())

    /** @see update */
    fun update(agentId: String, requestOptions: RequestOptions): BetaManagedAgentsBedrockAgent =
        update(agentId, BedrockAgentUpdateParams.none(), requestOptions)

    /** List Agents */
    fun list(): BedrockAgentListPage = list(BedrockAgentListParams.none())

    /** @see list */
    fun list(
        params: BedrockAgentListParams = BedrockAgentListParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BedrockAgentListPage

    /** @see list */
    fun list(params: BedrockAgentListParams = BedrockAgentListParams.none()): BedrockAgentListPage =
        list(params, RequestOptions.none())

    /** @see list */
    fun list(requestOptions: RequestOptions): BedrockAgentListPage =
        list(BedrockAgentListParams.none(), requestOptions)

    /** Archive Agent */
    fun archive(agentId: String): BetaManagedAgentsBedrockAgent =
        archive(agentId, BedrockAgentArchiveParams.none())

    /** @see archive */
    fun archive(
        agentId: String,
        params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent =
        archive(params.toBuilder().agentId(agentId).build(), requestOptions)

    /** @see archive */
    fun archive(
        agentId: String,
        params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
    ): BetaManagedAgentsBedrockAgent = archive(agentId, params, RequestOptions.none())

    /** @see archive */
    fun archive(
        params: BedrockAgentArchiveParams,
        requestOptions: RequestOptions = RequestOptions.none(),
    ): BetaManagedAgentsBedrockAgent

    /** @see archive */
    fun archive(params: BedrockAgentArchiveParams): BetaManagedAgentsBedrockAgent =
        archive(params, RequestOptions.none())

    /** @see archive */
    fun archive(agentId: String, requestOptions: RequestOptions): BetaManagedAgentsBedrockAgent =
        archive(agentId, BedrockAgentArchiveParams.none(), requestOptions)

    /**
     * A view of [BedrockAgentService] that provides access to raw HTTP responses for each method.
     */
    interface WithRawResponse {

        /**
         * Returns a view of this service with the given option modifications applied.
         *
         * The original service is not modified.
         */
        fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockAgentService.WithRawResponse

        fun versions(): BedrockVersionService.WithRawResponse

        /**
         * Returns a raw HTTP response for `post /v1/agents`, but is otherwise the same as
         * [BedrockAgentService.create].
         */
        @MustBeClosed
        fun create(
            params: BedrockAgentCreateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> = create(params, RequestOptions.none())

        /** @see create */
        @MustBeClosed
        fun create(
            params: BedrockAgentCreateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent>

        /**
         * Returns a raw HTTP response for `get /v1/agents/{agent_id}`, but is otherwise the same as
         * [BedrockAgentService.retrieve].
         */
        @MustBeClosed
        fun retrieve(agentId: String): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            retrieve(agentId, BedrockAgentRetrieveParams.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            agentId: String,
            params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            retrieve(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            agentId: String,
            params: BedrockAgentRetrieveParams = BedrockAgentRetrieveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            retrieve(agentId, params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockAgentRetrieveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent>

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            params: BedrockAgentRetrieveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> = retrieve(params, RequestOptions.none())

        /** @see retrieve */
        @MustBeClosed
        fun retrieve(
            agentId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            retrieve(agentId, BedrockAgentRetrieveParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/agents/{agent_id}`, but is otherwise the same
         * as [BedrockAgentService.update].
         */
        @MustBeClosed
        fun update(agentId: String): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            update(agentId, BedrockAgentUpdateParams.none())

        /** @see update */
        @MustBeClosed
        fun update(
            agentId: String,
            params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            update(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see update */
        @MustBeClosed
        fun update(
            agentId: String,
            params: BedrockAgentUpdateParams = BedrockAgentUpdateParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            update(agentId, params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockAgentUpdateParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent>

        /** @see update */
        @MustBeClosed
        fun update(
            params: BedrockAgentUpdateParams
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> = update(params, RequestOptions.none())

        /** @see update */
        @MustBeClosed
        fun update(
            agentId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            update(agentId, BedrockAgentUpdateParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `get /v1/agents`, but is otherwise the same as
         * [BedrockAgentService.list].
         */
        @MustBeClosed
        fun list(): HttpResponseFor<BedrockAgentListPage> = list(BedrockAgentListParams.none())

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockAgentListParams = BedrockAgentListParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BedrockAgentListPage>

        /** @see list */
        @MustBeClosed
        fun list(
            params: BedrockAgentListParams = BedrockAgentListParams.none()
        ): HttpResponseFor<BedrockAgentListPage> = list(params, RequestOptions.none())

        /** @see list */
        @MustBeClosed
        fun list(requestOptions: RequestOptions): HttpResponseFor<BedrockAgentListPage> =
            list(BedrockAgentListParams.none(), requestOptions)

        /**
         * Returns a raw HTTP response for `post /v1/agents/{agent_id}/archive`, but is otherwise
         * the same as [BedrockAgentService.archive].
         */
        @MustBeClosed
        fun archive(agentId: String): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            archive(agentId, BedrockAgentArchiveParams.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            agentId: String,
            params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            archive(params.toBuilder().agentId(agentId).build(), requestOptions)

        /** @see archive */
        @MustBeClosed
        fun archive(
            agentId: String,
            params: BedrockAgentArchiveParams = BedrockAgentArchiveParams.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            archive(agentId, params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockAgentArchiveParams,
            requestOptions: RequestOptions = RequestOptions.none(),
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent>

        /** @see archive */
        @MustBeClosed
        fun archive(
            params: BedrockAgentArchiveParams
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> = archive(params, RequestOptions.none())

        /** @see archive */
        @MustBeClosed
        fun archive(
            agentId: String,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            archive(agentId, BedrockAgentArchiveParams.none(), requestOptions)
    }
}
