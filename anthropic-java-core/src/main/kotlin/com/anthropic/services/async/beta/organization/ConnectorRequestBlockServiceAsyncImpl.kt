package com.anthropic.services.async.beta.organization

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
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaConnectorRequestBlock
import com.anthropic.models.beta.organization.connectorrequestblocks.BetaDeletedConnectorRequestBlock
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockDeleteParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockListPageAsync
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockListPageResponse
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockListParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockRetrieveParams
import com.anthropic.models.beta.organization.connectorrequestblocks.ConnectorRequestBlockSetParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ConnectorRequestBlockServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : ConnectorRequestBlockServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-connectors-2026-09-16").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): ConnectorRequestBlockServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): ConnectorRequestBlockServiceAsync =
        ConnectorRequestBlockServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun retrieve(
        params: ConnectorRequestBlockRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequestBlock> =
        // get /v1/organizations/connector_request_blocks/{directory_connector_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ConnectorRequestBlockListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConnectorRequestBlockListPageAsync> =
        // get /v1/organizations/connector_request_blocks
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: ConnectorRequestBlockDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaDeletedConnectorRequestBlock> =
        // delete /v1/organizations/connector_request_blocks/{directory_connector_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun set(
        params: ConnectorRequestBlockSetParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequestBlock> =
        // post /v1/organizations/connector_request_blocks/{directory_connector_id}
        withRawResponse.setCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConnectorRequestBlockServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorRequestBlockServiceAsync.WithRawResponse =
            ConnectorRequestBlockServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaConnectorRequestBlock> =
            jsonHandler<BetaConnectorRequestBlock>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConnectorRequestBlockRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ConnectorRequestBlockRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnectorRequestBlock> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_request_blocks")
                    .addPathParam("directoryConnectorId", params._pathParam(0))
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

        private val listHandler: Handler<ConnectorRequestBlockListPageResponse> =
            jsonHandler<ConnectorRequestBlockListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConnectorRequestBlockListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConnectorRequestBlockListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ConnectorRequestBlockListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<ConnectorRequestBlockListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_request_blocks")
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
                            ConnectorRequestBlockListPageAsync.builder()
                                .service(ConnectorRequestBlockServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaDeletedConnectorRequestBlock> =
            jsonHandler<BetaDeletedConnectorRequestBlock>(clientOptions.jsonMapper)

        override fun delete(
            params: ConnectorRequestBlockDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaDeletedConnectorRequestBlock>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: ConnectorRequestBlockDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaDeletedConnectorRequestBlock> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_request_blocks")
                    .addPathParam("directoryConnectorId", params._pathParam(0))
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

        private val setHandler: Handler<BetaConnectorRequestBlock> =
            jsonHandler<BetaConnectorRequestBlock>(clientOptions.jsonMapper)

        override fun set(
            params: ConnectorRequestBlockSetParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequestBlock>> =
            setCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun setCall(
            params: ConnectorRequestBlockSetParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnectorRequestBlock> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_request_blocks")
                    .addPathParam("directoryConnectorId", params._pathParam(0))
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
                        .use { setHandler.handle(it) }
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
