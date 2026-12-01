package com.anthropic.services.async.beta.bedrock

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.thenParse
import com.anthropic.core.opentelemetry.traceApiCallAsync
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.bedrock.agents.BedrockAgentArchiveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentCreateParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPageAsync
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListPageResponse
import com.anthropic.models.beta.bedrock.agents.BedrockAgentListParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentRetrieveParams
import com.anthropic.models.beta.bedrock.agents.BedrockAgentUpdateParams
import com.anthropic.models.beta.bedrock.agents.BetaManagedAgentsBedrockAgent
import com.anthropic.services.async.beta.bedrock.agents.BedrockVersionServiceAsync
import com.anthropic.services.async.beta.bedrock.agents.BedrockVersionServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockAgentServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockAgentServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse: BedrockAgentServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val versions: BedrockVersionServiceAsync by lazy {
        BedrockVersionServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockAgentServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockAgentServiceAsync =
        BedrockAgentServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun versions(): BedrockVersionServiceAsync = versions

    override fun create(
        params: BedrockAgentCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        // post /v1/agents
        withRawResponse().create(params, requestOptions).thenParse()

    override fun retrieve(
        params: BedrockAgentRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        // get /v1/agents/{agent_id}
        withRawResponse().retrieve(params, requestOptions).thenParse()

    override fun update(
        params: BedrockAgentUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        // post /v1/agents/{agent_id}
        withRawResponse().update(params, requestOptions).thenParse()

    override fun list(
        params: BedrockAgentListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockAgentListPageAsync> =
        // get /v1/agents
        withRawResponse().list(params, requestOptions).thenParse()

    override fun archive(
        params: BedrockAgentArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockAgent> =
        // post /v1/agents/{agent_id}/archive
        withRawResponse().archive(params, requestOptions).thenParse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockAgentServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val versions: BedrockVersionServiceAsync.WithRawResponse by lazy {
            BedrockVersionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockAgentServiceAsync.WithRawResponse =
            BedrockAgentServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun versions(): BedrockVersionServiceAsync.WithRawResponse = versions

        private val createHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockAgentCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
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
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockAgentRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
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
        }

        private val updateHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockAgentUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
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
        }

        private val listHandler: Handler<BedrockAgentListPageResponse> =
            jsonHandler<BedrockAgentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockAgentListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockAgentListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
                        errorHandler.handle(response).parseable {
                            response
                                .use { listHandler.handle(it) }
                                .also {
                                    if (requestOptions.responseValidation().get()) {
                                        it.validate()
                                    }
                                }
                                .let {
                                    BedrockAgentListPageAsync.builder()
                                        .service(BedrockAgentServiceAsyncImpl(clientOptions))
                                        .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                        .params(params)
                                        .response(it)
                                        .build()
                                }
                        }
                    }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsBedrockAgent> =
            jsonHandler<BetaManagedAgentsBedrockAgent>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockAgentArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockAgent>> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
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
}
