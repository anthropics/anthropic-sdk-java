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
import com.anthropic.models.beta.deploymentruns.BetaManagedAgentsDeploymentRun
import com.anthropic.models.beta.deployments.BetaManagedAgentsDeployment
import com.anthropic.models.beta.deployments.DeploymentArchiveParams
import com.anthropic.models.beta.deployments.DeploymentCreateParams
import com.anthropic.models.beta.deployments.DeploymentListPage
import com.anthropic.models.beta.deployments.DeploymentListPageResponse
import com.anthropic.models.beta.deployments.DeploymentListParams
import com.anthropic.models.beta.deployments.DeploymentPauseParams
import com.anthropic.models.beta.deployments.DeploymentRetrieveParams
import com.anthropic.models.beta.deployments.DeploymentRunParams
import com.anthropic.models.beta.deployments.DeploymentUnpauseParams
import com.anthropic.models.beta.deployments.DeploymentUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DeploymentServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    DeploymentService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): DeploymentService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DeploymentService =
        DeploymentServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: DeploymentCreateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // post /v1/deployments
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: DeploymentRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // get /v1/deployments/{deployment_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: DeploymentUpdateParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // post /v1/deployments/{deployment_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: DeploymentListParams,
        requestOptions: RequestOptions,
    ): DeploymentListPage =
        // get /v1/deployments
        withRawResponse.listCall(params, requestOptions).read()

    override fun archive(
        params: DeploymentArchiveParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // post /v1/deployments/{deployment_id}/archive
        withRawResponse.archiveCall(params, requestOptions).read()

    override fun pause(
        params: DeploymentPauseParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // post /v1/deployments/{deployment_id}/pause
        withRawResponse.pauseCall(params, requestOptions).read()

    override fun run(
        params: DeploymentRunParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeploymentRun =
        // post /v1/deployments/{deployment_id}/run
        withRawResponse.runCall(params, requestOptions).read()

    override fun unpause(
        params: DeploymentUnpauseParams,
        requestOptions: RequestOptions,
    ): BetaManagedAgentsDeployment =
        // post /v1/deployments/{deployment_id}/unpause
        withRawResponse.unpauseCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DeploymentService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DeploymentService.WithRawResponse =
            DeploymentServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun create(
            params: DeploymentCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: DeploymentCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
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
                        .also { client.recordCreatedId("anthropic.deployment.id", it._id()) }
                }
            }
        }

        private val retrieveHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DeploymentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: DeploymentRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun update(
            params: DeploymentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: DeploymentUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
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

        private val listHandler: Handler<DeploymentListPageResponse> =
            jsonHandler<DeploymentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DeploymentListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DeploymentListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: DeploymentListParams,
            requestOptions: RequestOptions,
        ): HttpCall<DeploymentListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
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
                            DeploymentListPage.builder()
                                .service(DeploymentServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val archiveHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun archive(
            params: DeploymentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> = archiveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun archiveCall(
            params: DeploymentArchiveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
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

        private val pauseHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun pause(
            params: DeploymentPauseParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> = pauseCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun pauseCall(
            params: DeploymentPauseParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
                    .addPathSegments("pause")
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
                        .use { pauseHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val runHandler: Handler<BetaManagedAgentsDeploymentRun> =
            jsonHandler<BetaManagedAgentsDeploymentRun>(clientOptions.jsonMapper)

        override fun run(
            params: DeploymentRunParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeploymentRun> = runCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun runCall(
            params: DeploymentRunParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeploymentRun> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
                    .addPathSegments("run")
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
                        .use { runHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val unpauseHandler: Handler<BetaManagedAgentsDeployment> =
            jsonHandler<BetaManagedAgentsDeployment>(clientOptions.jsonMapper)

        override fun unpause(
            params: DeploymentUnpauseParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaManagedAgentsDeployment> = unpauseCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun unpauseCall(
            params: DeploymentUnpauseParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaManagedAgentsDeployment> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("deploymentId", params.deploymentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "deployments")
                    .addPathParam("deploymentId", params._pathParam(0))
                    .addPathSegments("unpause")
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
                        .use { unpauseHandler.handle(it) }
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
