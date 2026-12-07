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
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListPage
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListPageResponse
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionListParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRedactParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BedrockMemoryVersionRetrieveParams
import com.anthropic.models.beta.bedrock.memorystores.memoryversions.BetaManagedAgentsBedrockMemoryVersion
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockMemoryVersionServiceImpl
internal constructor(private val clientOptions: ClientOptions) : BedrockMemoryVersionService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): BedrockMemoryVersionService.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): BedrockMemoryVersionService =
        BedrockMemoryVersionServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: BedrockMemoryVersionRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryVersion =
        // get /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: BedrockMemoryVersionListParams,
        requestOptions: RequestOptions,
    ): BedrockMemoryVersionListPage =
        // get /v1/memory_stores/{memory_store_id}/memory_versions
        withRawResponse.listCall(params, requestOptions).read()

    override fun redact(
        params: BedrockMemoryVersionRedactParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsBedrockMemoryVersion =
        // post /v1/memory_stores/{memory_store_id}/memory_versions/{memory_version_id}/redact
        withRawResponse.redactCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockMemoryVersionService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockMemoryVersionService.WithRawResponse =
            BedrockMemoryVersionServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaManagedAgentsBedrockMemoryVersion> =
            jsonHandler<BetaManagedAgentsBedrockMemoryVersion>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BedrockMemoryVersionRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryVersion> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryVersionId", params.memoryVersionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memory_versions")
                    .addPathParam("memoryVersionId", params._pathParam(1))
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

        private val listHandler: Handler<BedrockMemoryVersionListPageResponse> =
            jsonHandler<BedrockMemoryVersionListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockMemoryVersionListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockMemoryVersionListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockMemoryVersionListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockMemoryVersionListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryStoreId", params.memoryStoreId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memory_versions")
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
                            BedrockMemoryVersionListPage.builder()
                                .service(BedrockMemoryVersionServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val redactHandler: Handler<BetaManagedAgentsBedrockMemoryVersion> =
            jsonHandler<BetaManagedAgentsBedrockMemoryVersion>(clientOptions.jsonMapper)

        override fun redact(
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsBedrockMemoryVersion> =
            redactCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun redactCall(
            params: BedrockMemoryVersionRedactParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsBedrockMemoryVersion> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("memoryVersionId", params.memoryVersionId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "memory_stores")
                    .addPathParam("memoryStoreId", params._pathParam(0))
                    .addPathSegments("memory_versions")
                    .addPathParam("memoryVersionId", params._pathParam(1))
                    .addPathSegments("redact")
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
                        .use { redactHandler.handle(it) }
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
