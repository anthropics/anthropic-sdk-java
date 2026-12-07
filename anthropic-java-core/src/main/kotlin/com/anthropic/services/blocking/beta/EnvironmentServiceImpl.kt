package com.anthropic.services.blocking.beta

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
import com.anthropic.models.beta.environments.BetaEnvironment
import com.anthropic.models.beta.environments.BetaEnvironmentDeleteResponse
import com.anthropic.models.beta.environments.EnvironmentArchiveParams
import com.anthropic.models.beta.environments.EnvironmentCreateParams
import com.anthropic.models.beta.environments.EnvironmentDeleteParams
import com.anthropic.models.beta.environments.EnvironmentListPage
import com.anthropic.models.beta.environments.EnvironmentListPageResponse
import com.anthropic.models.beta.environments.EnvironmentListParams
import com.anthropic.models.beta.environments.EnvironmentRetrieveParams
import com.anthropic.models.beta.environments.EnvironmentUpdateParams
import com.anthropic.services.blocking.beta.environments.WorkService
import com.anthropic.services.blocking.beta.environments.WorkServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class EnvironmentServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    EnvironmentService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val work: WorkService by lazy { WorkServiceImpl(clientOptions) }

    override fun withRawResponse(): EnvironmentService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EnvironmentService =
        EnvironmentServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun work(): WorkService = work

    override fun create(
        params: EnvironmentCreateParams,
        requestOptions: RequestOptions,
    ): BetaEnvironment =
        // post /v1/environments
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: EnvironmentRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaEnvironment =
        // get /v1/environments/{environment_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: EnvironmentUpdateParams,
        requestOptions: RequestOptions,
    ): BetaEnvironment =
        // post /v1/environments/{environment_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: EnvironmentListParams,
        requestOptions: RequestOptions,
    ): EnvironmentListPage =
        // get /v1/environments
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: EnvironmentDeleteParams,
        requestOptions: RequestOptions,
    ): BetaEnvironmentDeleteResponse =
        // delete /v1/environments/{environment_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    override fun archive(
        params: EnvironmentArchiveParams,
        requestOptions: RequestOptions,
    ): BetaEnvironment =
        // post /v1/environments/{environment_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EnvironmentService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val work: WorkService.WithRawResponse by lazy {
            WorkServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EnvironmentService.WithRawResponse =
            EnvironmentServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun work(): WorkService.WithRawResponse = work

        private val createHandler: Handler<BetaEnvironment> =
            jsonHandler<BetaEnvironment>(clientOptions.jsonMapper)

        override fun create(
            params: EnvironmentCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEnvironment> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: EnvironmentCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEnvironment> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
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
                        .use { createHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also { client.recordCreatedId("anthropic.environment.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaEnvironment> =
            jsonHandler<BetaEnvironment>(clientOptions.jsonMapper)

        override fun retrieve(
            params: EnvironmentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEnvironment> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: EnvironmentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEnvironment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaEnvironment> =
            jsonHandler<BetaEnvironment>(clientOptions.jsonMapper)

        override fun update(
            params: EnvironmentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEnvironment> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: EnvironmentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEnvironment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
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
                        .use { updateHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val listHandler: Handler<EnvironmentListPageResponse> =
            jsonHandler<EnvironmentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: EnvironmentListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EnvironmentListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: EnvironmentListParams,
            requestOptions: RequestOptions,
        ): HttpCall<EnvironmentListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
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
                            EnvironmentListPage.builder()
                                .service(EnvironmentServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaEnvironmentDeleteResponse> =
            jsonHandler<BetaEnvironmentDeleteResponse>(clientOptions.jsonMapper)

        override fun delete(
            params: EnvironmentDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEnvironmentDeleteResponse> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: EnvironmentDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEnvironmentDeleteResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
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
                        .use { deleteHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaEnvironment> =
            jsonHandler<BetaEnvironment>(clientOptions.jsonMapper)

        override fun archive(
            params: EnvironmentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEnvironment> = archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: EnvironmentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEnvironment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("archive")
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
