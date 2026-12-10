package com.anthropic.services.async.beta.organization.apps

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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaProjectTagKey
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPageAsync
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPageResponse
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import com.anthropic.services.async.beta.organization.apps.projecttagkeys.ValueServiceAsync
import com.anthropic.services.async.beta.organization.apps.projecttagkeys.ValueServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ProjectTagKeyServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    ProjectTagKeyServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-project-tags-2026-10-09").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val values: ValueServiceAsync by lazy { ValueServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): ProjectTagKeyServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProjectTagKeyServiceAsync =
        ProjectTagKeyServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun values(): ValueServiceAsync = values

    override fun retrieve(
        params: ProjectTagKeyRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaProjectTagKey> =
        // get /v1/organizations/apps/project_tag_keys/{project_tag_key_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ProjectTagKeyListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<ProjectTagKeyListPageAsync> =
        // get /v1/organizations/apps/project_tag_keys
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ProjectTagKeyServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val values: ValueServiceAsync.WithRawResponse by lazy {
            ValueServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProjectTagKeyServiceAsync.WithRawResponse =
            ProjectTagKeyServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun values(): ValueServiceAsync.WithRawResponse = values

        private val retrieveHandler: Handler<BetaProjectTagKey> =
            jsonHandler<BetaProjectTagKey>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaProjectTagKey>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaProjectTagKey> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("projectTagKeyId", params.projectTagKeyId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "project_tag_keys")
                    .addPathParam("projectTagKeyId", params._pathParam(0))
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

        private val listHandler: Handler<ProjectTagKeyListPageResponse> =
            jsonHandler<ProjectTagKeyListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ProjectTagKeyListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<ProjectTagKeyListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ProjectTagKeyListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<ProjectTagKeyListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "project_tag_keys")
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
                            ProjectTagKeyListPageAsync.builder()
                                .service(ProjectTagKeyServiceAsyncImpl(clientOptions))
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
