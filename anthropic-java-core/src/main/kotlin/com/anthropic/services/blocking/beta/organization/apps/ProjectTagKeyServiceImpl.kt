package com.anthropic.services.blocking.beta.organization.apps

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
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.organization.apps.projecttagkeys.BetaProjectTagKey
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPage
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListPageResponse
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyListParams
import com.anthropic.models.beta.organization.apps.projecttagkeys.ProjectTagKeyRetrieveParams
import com.anthropic.services.blocking.beta.organization.apps.projecttagkeys.ValueService
import com.anthropic.services.blocking.beta.organization.apps.projecttagkeys.ValueServiceImpl
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class ProjectTagKeyServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    ProjectTagKeyService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-project-tags-2026-10-09").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    private val values: ValueService by lazy { ValueServiceImpl(clientOptions) }

    override fun withRawResponse(): ProjectTagKeyService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): ProjectTagKeyService =
        ProjectTagKeyServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun values(): ValueService = values

    override fun retrieve(
        params: ProjectTagKeyRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaProjectTagKey =
        // get /v1/organizations/apps/project_tag_keys/{project_tag_key_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: ProjectTagKeyListParams,
        requestOptions: RequestOptions,
    ): ProjectTagKeyListPage =
        // get /v1/organizations/apps/project_tag_keys
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        ProjectTagKeyService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        private val values: ValueService.WithRawResponse by lazy {
            ValueServiceImpl.WithRawResponseImpl(clientOptions)
        }

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): ProjectTagKeyService.WithRawResponse =
            ProjectTagKeyServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        override fun values(): ValueService.WithRawResponse = values

        private val retrieveHandler: Handler<BetaProjectTagKey> =
            jsonHandler<BetaProjectTagKey>(clientOptions.jsonMapper)

        override fun retrieve(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaProjectTagKey> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: ProjectTagKeyRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaProjectTagKey> {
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

        private val listHandler: Handler<ProjectTagKeyListPageResponse> =
            jsonHandler<ProjectTagKeyListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: ProjectTagKeyListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<ProjectTagKeyListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: ProjectTagKeyListParams,
            requestOptions: RequestOptions,
        ): HttpCall<ProjectTagKeyListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "project_tag_keys")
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
                            ProjectTagKeyListPage.builder()
                                .service(ProjectTagKeyServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
