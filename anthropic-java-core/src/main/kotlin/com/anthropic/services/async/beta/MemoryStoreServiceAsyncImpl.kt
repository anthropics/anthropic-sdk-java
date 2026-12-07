package com.anthropic.services.async.beta

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpCallAsync
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.json
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.memorystores.BetaManagedAgentsDeletedMemoryStore
import com.anthropic.models.beta.memorystores.BetaManagedAgentsMemoryStore
import com.anthropic.models.beta.memorystores.MemoryStoreArchiveParams
import com.anthropic.models.beta.memorystores.MemoryStoreCreateParams
import com.anthropic.models.beta.memorystores.MemoryStoreDeleteParams
import com.anthropic.models.beta.memorystores.MemoryStoreListPageAsync
import com.anthropic.models.beta.memorystores.MemoryStoreListPageResponse
import com.anthropic.models.beta.memorystores.MemoryStoreListParams
import com.anthropic.models.beta.memorystores.MemoryStoreRetrieveParams
import com.anthropic.models.beta.memorystores.MemoryStoreUpdateParams
import com.anthropic.services.async.beta.memorystores.MemoryServiceAsync
import com.anthropic.services.async.beta.memorystores.MemoryServiceAsyncImpl
import com.anthropic.services.async.beta.memorystores.MemoryVersionServiceAsync
import com.anthropic.services.async.beta.memorystores.MemoryVersionServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class MemoryStoreServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    MemoryStoreServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "agent-memory-2026-07-22").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val memories: MemoryServiceAsync by lazy { MemoryServiceAsyncImpl(clientOptions) }

    private val memoryVersions: MemoryVersionServiceAsync by lazy {
        MemoryVersionServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): MemoryStoreServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemoryStoreServiceAsync =
        MemoryStoreServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun memories(): MemoryServiceAsync = memories

    override fun memoryVersions(): MemoryVersionServiceAsync = memoryVersions

    override fun create(
        params: MemoryStoreCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsMemoryStore> =
        // post /v1/memory_stores
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: MemoryStoreRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsMemoryStore> =
        // get /v1/memory_stores/{memory_store_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: MemoryStoreUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsMemoryStore> =
        // post /v1/memory_stores/{memory_store_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: MemoryStoreListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<MemoryStoreListPageAsync> =
        // get /v1/memory_stores
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: MemoryStoreDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        // delete /v1/memory_stores/{memory_store_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun archive(
        params: MemoryStoreArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsMemoryStore> =
        // post /v1/memory_stores/{memory_store_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MemoryStoreServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val memories: MemoryServiceAsync.WithRawResponse by lazy {
            MemoryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val memoryVersions: MemoryVersionServiceAsync.WithRawResponse by lazy {
            MemoryVersionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemoryStoreServiceAsync.WithRawResponse =
            MemoryStoreServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun memories(): MemoryServiceAsync.WithRawResponse = memories

        override fun memoryVersions(): MemoryVersionServiceAsync.WithRawResponse = memoryVersions

        private val createHandler: Handler<BetaManagedAgentsMemoryStore> =
            jsonHandler<BetaManagedAgentsMemoryStore>(clientOptions.jsonMapper)

        override fun create(
            params: MemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemoryStore>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: MemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaManagedAgentsMemoryStore> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also { client.recordCreatedId("gen_ai.memory.store.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsMemoryStore> =
            jsonHandler<BetaManagedAgentsMemoryStore>(clientOptions.jsonMapper)

        override fun retrieve(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemoryStore>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: MemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaManagedAgentsMemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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

        private val updateHandler: Handler<BetaManagedAgentsMemoryStore> =
            jsonHandler<BetaManagedAgentsMemoryStore>(clientOptions.jsonMapper)

        override fun update(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemoryStore>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: MemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaManagedAgentsMemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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

        private val listHandler: Handler<MemoryStoreListPageResponse> =
            jsonHandler<MemoryStoreListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: MemoryStoreListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<MemoryStoreListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: MemoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<MemoryStoreListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
                errorHandler.handle(response).parseable {
                    response
                        .use { listHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .let {
                            MemoryStoreListPageAsync.builder()
                                .service(MemoryStoreServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaManagedAgentsDeletedMemoryStore> =
            jsonHandler<BetaManagedAgentsDeletedMemoryStore>(clientOptions.jsonMapper)

        override fun delete(
            params: MemoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: MemoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaManagedAgentsDeletedMemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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

        private val archiveHandler: Handler<BetaManagedAgentsMemoryStore> =
            jsonHandler<BetaManagedAgentsMemoryStore>(clientOptions.jsonMapper)

        override fun archive(
            params: MemoryStoreArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsMemoryStore>> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: MemoryStoreArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaManagedAgentsMemoryStore> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("archive")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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
