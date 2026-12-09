package com.anthropic.services.blocking.beta.organization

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
import com.anthropic.models.beta.organization.connectorrequests.BetaConnectorRequest
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestApproveParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestDenyParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListPage
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListPageResponse
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestListParams
import com.anthropic.models.beta.organization.connectorrequests.ConnectorRequestRetrieveParams
import com.anthropic.services.blocking.beta.organization.connectorrequests.RequesterService
import com.anthropic.services.blocking.beta.organization.connectorrequests.RequesterServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ConnectorRequestServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ConnectorRequestService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-connectors-2026-09-16").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val requesters: RequesterService by lazy { RequesterServiceImpl(clientOptions) }

    override fun withRawResponse(): ConnectorRequestService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorRequestService =
        ConnectorRequestServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun requesters(): RequesterService = requesters

    override fun retrieve(
        params: ConnectorRequestRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaConnectorRequest =
        // get /v1/organizations/connector_requests/{directory_connector_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ConnectorRequestListParams,
        requestOptions: RequestOptions,
    ): ConnectorRequestListPage =
        // get /v1/organizations/connector_requests
        withRawResponse.listCall(params, requestOptions).read()

    override fun approve(
        params: ConnectorRequestApproveParams,
        requestOptions: RequestOptions,
    ): BetaConnectorRequest =
        // post /v1/organizations/connector_requests/{directory_connector_id}/approve
        withRawResponse.approveCall(params, requestOptions).read()

    override fun deny(
        params: ConnectorRequestDenyParams,
        requestOptions: RequestOptions,
    ): BetaConnectorRequest =
        // post /v1/organizations/connector_requests/{directory_connector_id}/deny
        withRawResponse.denyCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConnectorRequestService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val requesters: RequesterService.WithRawResponse by lazy {
            RequesterServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorRequestService.WithRawResponse =
            ConnectorRequestServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun requesters(): RequesterService.WithRawResponse = requesters

        private val retrieveHandler: Handler<BetaConnectorRequest> =
            jsonHandler<BetaConnectorRequest>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConnectorRequestRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnectorRequest> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ConnectorRequestRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaConnectorRequest> {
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

        private val listHandler: Handler<ConnectorRequestListPageResponse> =
            jsonHandler<ConnectorRequestListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConnectorRequestListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ConnectorRequestListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ConnectorRequestListParams,
            requestOptions: RequestOptions,
        ): HttpCall<ConnectorRequestListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connector_requests")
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
                            ConnectorRequestListPage.builder()
                                .service(ConnectorRequestServiceImpl(clientOptions))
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
        ): HttpResponseFor<BetaConnectorRequest> = approveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun approveCall(
            params: ConnectorRequestApproveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaConnectorRequest> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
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
        ): HttpResponseFor<BetaConnectorRequest> = denyCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun denyCall(
            params: ConnectorRequestDenyParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaConnectorRequest> {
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
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCall(client, request, requestOptions) { response ->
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
