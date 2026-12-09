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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.organization.connectors.BetaConnector
import com.anthropic.models.beta.organization.connectors.ConnectorListPageAsync
import com.anthropic.models.beta.organization.connectors.ConnectorListPageResponse
import com.anthropic.models.beta.organization.connectors.ConnectorListParams
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import com.anthropic.services.async.beta.organization.connectors.RbacRoleServiceAsync
import com.anthropic.services.async.beta.organization.connectors.RbacRoleServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ConnectorServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ConnectorServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-connectors-2026-09-16").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val rbacRoles: RbacRoleServiceAsync by lazy { RbacRoleServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): ConnectorServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorServiceAsync =
        ConnectorServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun rbacRoles(): RbacRoleServiceAsync = rbacRoles

    override fun retrieve(
        params: ConnectorRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaConnector> =
        // get /v1/organizations/connectors/{connector_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ConnectorListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ConnectorListPageAsync> =
        // get /v1/organizations/connectors
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConnectorServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val rbacRoles: RbacRoleServiceAsync.WithRawResponse by lazy {
            RbacRoleServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorServiceAsync.WithRawResponse =
            ConnectorServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun rbacRoles(): RbacRoleServiceAsync.WithRawResponse = rbacRoles

        private val retrieveHandler: Handler<BetaConnector> =
            jsonHandler<BetaConnector>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaConnector>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaConnector> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("connectorId", params.connectorId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connectors")
                    .addPathParam("connectorId", params._pathParam(0))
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

        private val listHandler: Handler<ConnectorListPageResponse> =
            jsonHandler<ConnectorListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConnectorListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ConnectorListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ConnectorListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<ConnectorListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connectors")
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
                            ConnectorListPageAsync.builder()
                                .service(ConnectorServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
