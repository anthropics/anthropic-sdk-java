package com.anthropic.services.blocking.beta.bedrock.memorystores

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
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryCreateParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListPage
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListPageResponse
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryListParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memories.BedrockMemoryUpdateParams
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsDeletedMemory
import com.anthropic.models.beta.memorystores.memories.BetaManagedAgentsMemory
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockMemoryServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockMemoryService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): BedrockMemoryService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryService =
        BedrockMemoryServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: BedrockMemoryCreateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsMemory =
        // post /v1/memory_stores/{memory_store_id}/memories
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BedrockMemoryRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsMemory =
        // get /v1/memory_stores/{memory_store_id}/memories/{memory_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BedrockMemoryUpdateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsMemory =
        // post /v1/memory_stores/{memory_store_id}/memories/{memory_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: BedrockMemoryListParams,
        requestOptions: RequestOptions,
    ): BedrockMemoryListPage =
        // get /v1/memory_stores/{memory_store_id}/memories
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: BedrockMemoryDeleteParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeletedMemory =
        // delete /v1/memory_stores/{memory_store_id}/memories/{memory_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockMemoryService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryService.WithRawResponse =
            BedrockMemoryServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaManagedAgentsMemory> =
            jsonHandler<BetaManagedAgentsMemory>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsMemory> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BedrockMemoryCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsMemory> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memories")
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
                        .also { client.recordCreatedId("gen_ai.memory.record.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsMemory> =
            jsonHandler<BetaManagedAgentsMemory>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsMemory> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockMemoryRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsMemory> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryId", params.memoryId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memories")
                    .addPathParam("memoryId", params._pathParam(1))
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

        private val updateHandler: Handler<BetaManagedAgentsMemory> =
            jsonHandler<BetaManagedAgentsMemory>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsMemory> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BedrockMemoryUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsMemory> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryId", params.memoryId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memories")
                    .addPathParam("memoryId", params._pathParam(1))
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

        private val listHandler: Handler<BedrockMemoryListPageResponse> =
            jsonHandler<BedrockMemoryListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockMemoryListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockMemoryListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockMemoryListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockMemoryListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memories")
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
                            BedrockMemoryListPage.builder()
                                .service(BedrockMemoryServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaManagedAgentsDeletedMemory> =
            jsonHandler<BetaManagedAgentsDeletedMemory>(clientOptions.jsonMapper)

        override fun delete(
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeletedMemory> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: BedrockMemoryDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeletedMemory> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryId", params.memoryId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memories")
                    .addPathParam("memoryId", params._pathParam(1))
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
    }
}
