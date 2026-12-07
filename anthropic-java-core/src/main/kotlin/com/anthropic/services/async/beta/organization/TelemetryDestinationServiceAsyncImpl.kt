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
import com.anthropic.models.beta.organization.telemetrydestinations.BetaDeletedTelemetryDestination
import com.anthropic.models.beta.organization.telemetrydestinations.BetaTelemetryDestination
import com.anthropic.models.beta.organization.telemetrydestinations.BetaTelemetryDestinationTestResponse
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationCreateParams
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationDeleteParams
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationListPageAsync
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationListPageResponse
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationListParams
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationRetrieveParams
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationTestParams
import com.anthropic.models.beta.organization.telemetrydestinations.TelemetryDestinationUpdateParams
import com.anthropic.services.async.beta.organization.telemetrydestinations.WorkspaceServiceAsync
import com.anthropic.services.async.beta.organization.telemetrydestinations.WorkspaceServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class TelemetryDestinationServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : TelemetryDestinationServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "telemetry-destinations-2026-08-11").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val workspaces: WorkspaceServiceAsync by lazy {
        WorkspaceServiceAsyncImpl(clientOptions)
    }

    override fun withRawResponse(): TelemetryDestinationServiceAsync.WithRawResponse =
        withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): TelemetryDestinationServiceAsync =
        TelemetryDestinationServiceAsyncImpl(
            clientOptions.toBuilder().apply(modifier::accept).build()
        )

    override fun workspaces(): WorkspaceServiceAsync = workspaces

    override fun create(
        params: TelemetryDestinationCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaTelemetryDestination> =
        // post /v1/organizations/telemetry_destinations
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: TelemetryDestinationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaTelemetryDestination> =
        // get /v1/organizations/telemetry_destinations/{destination_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: TelemetryDestinationUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaTelemetryDestination> =
        // post /v1/organizations/telemetry_destinations/{destination_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: TelemetryDestinationListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestinationListPageAsync> =
        // get /v1/organizations/telemetry_destinations
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: TelemetryDestinationDeleteParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaDeletedTelemetryDestination> =
        // delete /v1/organizations/telemetry_destinations/{destination_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun test(
        params: TelemetryDestinationTestParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaTelemetryDestinationTestResponse> =
        // post /v1/organizations/telemetry_destinations/{destination_id}/test
        withRawResponse.testCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TelemetryDestinationServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val workspaces: WorkspaceServiceAsync.WithRawResponse by lazy {
            WorkspaceServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TelemetryDestinationServiceAsync.WithRawResponse =
            TelemetryDestinationServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun workspaces(): WorkspaceServiceAsync.WithRawResponse = workspaces

        private val createHandler: Handler<BetaTelemetryDestination> =
            jsonHandler<BetaTelemetryDestination>(clientOptions.jsonMapper)

        override fun create(
            params: TelemetryDestinationCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaTelemetryDestination>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: TelemetryDestinationCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaTelemetryDestination> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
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
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also {
                            client.recordCreatedId(
                                "anthropic.organization.telemetry_destination.id",
                                it._id(),
                            )
                        }
                }
            }
        }

        private val retrieveHandler: Handler<BetaTelemetryDestination> =
            jsonHandler<BetaTelemetryDestination>(clientOptions.jsonMapper)

        override fun retrieve(
            params: TelemetryDestinationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaTelemetryDestination>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: TelemetryDestinationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaTelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaTelemetryDestination> =
            jsonHandler<BetaTelemetryDestination>(clientOptions.jsonMapper)

        override fun update(
            params: TelemetryDestinationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaTelemetryDestination>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: TelemetryDestinationUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaTelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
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

        private val listHandler: Handler<TelemetryDestinationListPageResponse> =
            jsonHandler<TelemetryDestinationListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: TelemetryDestinationListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: TelemetryDestinationListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<TelemetryDestinationListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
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
                            TelemetryDestinationListPageAsync.builder()
                                .service(TelemetryDestinationServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaDeletedTelemetryDestination> =
            jsonHandler<BetaDeletedTelemetryDestination>(clientOptions.jsonMapper)

        override fun delete(
            params: TelemetryDestinationDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaDeletedTelemetryDestination>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: TelemetryDestinationDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaDeletedTelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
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

        private val testHandler: Handler<BetaTelemetryDestinationTestResponse> =
            jsonHandler<BetaTelemetryDestinationTestResponse>(clientOptions.jsonMapper)

        override fun test(
            params: TelemetryDestinationTestParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaTelemetryDestinationTestResponse>> =
            testCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun testCall(
            params: TelemetryDestinationTestParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaTelemetryDestinationTestResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
                    .addPathSegments("test")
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
                        .use { testHandler.handle(it) }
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
