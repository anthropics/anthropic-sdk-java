package com.anthropic.services.async.beta.environments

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
import com.anthropic.models.beta.environments.work.BetaSelfHostedWork
import com.anthropic.models.beta.environments.work.BetaSelfHostedWorkHeartbeatResponse
import com.anthropic.models.beta.environments.work.BetaSelfHostedWorkListResponse
import com.anthropic.models.beta.environments.work.BetaSelfHostedWorkQueueStats
import com.anthropic.models.beta.environments.work.WorkAckParams
import com.anthropic.models.beta.environments.work.WorkHeartbeatParams
import com.anthropic.models.beta.environments.work.WorkListPageAsync
import com.anthropic.models.beta.environments.work.WorkListParams
import com.anthropic.models.beta.environments.work.WorkPollParams
import com.anthropic.models.beta.environments.work.WorkRetrieveParams
import com.anthropic.models.beta.environments.work.WorkStatsParams
import com.anthropic.models.beta.environments.work.WorkStopParams
import com.anthropic.models.beta.environments.work.WorkUpdateParams
import java.util.Optional
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class WorkServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    WorkServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): WorkServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): WorkServiceAsync =
        WorkServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: WorkRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWork> =
        // get /v1/environments/{environment_id}/work/{work_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: WorkUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWork> =
        // post /v1/environments/{environment_id}/work/{work_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: WorkListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<WorkListPageAsync> =
        // get /v1/environments/{environment_id}/work
        withRawResponse.listCall(params, requestOptions).read()

    override fun ack(
        params: WorkAckParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWork> =
        // post /v1/environments/{environment_id}/work/{work_id}/ack
        withRawResponse.ackCall(params, requestOptions).read()

    override fun heartbeat(
        params: WorkHeartbeatParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWorkHeartbeatResponse> =
        // post /v1/environments/{environment_id}/work/{work_id}/heartbeat
        withRawResponse.heartbeatCall(params, requestOptions).read()

    override fun poll(
        params: WorkPollParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<Optional<BetaSelfHostedWork>> =
        // get /v1/environments/{environment_id}/work/poll
        withRawResponse.pollCall(params, requestOptions).read()

    override fun stats(
        params: WorkStatsParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWorkQueueStats> =
        // get /v1/environments/{environment_id}/work/stats
        withRawResponse.statsCall(params, requestOptions).read()

    override fun stop(
        params: WorkStopParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaSelfHostedWork> =
        // post /v1/environments/{environment_id}/work/{work_id}/stop
        withRawResponse.stopCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        WorkServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): WorkServiceAsync.WithRawResponse =
            WorkServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaSelfHostedWork> =
            jsonHandler<BetaSelfHostedWork>(clientOptions.jsonMapper)

        override fun retrieve(
            params: WorkRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWork>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: WorkRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWork> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workId", params.workId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
                    .addPathParam("workId", params._pathParam(1))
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

        private val updateHandler: Handler<BetaSelfHostedWork> =
            jsonHandler<BetaSelfHostedWork>(clientOptions.jsonMapper)

        override fun update(
            params: WorkUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWork>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: WorkUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWork> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workId", params.workId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
                    .addPathParam("workId", params._pathParam(1))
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

        private val listHandler: Handler<BetaSelfHostedWorkListResponse> =
            jsonHandler<BetaSelfHostedWorkListResponse>(clientOptions.jsonMapper)

        override fun list(
            params: WorkListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<WorkListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: WorkListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<WorkListPageAsync> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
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
                            WorkListPageAsync.builder()
                                .service(WorkServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val ackHandler: Handler<BetaSelfHostedWork> =
            jsonHandler<BetaSelfHostedWork>(clientOptions.jsonMapper)

        override fun ack(
            params: WorkAckParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWork>> =
            ackCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun ackCall(
            params: WorkAckParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWork> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workId", params.workId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
                    .addPathParam("workId", params._pathParam(1))
                    .addPathSegments("ack")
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
                        .use { ackHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val heartbeatHandler: Handler<BetaSelfHostedWorkHeartbeatResponse> =
            jsonHandler<BetaSelfHostedWorkHeartbeatResponse>(clientOptions.jsonMapper)

        override fun heartbeat(
            params: WorkHeartbeatParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWorkHeartbeatResponse>> =
            heartbeatCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun heartbeatCall(
            params: WorkHeartbeatParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWorkHeartbeatResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workId", params.workId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
                    .addPathParam("workId", params._pathParam(1))
                    .addPathSegments("heartbeat")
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
                        .use { heartbeatHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val pollHandler: Handler<Optional<BetaSelfHostedWork>> =
            jsonHandler<Optional<BetaSelfHostedWork>>(clientOptions.jsonMapper)

        override fun poll(
            params: WorkPollParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<Optional<BetaSelfHostedWork>>> =
            pollCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun pollCall(
            params: WorkPollParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<Optional<BetaSelfHostedWork>> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work", "poll")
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
                        .use { pollHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.ifPresent { it.validate() }
                            }
                        }
                }
            }
        }

        private val statsHandler: Handler<BetaSelfHostedWorkQueueStats> =
            jsonHandler<BetaSelfHostedWorkQueueStats>(clientOptions.jsonMapper)

        override fun stats(
            params: WorkStatsParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWorkQueueStats>> =
            statsCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun statsCall(
            params: WorkStatsParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWorkQueueStats> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("environmentId", params.environmentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work", "stats")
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
                        .use { statsHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                }
            }
        }

        private val stopHandler: Handler<BetaSelfHostedWork> =
            jsonHandler<BetaSelfHostedWork>(clientOptions.jsonMapper)

        override fun stop(
            params: WorkStopParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaSelfHostedWork>> =
            stopCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun stopCall(
            params: WorkStopParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaSelfHostedWork> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workId", params.workId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "environments")
                    .addPathParam("environmentId", params._pathParam(0))
                    .addPathSegments("work")
                    .addPathParam("workId", params._pathParam(1))
                    .addPathSegments("stop")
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
                        .use { stopHandler.handle(it) }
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
