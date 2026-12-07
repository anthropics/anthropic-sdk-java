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
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreArchiveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreCreateParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreDeleteParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPage
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListPageResponse
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreListParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.BedrockMemoryStoreUpdateParams
import com.anthropic.models.beta.bedrock.memorystores.BetaManagedAgentsBedrockMemoryStore
import com.anthropic.models.beta.memorystores.BetaManagedAgentsDeletedMemoryStore
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryService
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryServiceImpl
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryVersionService
import com.anthropic.services.blocking.beta.bedrock.memorystores.BedrockMemoryVersionServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockMemoryStoreServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockMemoryStoreService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val memories: BedrockMemoryService by lazy { BedrockMemoryServiceImpl(clientOptions) }

    private val memoryVersions: BedrockMemoryVersionService by lazy {
        BedrockMemoryVersionServiceImpl(clientOptions)
    }

    override fun withRawResponse(): BedrockMemoryStoreService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockMemoryStoreService =
        BedrockMemoryStoreServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun memories(): BedrockMemoryService = memories

    override fun memoryVersions(): BedrockMemoryVersionService = memoryVersions

    override fun create(
        params: BedrockMemoryStoreCreateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        // post /v1/memory_stores
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BedrockMemoryStoreRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        // get /v1/memory_stores/{memory_store_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BedrockMemoryStoreUpdateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        // post /v1/memory_stores/{memory_store_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: BedrockMemoryStoreListParams,
        requestOptions: RequestOptions,
    ): BedrockMemoryStoreListPage =
        // get /v1/memory_stores
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: BedrockMemoryStoreDeleteParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeletedMemoryStore =
        // delete /v1/memory_stores/{memory_store_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun archive(
        params: BedrockMemoryStoreArchiveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryStore =
        // post /v1/memory_stores/{memory_store_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockMemoryStoreService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val memories: BedrockMemoryService.WithRawResponse by lazy {
            BedrockMemoryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val memoryVersions: BedrockMemoryVersionService.WithRawResponse by lazy {
            BedrockMemoryVersionServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryStoreService.WithRawResponse =
            BedrockMemoryStoreServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun memories(): BedrockMemoryService.WithRawResponse = memories

        override fun memoryVersions(): BedrockMemoryVersionService.WithRawResponse = memoryVersions

        private val createHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun create(
            params: BedrockMemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BedrockMemoryStoreCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryStore> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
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
                        .also { client.recordCreatedId("gen_ai.memory.store.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockMemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockMemoryStoreRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryStore> {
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

        private val updateHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun update(
            params: BedrockMemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BedrockMemoryStoreUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryStore> {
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

        private val listHandler: Handler<BedrockMemoryStoreListPageResponse> =
            jsonHandler<BedrockMemoryStoreListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockMemoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockMemoryStoreListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockMemoryStoreListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockMemoryStoreListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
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
                            BedrockMemoryStoreListPage.builder()
                                .service(BedrockMemoryStoreServiceImpl(clientOptions))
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
            params: BedrockMemoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeletedMemoryStore> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: BedrockMemoryStoreDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeletedMemoryStore> {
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

        private val archiveHandler: Handler<BetaManagedAgentsBedrockMemoryStore> =
            jsonHandler<BetaManagedAgentsBedrockMemoryStore>(clientOptions.jsonMapper)

        override fun archive(
            params: BedrockMemoryStoreArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryStore> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: BedrockMemoryStoreArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryStore> {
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
