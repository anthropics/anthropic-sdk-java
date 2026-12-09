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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.organization.connectors.BetaConnector
import com.anthropic.models.beta.organization.connectors.ConnectorListPage
import com.anthropic.models.beta.organization.connectors.ConnectorListPageResponse
import com.anthropic.models.beta.organization.connectors.ConnectorListParams
import com.anthropic.models.beta.organization.connectors.ConnectorRetrieveParams
import com.anthropic.services.blocking.beta.organization.connectors.RbacRoleService
import com.anthropic.services.blocking.beta.organization.connectors.RbacRoleServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ConnectorServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ConnectorService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-connectors-2026-09-16").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val rbacRoles: RbacRoleService by lazy { RbacRoleServiceImpl(clientOptions) }

    override fun withRawResponse(): ConnectorService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ConnectorService =
        ConnectorServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun rbacRoles(): RbacRoleService = rbacRoles

    override fun retrieve(
        params: ConnectorRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaConnector =
        // get /v1/organizations/connectors/{connector_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ConnectorListParams,
        requestOptions: RequestOptions,
    ): ConnectorListPage =
        // get /v1/organizations/connectors
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ConnectorService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val rbacRoles: RbacRoleService.WithRawResponse by lazy {
            RbacRoleServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ConnectorService.WithRawResponse =
            ConnectorServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun rbacRoles(): RbacRoleService.WithRawResponse = rbacRoles

        private val retrieveHandler: Handler<BetaConnector> =
            jsonHandler<BetaConnector>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaConnector> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ConnectorRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaConnector> {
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

        private val listHandler: Handler<ConnectorListPageResponse> =
            jsonHandler<ConnectorListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ConnectorListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ConnectorListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ConnectorListParams,
            requestOptions: RequestOptions,
        ): HttpCall<ConnectorListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "connectors")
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
                            ConnectorListPage.builder()
                                .service(ConnectorServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
