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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.organization.telemetrydestinations.DeletedTelemetryDestination
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestination
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationCreateParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationDeleteParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationListPageAsync
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationListPageResponse
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationListParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationRetrieveParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationTestParams
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationTestResponse
import com.anthropic.models.organization.telemetrydestinations.TelemetryDestinationUpdateParams
import com.anthropic.services.async.organization.telemetrydestinations.WorkspaceServiceAsync
import com.anthropic.services.async.organization.telemetrydestinations.WorkspaceServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class TelemetryDestinationServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : TelemetryDestinationServiceAsync {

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
    ): CompletableFuture<TelemetryDestination> =
        // post /v1/organizations/telemetry_destinations
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: TelemetryDestinationRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestination> =
        // get /v1/organizations/telemetry_destinations/{destination_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: TelemetryDestinationUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestination> =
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
    ): CompletableFuture<DeletedTelemetryDestination> =
        // delete /v1/organizations/telemetry_destinations/{destination_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun test(
        params: TelemetryDestinationTestParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<TelemetryDestinationTestResponse> =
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

        private val createHandler: Handler<TelemetryDestination> =
            jsonHandler<TelemetryDestination>(clientOptions.jsonMapper)

        override fun create(
            params: TelemetryDestinationCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: TelemetryDestinationCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<TelemetryDestination> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .body(json(clientOptions.jsonMapper, params._body()))
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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

        private val retrieveHandler: Handler<TelemetryDestination> =
            jsonHandler<TelemetryDestination>(clientOptions.jsonMapper)

        override fun retrieve(
            params: TelemetryDestinationRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: TelemetryDestinationRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<TelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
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

        private val updateHandler: Handler<TelemetryDestination> =
            jsonHandler<TelemetryDestination>(clientOptions.jsonMapper)

        override fun update(
            params: TelemetryDestinationUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestination>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: TelemetryDestinationUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<TelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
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

        private val deleteHandler: Handler<DeletedTelemetryDestination> =
            jsonHandler<DeletedTelemetryDestination>(clientOptions.jsonMapper)

        override fun delete(
            params: TelemetryDestinationDeleteParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<DeletedTelemetryDestination>> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: TelemetryDestinationDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<DeletedTelemetryDestination> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("destinationId", params.destinationId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "telemetry_destinations")
                    .addPathParam("destinationId", params._pathParam(0))
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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

        private val testHandler: Handler<TelemetryDestinationTestResponse> =
            jsonHandler<TelemetryDestinationTestResponse>(clientOptions.jsonMapper)

        override fun test(
            params: TelemetryDestinationTestParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<TelemetryDestinationTestResponse>> =
            testCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun testCall(
            params: TelemetryDestinationTestParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<TelemetryDestinationTestResponse> {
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
                    .apply { params._body().ifPresent { body(json(clientOptions.jsonMapper, it)) } }
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions = requestOptions.applyDefaults(RequestOptions.from(clientOptions))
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
