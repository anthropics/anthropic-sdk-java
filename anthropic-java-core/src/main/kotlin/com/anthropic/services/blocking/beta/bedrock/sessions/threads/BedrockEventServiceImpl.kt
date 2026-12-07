package com.anthropic.services.blocking.beta.bedrock.sessions.threads

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.handlers.mapJson
import com.anthropic.core.handlers.sseHandler
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpCall
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.StreamResponse
import com.anthropic.core.http.map
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.opentelemetry.traceApiCall
import com.anthropic.core.prepare
import com.anthropic.models.beta.bedrock.sessions.threads.BetaManagedAgentsStreamBedrockSessionThreadEvents
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListPage
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListPageResponse
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventListParams
import com.anthropic.models.beta.bedrock.sessions.threads.events.BedrockEventStreamParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockEventServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockEventService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): BedrockEventService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockEventService =
        BedrockEventServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: BedrockEventListParams,
        requestOptions: RequestOptions,
    ): BedrockEventListPage =
        // get /v1/sessions/{session_id}/threads/{thread_id}/events
        withRawResponse.listCall(params, requestOptions).read()

    override fun streamStreaming(
        params: BedrockEventStreamParams,
        requestOptions: RequestOptions,
    ): StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents> =
        // get /v1/sessions/{session_id}/threads/{thread_id}/stream
        withRawResponse().streamStreaming(params, requestOptions).parse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockEventService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockEventService.WithRawResponse =
            BedrockEventServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<BedrockEventListPageResponse> =
            jsonHandler<BedrockEventListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockEventListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockEventListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockEventListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockEventListPage> {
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
                    .addPathSegments("events")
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
                            BedrockEventListPage.builder()
                                .service(BedrockEventServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val streamStreamingHandler:
            Handler<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>> =
            sseHandler(clientOptions.jsonMapper)
                .mapJson<BetaManagedAgentsStreamBedrockSessionThreadEvents>()

        override fun streamStreaming(
            params: BedrockEventStreamParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<StreamResponse<BetaManagedAgentsStreamBedrockSessionThreadEvents>> {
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
                    .addPathSegments("stream")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .putHeader("Accept", "text/event-stream")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            return traceApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
                errorHandler.handle(response).parseable {
                    response
                        .let { streamStreamingHandler.handle(it) }
                        .let { streamResponse ->
                            if (requestOptions.responseValidation().get()) {
                                streamResponse.map { it.validate() }
                            } else {
                                streamResponse
                            }
                        }
                }
            }
        }
    }
}
