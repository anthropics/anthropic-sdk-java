package com.anthropic.services.blocking.beta.bedrock.sessions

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
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadArchiveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPage
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListPageResponse
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadListParams
import com.anthropic.models.beta.bedrock.sessions.threads.BedrockThreadRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsBedrockSessionThread
import com.anthropic.services.blocking.beta.bedrock.sessions.threads.BedrockEventService
import com.anthropic.services.blocking.beta.bedrock.sessions.threads.BedrockEventServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockThreadServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockThreadService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val events: BedrockEventService by lazy { BedrockEventServiceImpl(clientOptions) }

    override fun withRawResponse(): BedrockThreadService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockThreadService =
        BedrockThreadServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun events(): BedrockEventService = events

    override fun retrieve(
        params: BedrockThreadRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSessionThread =
        // get /v1/sessions/{session_id}/threads/{thread_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: BedrockThreadListParams,
        requestOptions: RequestOptions,
    ): BedrockThreadListPage =
        // get /v1/sessions/{session_id}/threads
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(
        params: BedrockThreadArchiveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSessionThread =
        // post /v1/sessions/{session_id}/threads/{thread_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockThreadService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val events: BedrockEventService.WithRawResponse by lazy {
            BedrockEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockThreadService.WithRawResponse =
            BedrockThreadServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun events(): BedrockEventService.WithRawResponse = events

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockSessionThread> =
            jsonHandler<BetaManagedAgentsBedrockSessionThread>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockThreadRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSessionThread> {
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

        private val listHandler: Handler<BedrockThreadListPageResponse> =
            jsonHandler<BedrockThreadListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockThreadListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockThreadListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockThreadListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockThreadListPage> {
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
                            BedrockThreadListPage.builder()
                                .service(BedrockThreadServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsBedrockSessionThread> =
            jsonHandler<BetaManagedAgentsBedrockSessionThread>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSessionThread> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: BedrockThreadArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSessionThread> {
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
