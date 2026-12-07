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
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionArchiveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionCreateParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionDeleteParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPage
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListPageResponse
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionListParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionRetrieveParams
import com.anthropic.models.beta.bedrock.sessions.BedrockSessionUpdateParams
import com.anthropic.models.beta.bedrock.sessions.BetaManagedAgentsBedrockSession
import com.anthropic.models.beta.sessions.BetaManagedAgentsDeletedSession
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockEventService
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockEventServiceImpl
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockThreadService
import com.anthropic.services.blocking.beta.bedrock.sessions.BedrockThreadServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockSessionServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockSessionService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val events: BedrockEventService by lazy { BedrockEventServiceImpl(clientOptions) }

    private val threads: BedrockThreadService by lazy { BedrockThreadServiceImpl(clientOptions) }

    override fun withRawResponse(): BedrockSessionService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockSessionService =
        BedrockSessionServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun events(): BedrockEventService = events

    override fun threads(): BedrockThreadService = threads

    override fun create(
        params: BedrockSessionCreateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        // post /v1/sessions
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BedrockSessionRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        // get /v1/sessions/{session_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BedrockSessionUpdateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        // post /v1/sessions/{session_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: BedrockSessionListParams,
        requestOptions: RequestOptions,
    ): BedrockSessionListPage =
        // get /v1/sessions
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: BedrockSessionDeleteParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeletedSession =
        // delete /v1/sessions/{session_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun archive(
        params: BedrockSessionArchiveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockSession =
        // post /v1/sessions/{session_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockSessionService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val events: BedrockEventService.WithRawResponse by lazy {
            BedrockEventServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val threads: BedrockThreadService.WithRawResponse by lazy {
            BedrockThreadServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockSessionService.WithRawResponse =
            BedrockSessionServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun events(): BedrockEventService.WithRawResponse = events

        override fun threads(): BedrockThreadService.WithRawResponse = threads

        private val createHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockSessionCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BedrockSessionCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSession> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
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
                        .also { client.recordCreatedId("anthropic.session.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockSessionRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockSessionRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSession> {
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

        private val updateHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockSessionUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BedrockSessionUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSession> {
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

        private val listHandler: Handler<BedrockSessionListPageResponse> =
            jsonHandler<BedrockSessionListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockSessionListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockSessionListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockSessionListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockSessionListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "sessions")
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
                            BedrockSessionListPage.builder()
                                .service(BedrockSessionServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaManagedAgentsDeletedSession> =
            jsonHandler<BetaManagedAgentsDeletedSession>(clientOptions.jsonMapper)

        override fun delete(
            params: BedrockSessionDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeletedSession> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: BedrockSessionDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeletedSession> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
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

        private val archiveHandler: Handler<BetaManagedAgentsBedrockSession> =
            jsonHandler<BetaManagedAgentsBedrockSession>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockSessionArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockSession> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: BedrockSessionArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockSession> {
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
