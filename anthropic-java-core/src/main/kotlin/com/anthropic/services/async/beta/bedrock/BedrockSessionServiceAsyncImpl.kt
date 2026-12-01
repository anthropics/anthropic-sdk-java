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
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionArchiveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionCreateParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionDeleteParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPageAsync
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPageResponse
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionUpdateParams
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSession
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeletedSession
import com.anthropic.services.async.beta.bedrock.sessions.BedrockEventServiceAsync
import com.anthropic.services.async.beta.bedrock.sessions.BedrockEventServiceAsyncImpl
import com.anthropic.services.async.beta.bedrock.sessions.BedrockThreadServiceAsync
import com.anthropic.services.async.beta.bedrock.sessions.BedrockThreadServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockSessionServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : BedrockSessionServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse: BedrockSessionServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val events: BedrockEventServiceAsync by lazy {
        BedrockEventServiceAsyncImpl(clientOptions)
    }

    private val threads: BedrockThreadServiceAsync by lazy {
        BedrockThreadServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockSessionServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): BedrockSessionServiceAsync =
        BedrockSessionServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun events(): BedrockEventServiceAsync = events

    override fun threads(): BedrockThreadServiceAsync = threads

    override fun create(
        params: BedrockSessionCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        // post /v1/sessions
        withRawResponse().create(params, requestOptions).thenParse()

    override fun retrieve(
        params: BedrockSessionRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        // get /v1/sessions/{session_id}
        withRawResponse().retrieve(params, requestOptions).thenParse()

    override fun update(
        params: BedrockSessionUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        // post /v1/sessions/{session_id}
        withRawResponse().update(params, requestOptions).thenParse()

    override fun list(
        params: BedrockSessionListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockSessionListPageAsync> =
        // get /v1/sessions
        withRawResponse().list(params, requestOptions).thenParse()

    override fun delete(
        params: BedrockSessionDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsDeletedSession> =
        // delete /v1/sessions/{session_id}
        withRawResponse().delete(params, requestOptions).thenParse()

    override fun archive(
        params: BedrockSessionArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSession> =
        // post /v1/sessions/{session_id}/archive
        withRawResponse().archive(params, requestOptions).thenParse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockSessionServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val events: BedrockEventServiceAsync.WithRawResponse by lazy {
            BedrockEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: BedrockThreadServiceAsync.WithRawResponse by lazy {
            BedrockThreadServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockSessionServiceAsync.WithRawResponse =
            BedrockSessionServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun events(): BedrockEventServiceAsync.WithRawResponse = events

        override fun threads(): BedrockThreadServiceAsync.WithRawResponse = threads

        private val createHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockSessionCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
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
                                .also { client.recordCreatedId("anthropic.session.id", it._id()) }
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockSessionRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sessionId", params.sessionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockSessionUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sessionId", params.sessionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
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

        private val listHandler: Handler<BedrockSessionListPageResponse> =
            jsonHandler<BedrockSessionListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockSessionListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockSessionListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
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
                                    BedrockSessionListPageAsync.builder()
                                        .service(BedrockSessionServiceAsyncImpl(clientOptions))
                                        .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                        .params(params)
                                        .response(it)
                                        .build()
                                }
                        }
                    }
            }
        }

        private val deleteHandler: Handler<BetaManagedAgentsDeletedSession> =
            jsonHandler<BetaManagedAgentsDeletedSession>(clientOptions.jsonMapper)

        override fun delete(
            params: BedrockSessionDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedSession>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sessionId", params.sessionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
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
                                .use { deleteHandler.handle(it) }
                                .also {
                                    if (requestOptions.responseValidation().get()) {
                                        it.validate()
                                    }
                                }
                        }
                    }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockSessionArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSession>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sessionId", params.sessionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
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
