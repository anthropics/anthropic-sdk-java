package com.anthropic.services.async.beta.organization.federation

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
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
import com.anthropic.models.beta.organization.federation.issuers.BetaFederationIssuer
import com.anthropic.models.beta.organization.federation.issuers.IssuerArchiveParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerCreateParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerListPageAsync
import com.anthropic.models.beta.organization.federation.issuers.IssuerListPageResponse
import com.anthropic.models.beta.organization.federation.issuers.IssuerListParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerRetrieveParams
import com.anthropic.models.beta.organization.federation.issuers.IssuerUpdateParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class IssuerServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    IssuerServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): IssuerServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): IssuerServiceAsync =
        IssuerServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: IssuerCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaFederationIssuer> =
        // post /v1/organizations/federation_issuers
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: IssuerRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaFederationIssuer> =
        // get /v1/organizations/federation_issuers/{federation_issuer_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: IssuerUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaFederationIssuer> =
        // post /v1/organizations/federation_issuers/{federation_issuer_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: IssuerListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<IssuerListPageAsync> =
        // get /v1/organizations/federation_issuers
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(
        params: IssuerArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaFederationIssuer> =
        // post /v1/organizations/federation_issuers/{federation_issuer_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        IssuerServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IssuerServiceAsync.WithRawResponse =
            IssuerServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun create(
            params: IssuerCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaFederationIssuer>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: IssuerCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaFederationIssuer> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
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
        ): CompletableFuture<HttpResponseFor<BetaFederationIssuer>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: IssuerRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaFederationIssuer> {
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

        private val updateHandler: Handler<BetaFederationIssuer> =
            jsonHandler<BetaFederationIssuer>(clientOptions.jsonMapper)

        override fun update(
            params: IssuerUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaFederationIssuer>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: IssuerUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaFederationIssuer> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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
        ): CompletableFuture<HttpResponseFor<IssuerListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: IssuerListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<IssuerListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "federation_issuers")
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
                            IssuerListPageAsync.builder()
                                .service(IssuerServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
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
        ): CompletableFuture<HttpResponseFor<BetaFederationIssuer>> =
            archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: IssuerArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaFederationIssuer> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            val client = ApiCallClient(clientOptions, params)
            return HttpCallAsync(client, request, requestOptions) { response ->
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
