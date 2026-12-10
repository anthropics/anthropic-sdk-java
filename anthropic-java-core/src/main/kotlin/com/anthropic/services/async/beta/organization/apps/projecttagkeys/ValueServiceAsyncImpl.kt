package com.anthropic.services.async.beta.organization.apps.projecttagkeys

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
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.BetaProjectTagValue
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueCreateParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueListPageAsync
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueListPageResponse
import com.anthropic.models.beta.organization.apps.projecttagkeys.values.ValueListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ValueServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ValueServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-project-tags-2026-10-09").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): ValueServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ValueServiceAsync =
        ValueServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: ValueCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaProjectTagValue> =
        // post /v1/organizations/apps/project_tag_keys/{project_tag_key_id}/values
        withRawResponse.createCall(params, requestOptions).read()

    override fun list(
        params: ValueListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ValueListPageAsync> =
        // get /v1/organizations/apps/project_tag_keys/{project_tag_key_id}/values
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ValueServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ValueServiceAsync.WithRawResponse =
            ValueServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaProjectTagValue> =
            jsonHandler<BetaProjectTagValue>(clientOptions.jsonMapper)

        override fun create(
            params: ValueCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaProjectTagValue>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: ValueCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaProjectTagValue> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectTagKeyId", params.projectTagKeyId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "project_tag_keys")
                    .addPathParam("projectTagKeyId", params._pathParam(0))
                    .addPathSegments("values")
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
                }
            }
        }

        private val listHandler: Handler<ValueListPageResponse> =
            jsonHandler<ValueListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ValueListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ValueListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ValueListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<ValueListPageAsync> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectTagKeyId", params.projectTagKeyId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "project_tag_keys")
                    .addPathParam("projectTagKeyId", params._pathParam(0))
                    .addPathSegments("values")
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
                            ValueListPageAsync.builder()
                                .service(ValueServiceAsyncImpl(clientOptions))
                                .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
