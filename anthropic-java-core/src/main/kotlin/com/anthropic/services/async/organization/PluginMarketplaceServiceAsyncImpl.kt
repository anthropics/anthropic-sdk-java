package com.anthropic.services.async.organization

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
import com.anthropic.core.http.multipartFormData
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplace
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceListPageAsync
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceListPageResponse
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceListParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceRetrieveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceUpdateParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateArchiveParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidateRepositoryParams
import com.anthropic.models.organization.pluginmarketplaces.PluginMarketplaceValidationReport
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class PluginMarketplaceServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : PluginMarketplaceServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): PluginMarketplaceServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): PluginMarketplaceServiceAsync =
        PluginMarketplaceServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: PluginMarketplaceRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<PluginMarketplace> =
        // get /v1/organizations/plugin_marketplaces/{marketplace_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: PluginMarketplaceUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<PluginMarketplace> =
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
    ): CompletableFuture<PluginMarketplaceValidationReport> =
        // post /v1/organizations/plugin_marketplaces/validate_archive
        withRawResponse.validateArchiveCall(params, requestOptions).read()

    override fun validateRepository(
        params: PluginMarketplaceValidateRepositoryParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<PluginMarketplaceValidationReport> =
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

        private val retrieveHandler: Handler<PluginMarketplace> =
            jsonHandler<PluginMarketplace>(clientOptions.jsonMapper)

        override fun retrieve(
            params: PluginMarketplaceRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PluginMarketplace>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: PluginMarketplaceRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<PluginMarketplace> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("marketplaceId", params.marketplaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugin_marketplaces")
                    .addPathParam("marketplaceId", params._pathParam(0))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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

        private val updateHandler: Handler<PluginMarketplace> =
            jsonHandler<PluginMarketplace>(clientOptions.jsonMapper)

        override fun update(
            params: PluginMarketplaceUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PluginMarketplace>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: PluginMarketplaceUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<PluginMarketplace> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("marketplaceId", params.marketplaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "plugin_marketplaces")
                    .addPathParam("marketplaceId", params._pathParam(0))
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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

        private val validateArchiveHandler: Handler<PluginMarketplaceValidationReport> =
            jsonHandler<PluginMarketplaceValidationReport>(clientOptions.jsonMapper)

        override fun validateArchive(
            params: PluginMarketplaceValidateArchiveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PluginMarketplaceValidationReport>> =
            validateArchiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun validateArchiveCall(
            params: PluginMarketplaceValidateArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<PluginMarketplaceValidationReport> {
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
                    .body(multipartFormData(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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

        private val validateRepositoryHandler: Handler<PluginMarketplaceValidationReport> =
            jsonHandler<PluginMarketplaceValidationReport>(clientOptions.jsonMapper)

        override fun validateRepository(
            params: PluginMarketplaceValidateRepositoryParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<PluginMarketplaceValidationReport>> =
            validateRepositoryCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun validateRepositoryCall(
            params: PluginMarketplaceValidateRepositoryParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<PluginMarketplaceValidationReport> {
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
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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
