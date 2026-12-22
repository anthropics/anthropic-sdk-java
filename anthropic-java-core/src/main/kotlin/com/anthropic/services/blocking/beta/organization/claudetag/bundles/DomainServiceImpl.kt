package com.anthropic.services.blocking.beta.organization.claudetag.bundles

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
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagBundleDomain
import com.anthropic.models.beta.organization.claudetag.bundles.domains.BetaClaudeTagDeletedBundleDomain
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainCreateParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainDeleteParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainListPage
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainListPageResponse
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainListParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainRetrieveParams
import com.anthropic.models.beta.organization.claudetag.bundles.domains.DomainUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class DomainServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    DomainService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "experimental-claude-tag-2026-10-21").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): DomainService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): DomainService =
        DomainServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun create(
        params: DomainCreateParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundleDomain =
        // post /v1/organizations/claude_tag/bundles/{bundle_id}/domains
        withRawResponse.createCall(params, requestOptions).read()

    override fun retrieve(
        params: DomainRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundleDomain =
        // get /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: DomainUpdateParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagBundleDomain =
        // post /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: DomainListParams, requestOptions: RequestOptions): DomainListPage =
        // get /v1/organizations/claude_tag/bundles/{bundle_id}/domains
        withRawResponse.listCall(params, requestOptions).read()

    override fun delete(
        params: DomainDeleteParams,
        requestOptions: RequestOptions,
    ): BetaClaudeTagDeletedBundleDomain =
        // delete /v1/organizations/claude_tag/bundles/{bundle_id}/domains/{domain_id}
        withRawResponse.deleteCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        DomainService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): DomainService.WithRawResponse =
            DomainServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val createHandler: Handler<BetaClaudeTagBundleDomain> =
            jsonHandler<BetaClaudeTagBundleDomain>(clientOptions.jsonMapper)

        override fun create(
            params: DomainCreateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> = createCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun createCall(
            params: DomainCreateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundleDomain> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("bundleId", params.bundleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
                    .addPathSegments("domains")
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
                                "anthropic.organization.claude_tag.bundle.domain.id",
                                it._id(),
                            )
                        }
                }
            }
        }

        private val retrieveHandler: Handler<BetaClaudeTagBundleDomain> =
            jsonHandler<BetaClaudeTagBundleDomain>(clientOptions.jsonMapper)

        override fun retrieve(
            params: DomainRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: DomainRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundleDomain> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("domainId", params.domainId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
                    .addPathSegments("domains")
                    .addPathParam("domainId", params._pathParam(1))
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

        private val updateHandler: Handler<BetaClaudeTagBundleDomain> =
            jsonHandler<BetaClaudeTagBundleDomain>(clientOptions.jsonMapper)

        override fun update(
            params: DomainUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagBundleDomain> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: DomainUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagBundleDomain> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("domainId", params.domainId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
                    .addPathSegments("domains")
                    .addPathParam("domainId", params._pathParam(1))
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

        private val listHandler: Handler<DomainListPageResponse> =
            jsonHandler<DomainListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: DomainListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<DomainListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: DomainListParams,
            requestOptions: RequestOptions,
        ): HttpCall<DomainListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("bundleId", params.bundleId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
                    .addPathSegments("domains")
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
                            DomainListPage.builder()
                                .service(DomainServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val deleteHandler: Handler<BetaClaudeTagDeletedBundleDomain> =
            jsonHandler<BetaClaudeTagDeletedBundleDomain>(clientOptions.jsonMapper)

        override fun delete(
            params: DomainDeleteParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaClaudeTagDeletedBundleDomain> =
            deleteCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun deleteCall(
            params: DomainDeleteParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaClaudeTagDeletedBundleDomain> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("domainId", params.domainId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "claude_tag", "bundles")
                    .addPathParam("bundleId", params._pathParam(0))
                    .addPathSegments("domains")
                    .addPathParam("domainId", params._pathParam(1))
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
    }
}
