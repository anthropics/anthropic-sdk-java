package com.anthropic.services.blocking.beta.organization.claudetag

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
import com.anthropic.models.beta.organization.claudetag.bundles.BetaClaudeTagBundle
import com.anthropic.models.beta.organization.claudetag.bundles.BundleCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListPage
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListPageResponse
import com.anthropic.models.beta.organization.claudetag.bundles.BundleListParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.BundleUpdateParams
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.CredentialService
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.CredentialServiceImpl
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.DomainService
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.DomainServiceImpl
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.PluginService
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.PluginServiceImpl
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.RepositoryService
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.RepositoryServiceImpl
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.TargetService
import com.anthropic.services.blocking.beta.organization.claudetag.bundles.TargetServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BundleServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BundleService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "experimental-claude-tag-2026-10-21").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val plugins: PluginService by lazy { PluginServiceImpl(clientOptions) }

    private val repositories: RepositoryService by lazy { RepositoryServiceImpl(clientOptions) }

    private val credentials: CredentialService by lazy { CredentialServiceImpl(clientOptions) }

    private val domains: DomainService by lazy { DomainServiceImpl(clientOptions) }

    private val targets: TargetService by lazy { TargetServiceImpl(clientOptions) }

    override fun withRawResponse(): BundleService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BundleService =
        BundleServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun plugins(): PluginService = plugins

    override fun repositories(): RepositoryService = repositories

    override fun credentials(): CredentialService = credentials

    override fun domains(): DomainService = domains

    override fun targets(): TargetService = targets

    override fun create(
        params: BundleCreateParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundle =
        // post /v1/organizations/claude_tag/bundles
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: BundleRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundle =
        // get /v1/organizations/claude_tag/bundles/{bundle_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: BundleUpdateParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundle =
        // post /v1/organizations/claude_tag/bundles/{bundle_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: BundleListParams, requestOptions: RequestOptions): BundleListPage =
        // get /v1/organizations/claude_tag/bundles
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BundleService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val plugins: PluginService.WithRawResponse by lazy {
            PluginServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val repositories: RepositoryService.WithRawResponse by lazy {
            RepositoryServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val credentials: CredentialService.WithRawResponse by lazy {
            CredentialServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val domains: DomainService.WithRawResponse by lazy {
            DomainServiceImpl.WithRawResponseImpl(clientOptions)
        }

        private val targets: TargetService.WithRawResponse by lazy {
            TargetServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BundleService.WithRawResponse =
            BundleServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun plugins(): PluginService.WithRawResponse = plugins

        override fun repositories(): RepositoryService.WithRawResponse = repositories

        override fun credentials(): CredentialService.WithRawResponse = credentials

        override fun domains(): DomainService.WithRawResponse = domains

        override fun targets(): TargetService.WithRawResponse = targets

        private val createHandler: Handler<BetaClaudeTagBundle> =
            jsonHandler<BetaClaudeTagBundle>(clientOptions.jsonMapper)

        override fun create(
            params: BundleCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundle> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: BundleCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundle> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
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
        ): HttpResponseFor<BetaClaudeTagBundle> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: BundleRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundle> {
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

        private val updateHandler: Handler<BetaClaudeTagBundle> =
            jsonHandler<BetaClaudeTagBundle>(clientOptions.jsonMapper)

        override fun update(
            params: BundleUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundle> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: BundleUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundle> {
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

        private val listHandler: Handler<BundleListPageResponse> =
            jsonHandler<BundleListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BundleListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BundleListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BundleListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BundleListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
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
                            BundleListPage.builder()
                                .service(BundleServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
