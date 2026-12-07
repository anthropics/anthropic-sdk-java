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
import com.anthropic.core.http.multipartFormData
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.organization.pluginmarketplaces.BetaPluginMarketplace
import com.anthropic.models.beta.organization.pluginmarketplaces.BetaPluginMarketplaceValidationReport
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceListPageAsync
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceListPageResponse
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceListParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceRetrieveParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceUpdateParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceValidateArchiveParams
import com.anthropic.models.beta.organization.pluginmarketplaces.PluginMarketplaceValidateRepositoryParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class PluginMarketplaceServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : PluginMarketplaceServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-plugins-2026-09-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): PluginMarketplaceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): PluginMarketplaceServiceAsync =
        PluginMarketplaceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: PluginMarketplaceRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaPluginMarketplace> =
        // get /v1/organizations/plugin_marketplaces/{marketplace_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: PluginMarketplaceUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaPluginMarketplace> =
        // post /v1/organizations/plugin_marketplaces/{marketplace_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: PluginMarketplaceListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<PluginMarketplaceListPageAsync> =
        // get /v1/organizations/plugin_marketplaces
        withRawResponse.listCall(params, requestOptions).read()

    override fun validateArchive(
        params: PluginMarketplaceValidateArchiveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaPluginMarketplaceValidationReport> =
        // post /v1/organizations/plugin_marketplaces/validate_archive
        withRawResponse.validateArchiveCall(params, requestOptions).read()

    override fun validateRepository(
        params: PluginMarketplaceValidateRepositoryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaPluginMarketplaceValidationReport> =
        // post /v1/organizations/plugin_marketplaces/validate_repository
        withRawResponse.validateRepositoryCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        PluginMarketplaceServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): PluginMarketplaceServiceAsync.WithRawResponse =
            PluginMarketplaceServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaPluginMarketplace> =
            jsonHandler<BetaPluginMarketplace>(clientOptions.jsonMapper)

        override fun retrieve(
            params: PluginMarketplaceRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaPluginMarketplace>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: PluginMarketplaceRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaPluginMarketplace> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("marketplaceId", params.marketplaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugin_marketplaces")
                    .addPathParam("marketplaceId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaPluginMarketplace> =
            jsonHandler<BetaPluginMarketplace>(clientOptions.jsonMapper)

        override fun update(
            params: PluginMarketplaceUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaPluginMarketplace>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: PluginMarketplaceUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaPluginMarketplace> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("marketplaceId", params.marketplaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugin_marketplaces")
                    .addPathParam("marketplaceId", params._pathParam(0))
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
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<PluginMarketplaceListPageResponse> =
            jsonHandler<PluginMarketplaceListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: PluginMarketplaceListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PluginMarketplaceListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: PluginMarketplaceListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<PluginMarketplaceListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugin_marketplaces")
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
                            PluginMarketplaceListPageAsync.builder()
                                .service(PluginMarketplaceServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val validateArchiveHandler: Handler<BetaPluginMarketplaceValidationReport> =
            jsonHandler<BetaPluginMarketplaceValidationReport>(clientOptions.jsonMapper)

        override fun validateArchive(
            params: PluginMarketplaceValidateArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaPluginMarketplaceValidationReport>> =
            validateArchiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun validateArchiveCall(
            params: PluginMarketplaceValidateArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaPluginMarketplaceValidationReport> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "organizations",
                        "plugin_marketplaces",
                        "validate_archive",
                    )
                    .putAllHeaders(DEFAULT_HEADERS)
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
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
                        .use { validateArchiveHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val validateRepositoryHandler: Handler<BetaPluginMarketplaceValidationReport> =
            jsonHandler<BetaPluginMarketplaceValidationReport>(clientOptions.jsonMapper)

        override fun validateRepository(
            params: PluginMarketplaceValidateRepositoryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaPluginMarketplaceValidationReport>> =
            validateRepositoryCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun validateRepositoryCall(
            params: PluginMarketplaceValidateRepositoryParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaPluginMarketplaceValidationReport> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments(
                        "v1",
                        "organizations",
                        "plugin_marketplaces",
                        "validate_repository",
                    )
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
                        .use { validateRepositoryHandler.handle(it) }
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
