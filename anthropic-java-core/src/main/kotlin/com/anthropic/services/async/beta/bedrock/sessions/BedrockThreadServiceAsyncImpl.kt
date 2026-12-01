package com.anthropic.services.async.beta.bedrock.sessions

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
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPageAsync
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPageResponse
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsBedrockSessionThread
import com.anthropic.services.async.beta.bedrock.sessions.threads.BedrockEventServiceAsync
import com.anthropic.services.async.beta.bedrock.sessions.threads.BedrockEventServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockThreadServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockThreadServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse: BedrockThreadServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val events: BedrockEventServiceAsync by lazy {
        BedrockEventServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockThreadServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockThreadServiceAsync =
        BedrockThreadServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun events(): BedrockEventServiceAsync = events

    override fun retrieve(
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        // get /v1/sessions/{session_id}/threads/{thread_id}
        withRawResponse().retrieve(params, requestOptions).thenParse()

    override fun list(
        params: BedrockThreadListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockThreadListPageAsync> =
        // get /v1/sessions/{session_id}/threads
        withRawResponse().list(params, requestOptions).thenParse()

    override fun archive(
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockSessionThread> =
        // post /v1/sessions/{session_id}/threads/{thread_id}/archive
        withRawResponse().archive(params, requestOptions).thenParse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockThreadServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val events: BedrockEventServiceAsync.WithRawResponse by lazy {
            BedrockEventServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockThreadServiceAsync.WithRawResponse =
            BedrockThreadServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun events(): BedrockEventServiceAsync.WithRawResponse = events

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockSessionThread> =
            jsonHandler<BetaManagedAgentsBedrockSessionThread>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("threadId", params.threadId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
                    .addPathSegments("threads")
                    .addPathParam("threadId", params._pathParam(1))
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

        private val listHandler: Handler<BedrockThreadListPageResponse> =
            jsonHandler<BedrockThreadListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockThreadListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockThreadListPageAsync>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("sessionId", params.sessionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
                    .addPathSegments("threads")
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
                                    BedrockThreadListPageAsync.builder()
                                        .service(BedrockThreadServiceAsyncImpl(clientOptions))
                                        .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                        .params(params)
                                        .response(it)
                                        .build()
                                }
                        }
                    }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsBedrockSessionThread> =
            jsonHandler<BetaManagedAgentsBedrockSessionThread>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockSessionThread>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("threadId", params.threadId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
                    .addPathParam("sessionId", params._pathParam(0))
                    .addPathSegments("threads")
                    .addPathParam("threadId", params._pathParam(1))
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
