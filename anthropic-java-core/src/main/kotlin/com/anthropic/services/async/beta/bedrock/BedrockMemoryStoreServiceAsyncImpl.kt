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
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreArchiveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreCreateParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPageAsync
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPageResponse
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreUpdateParams
import com.anthropic.models.beta.bedrock.memorystores.BetaManagedAgentsBedrockMemoryStore
import com.anthropic.models.beta.memorystores.BetaManagedAgentsDeletedMemoryStore
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryServiceAsync
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryServiceAsyncImpl
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryVersionServiceAsync
import com.anthropic.services.async.beta.bedrock.memorystores.BedrockMemoryVersionServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockMemoryStoreServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : BedrockMemoryStoreServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse: BedrockMemoryStoreServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    private val memories: BedrockMemoryServiceAsync by lazy {
        BedrockMemoryServiceAsyncImpl(clientOptions)
    }

    private val memoryVersions: BedrockMemoryVersionServiceAsync by lazy {
        BedrockMemoryVersionServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockMemoryStoreServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): BedrockMemoryStoreServiceAsync =
        BedrockMemoryStoreServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun memories(): BedrockMemoryServiceAsync = memories

    override fun memoryVersions(): BedrockMemoryVersionServiceAsync = memoryVersions

    override fun create(
        params: BedrockMemoryStoreCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        // post /v1/memory_stores
        withRawResponse().create(params, requestOptions).thenParse()

    override fun retrieve(
        params: BedrockMemoryStoreRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        // get /v1/memory_stores/{memory_store_id}
        withRawResponse().retrieve(params, requestOptions).thenParse()

    override fun update(
        params: BedrockMemoryStoreUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        // post /v1/memory_stores/{memory_store_id}
        withRawResponse().update(params, requestOptions).thenParse()

    override fun list(
        params: BedrockMemoryStoreListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BedrockMemoryStoreListPageAsync> =
        // get /v1/memory_stores
        withRawResponse().list(params, requestOptions).thenParse()

    override fun delete(
        params: BedrockMemoryStoreDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsDeletedMemoryStore> =
        // delete /v1/memory_stores/{memory_store_id}
        withRawResponse().delete(params, requestOptions).thenParse()

    override fun archive(
        params: BedrockMemoryStoreArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaManagedAgentsBedrockMemoryStore> =
        // post /v1/memory_stores/{memory_store_id}/archive
        withRawResponse().archive(params, requestOptions).thenParse()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockMemoryStoreServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val memories: BedrockMemoryServiceAsync.WithRawResponse by lazy {
            BedrockMemoryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val memoryVersions: BedrockMemoryVersionServiceAsync.WithRawResponse by lazy {
            BedrockMemoryVersionServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryStoreServiceAsync.WithRawResponse =
            BedrockMemoryStoreServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun memories(): BedrockMemoryServiceAsync.WithRawResponse = memories

        override fun memoryVersions(): BedrockMemoryVersionServiceAsync.WithRawResponse =
            memoryVersions

        private val createHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockMemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> {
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
                                .also { client.recordCreatedId("gen_ai.memory.store.id", it._id()) }
                        }
                    }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockMemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> {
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

        private val updateHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockMemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> {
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

        private val listHandler: Handler<BedrockMemoryStoreListPageResponse> =
            jsonHandler<BedrockMemoryStoreListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockMemoryStoreListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BedrockMemoryStoreListPageAsync>> {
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
                                    BedrockMemoryStoreListPageAsync.builder()
                                        .service(BedrockMemoryStoreServiceAsyncImpl(clientOptions))
                                        .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                        .params(params)
                                        .response(it)
                                        .build()
                                }
                        }
                    }
            }
        }

        private val deleteHandler: Handler<BetaManagedAgentsDeletedMemoryStore> =
            jsonHandler<BetaManagedAgentsDeletedMemoryStore>(clientOptions.jsonMapper)

        override fun delete(
            params: BedrockMemoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsDeletedMemoryStore>> {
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

        private val archiveHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockMemoryStoreArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaManagedAgentsBedrockMemoryStore>> {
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
