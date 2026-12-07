package com.anthropic.services.blocking.beta.organization.federation

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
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
import com.anthropic.models.beta.organization.federation.issuers.BetaFederationIssuer
import com.anthropic.models.beta.organization.federation.issuers.IssuerArchiveParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerCreateParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerListPage
import com.anthropic.models.beta.organization.federation.issuers.IssuerListPageResponse
import com.anthropic.models.beta.organization.federation.issuers.IssuerListParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerRetrieveParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class IssuerServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    IssuerService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): IssuerService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): IssuerService =
        IssuerServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: IssuerCreateParams,
        requestOptions: RequestOptions,
    ): BetaFederationIssuer =
        // post /v1/organizations/federation_issuers
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: IssuerRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaFederationIssuer =
        // get /v1/organizations/federation_issuers/{federation_issuer_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: IssuerUpdateParams,
        requestOptions: RequestOptions,
    ): BetaFederationIssuer =
        // post /v1/organizations/federation_issuers/{federation_issuer_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: IssuerListParams, requestOptions: RequestOptions): IssuerListPage =
        // get /v1/organizations/federation_issuers
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(
        params: IssuerArchiveParams,
        requestOptions: RequestOptions,
    ): BetaFederationIssuer =
        // post /v1/organizations/federation_issuers/{federation_issuer_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        IssuerService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IssuerService.WithRawResponse =
            IssuerServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun create(
            params: IssuerCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaFederationIssuer> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: IssuerCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaFederationIssuer> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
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
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also {
                            client.recordCreatedId(
                                "anthropic.organization.federation_issuer.id",
                                it._id(),
                            )
                        }
                }
            }
        }

        private val retrieveHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun retrieve(
            params: IssuerRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaFederationIssuer> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: IssuerRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaFederationIssuer> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("federationIssuerId", params.federationIssuerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
                    .addPathParam("federationIssuerId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun update(
            params: IssuerUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaFederationIssuer> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: IssuerUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaFederationIssuer> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("federationIssuerId", params.federationIssuerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
                    .addPathParam("federationIssuerId", params._pathParam(0))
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
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<IssuerListPageResponse> =
            jsonHandler<IssuerListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: IssuerListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<IssuerListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: IssuerListParams,
            requestOptions: RequestOptions,
        ): HttpCall<IssuerListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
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
                            IssuerListPage.builder()
                                .service(IssuerServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun archive(
            params: IssuerArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaFederationIssuer> = archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: IssuerArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaFederationIssuer> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("federationIssuerId", params.federationIssuerId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
                    .addPathParam("federationIssuerId", params._pathParam(0))
                    .addPathSegments("archive")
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
