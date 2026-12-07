package com.anthropic.services.blocking.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpCall
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.bedrock.agents.BedrockAgentArchiveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentCreateParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPage
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPageResponse
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentRetrieveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentUpdateParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgent
import com.anthropic.services.blocking.beta.bedrock.agents.BedrockVersionService
import com.anthropic.services.blocking.beta.bedrock.agents.BedrockVersionServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockAgentServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockAgentService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val versions: BedrockVersionService by lazy { BedrockVersionServiceImpl(clientOptions) }

    override fun withRawResponse(): BedrockAgentService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockAgentService =
        BedrockAgentServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun versions(): BedrockVersionService = versions

    override fun create(
        params: BedrockAgentCreateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockAgent =
        // post /v1/agents
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BedrockAgentRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockAgent =
        // get /v1/agents/{agent_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BedrockAgentUpdateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockAgent =
        // post /v1/agents/{agent_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: BedrockAgentListParams,
        requestOptions: RequestOptions,
    ): BedrockAgentListPage =
        // get /v1/agents
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(
        params: BedrockAgentArchiveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockAgent =
        // post /v1/agents/{agent_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockAgentService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val versions: BedrockVersionService.WithRawResponse by lazy {
            BedrockVersionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockAgentService.WithRawResponse =
            BedrockAgentServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun versions(): BedrockVersionService.WithRawResponse = versions

        private val createHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockAgentCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BedrockAgentCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockAgent> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also { client.recordCreatedId("gen_ai.agent.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockAgentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockAgentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockAgent> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("agentId", params.agentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .addPathParam("agentId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { retrieveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val updateHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockAgentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BedrockAgentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockAgent> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("agentId", params.agentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .addPathParam("agentId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<BedrockAgentListPageResponse> =
            jsonHandler<BedrockAgentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockAgentListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockAgentListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockAgentListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockAgentListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { listHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .let {
                            BedrockAgentListPage.builder()
                                .service(BedrockAgentServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockAgentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockAgent> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: BedrockAgentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockAgent> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("agentId", params.agentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .addPathParam("agentId", params._pathParam(0))
                    .addPathSegments("archive")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { archiveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }
    }
}
