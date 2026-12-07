package com.anthropic.services.blocking.beta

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
import com.anthropic.models.beta.dreams.BetaDream
import com.anthropic.models.beta.dreams.DreamArchiveParams
import com.anthropic.models.beta.dreams.DreamCancelParams
import com.anthropic.models.beta.dreams.DreamCreateParams
import com.anthropic.models.beta.dreams.DreamListPage
import com.anthropic.models.beta.dreams.DreamListPageResponse
import com.anthropic.models.beta.dreams.DreamListParams
import com.anthropic.models.beta.dreams.DreamRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DreamServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    DreamService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "dreaming-2026-04-21").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): DreamService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DreamService =
        DreamServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(params: DreamCreateParams, requestOptions: RequestOptions): BetaDream =
        // post /v1/dreams
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(params: DreamRetrieveParams, requestOptions: RequestOptions): BetaDream =
        // get /v1/dreams/{dream_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(params: DreamListParams, requestOptions: RequestOptions): DreamListPage =
        // get /v1/dreams
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(params: DreamArchiveParams, requestOptions: RequestOptions): BetaDream =
        // post /v1/dreams/{dream_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    override fun cancel(params: DreamCancelParams, requestOptions: RequestOptions): BetaDream =
        // post /v1/dreams/{dream_id}/cancel
        withRawResponse.cancelCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DreamService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DreamService.WithRawResponse =
            DreamServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaDream> =
            jsonHandler<BetaDream>(clientOptions.jsonMapper)

        override fun create(
            params: DreamCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaDream> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: DreamCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaDream> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "dreams")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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
                        .also { client.recordCreatedId("anthropic.dream.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaDream> =
            jsonHandler<BetaDream>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DreamRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaDream> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: DreamRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaDream> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("dreamId", params.dreamId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "dreams")
                    .addPathParam("dreamId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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

        private val listHandler: Handler<DreamListPageResponse> =
            jsonHandler<DreamListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DreamListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DreamListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: DreamListParams,
            requestOptions: RequestOptions,
        ): HttpCall<DreamListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "dreams")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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
                            DreamListPage.builder()
                                .service(DreamServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaDream> =
            jsonHandler<BetaDream>(clientOptions.jsonMapper)

        override fun archive(
            params: DreamArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaDream> = archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: DreamArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaDream> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("dreamId", params.dreamId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "dreams")
                    .addPathParam("dreamId", params._pathParam(0))
                    .addPathSegments("archive")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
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

        private val cancelHandler: Handler<BetaDream> =
            jsonHandler<BetaDream>(clientOptions.jsonMapper)

        override fun cancel(
            params: DreamCancelParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaDream> = cancelCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun cancelCall(
            params: DreamCancelParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaDream> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("dreamId", params.dreamId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "dreams")
                    .addPathParam("dreamId", params._pathParam(0))
                    .addPathSegments("cancel")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { cancelHandler.handle(it) }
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
