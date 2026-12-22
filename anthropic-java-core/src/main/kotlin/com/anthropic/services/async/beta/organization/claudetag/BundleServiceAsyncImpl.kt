package com.anthropic.services.async.beta.organization.claudetag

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
import com.anthropic.models.beta.organization.claudetag.bundles.BetaClaudeTagBundle
import com.anthropic.models.beta.organization.claudetag.bundles.BundleCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListPageAsync
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListPageResponse
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleUpdateParams
import com.anthropic.services.async.beta.organization.claudetag.bundles.CredentialServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.CredentialServiceAsyncImpl
import com.anthropic.services.async.beta.organization.claudetag.bundles.DomainServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.DomainServiceAsyncImpl
import com.anthropic.services.async.beta.organization.claudetag.bundles.PluginServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.PluginServiceAsyncImpl
import com.anthropic.services.async.beta.organization.claudetag.bundles.RepositoryServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.RepositoryServiceAsyncImpl
import com.anthropic.services.async.beta.organization.claudetag.bundles.TargetServiceAsync
import com.anthropic.services.async.beta.organization.claudetag.bundles.TargetServiceAsyncImpl
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BundleServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    BundleServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "experimental-claude-tag-2026-10-21").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val plugins: PluginServiceAsync by lazy { PluginServiceAsyncImpl(clientOptions) }

    private val repositories: RepositoryServiceAsync by lazy {
        RepositoryServiceAsyncImpl(clientOptions)
    }

    private val credentials: CredentialServiceAsync by lazy {
        CredentialServiceAsyncImpl(clientOptions)
    }

    private val domains: DomainServiceAsync by lazy { DomainServiceAsyncImpl(clientOptions) }

    private val targets: TargetServiceAsync by lazy { TargetServiceAsyncImpl(clientOptions) }

    override fun withRawResponse(): BundleServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BundleServiceAsync =
        BundleServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun plugins(): PluginServiceAsync = plugins

    override fun repositories(): RepositoryServiceAsync = repositories

    override fun credentials(): CredentialServiceAsync = credentials

    override fun domains(): DomainServiceAsync = domains

    override fun targets(): TargetServiceAsync = targets

    override fun create(
        params: BundleCreateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaClaudeTagBundle> =
        // post /v1/organizations/claude_tag/bundles
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BundleRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaClaudeTagBundle> =
        // get /v1/organizations/claude_tag/bundles/{bundle_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BundleUpdateParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaClaudeTagBundle> =
        // post /v1/organizations/claude_tag/bundles/{bundle_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: BundleListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BundleListPageAsync> =
        // get /v1/organizations/claude_tag/bundles
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BundleServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val plugins: PluginServiceAsync.WithRawResponse by lazy {
            PluginServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val repositories: RepositoryServiceAsync.WithRawResponse by lazy {
            RepositoryServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val credentials: CredentialServiceAsync.WithRawResponse by lazy {
            CredentialServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val domains: DomainServiceAsync.WithRawResponse by lazy {
            DomainServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        private val targets: TargetServiceAsync.WithRawResponse by lazy {
            TargetServiceAsyncImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BundleServiceAsync.WithRawResponse =
            BundleServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun plugins(): PluginServiceAsync.WithRawResponse = plugins

        override fun repositories(): RepositoryServiceAsync.WithRawResponse = repositories

        override fun credentials(): CredentialServiceAsync.WithRawResponse = credentials

        override fun domains(): DomainServiceAsync.WithRawResponse = domains

        override fun targets(): TargetServiceAsync.WithRawResponse = targets

        private val createHandler: Handler<BetaClaudeTagBundle> =
            jsonHandler<BetaClaudeTagBundle>(clientOptions.jsonMapper)

        override fun create(
            params: BundleCreateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BundleCreateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaClaudeTagBundle> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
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
                                "anthropic.organization.claude_tag.bundle.id",
                                it._id(),
                            )
                        }
                }
            }
        }

        private val retrieveHandler: Handler<BetaClaudeTagBundle> =
            jsonHandler<BetaClaudeTagBundle>(clientOptions.jsonMapper)

        override fun retrieve(
            params: BundleRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BundleRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaClaudeTagBundle> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("bundleId", params.bundleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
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

        private val updateHandler: Handler<BetaClaudeTagBundle> =
            jsonHandler<BetaClaudeTagBundle>(clientOptions.jsonMapper)

        override fun update(
            params: BundleUpdateParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaClaudeTagBundle>> =
            updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BundleUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BetaClaudeTagBundle> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("bundleId", params.bundleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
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

        private val listHandler: Handler<BundleListPageResponse> =
            jsonHandler<BundleListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BundleListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BundleListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BundleListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<BundleListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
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
                            BundleListPageAsync.builder()
                                .service(BundleServiceAsyncImpl(clientOptions))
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
