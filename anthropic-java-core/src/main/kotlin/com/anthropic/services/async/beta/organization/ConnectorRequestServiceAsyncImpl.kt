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
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequest
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestApproveParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestDenyParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListPageAsync
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListPageResponse
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestRetrieveParams
import com.anthropic.services.async.beta.organization.connectorrequests.RequesterServiceAsync
import com.anthropic.services.async.beta.organization.connectorrequests.RequesterServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ConnectorRequestServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : ConnectorRequestServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-connectors-2026-09-16").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val requesters: RequesterServiceAsync by lazy {
        RequesterServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): ConnectorRequestServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): ConnectorRequestServiceAsync =
        ConnectorRequestServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun requesters(): RequesterServiceAsync = requesters

    override fun retrieve(
        params: ConnectorRequestRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequest> =
        // get /v1/organizations/connector_requests/{directory_connector_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ConnectorRequestListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConnectorRequestListPageAsync> =
        // get /v1/organizations/connector_requests
        withRawResponse.listCall(params, requestOptions).read()

    override fun approve(
        params: ConnectorRequestApproveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequest> =
        // post /v1/organizations/connector_requests/{directory_connector_id}/approve
        withRawResponse.approveCall(params, requestOptions).read()

    override fun deny(
        params: ConnectorRequestDenyParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnectorRequest> =
        // post /v1/organizations/connector_requests/{directory_connector_id}/deny
        withRawResponse.denyCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConnectorRequestServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val requesters: RequesterServiceAsync.WithRawResponse by lazy {
            RequesterServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorRequestServiceAsync.WithRawResponse =
            ConnectorRequestServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun requesters(): RequesterServiceAsync.WithRawResponse = requesters

        private val retrieveHandler: Handler<BetaConnectorRequest> =
            jsonHandler<BetaConnectorRequest>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConnectorRequestRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequest>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ConnectorRequestRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnectorRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_requests")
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

        private val listHandler: Handler<ConnectorRequestListPageResponse> =
            jsonHandler<ConnectorRequestListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConnectorRequestListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConnectorRequestListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ConnectorRequestListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<ConnectorRequestListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_requests")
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
                            ConnectorRequestListPageAsync.builder()
                                .service(ConnectorRequestServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val approveHandler: Handler<BetaConnectorRequest> =
            jsonHandler<BetaConnectorRequest>(clientOptions.jsonMapper)

        override fun approve(
            params: ConnectorRequestApproveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequest>> =
            approveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun approveCall(
            params: ConnectorRequestApproveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnectorRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_requests")
                    .addPathParam("directoryConnectorId", params._pathParam(0))
                    .addPathSegments("approve")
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
                        .use { approveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val denyHandler: Handler<BetaConnectorRequest> =
            jsonHandler<BetaConnectorRequest>(clientOptions.jsonMapper)

        override fun deny(
            params: ConnectorRequestDenyParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnectorRequest>> =
            denyCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun denyCall(
            params: ConnectorRequestDenyParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnectorRequest> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("directoryConnectorId", params.directoryConnectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_requests")
                    .addPathParam("directoryConnectorId", params._pathParam(0))
                    .addPathSegments("deny")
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
                        .use { denyHandler.handle(it) }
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
