package com.anthropic.services.blocking.beta.organization.apps.projects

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
import com.anthropic.models.beta.organization.apps.projects.tags.BetaProjectTags
import com.anthropic.models.beta.organization.apps.projects.tags.TagRetrieveParams
import com.anthropic.models.beta.organization.apps.projects.tags.TagUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class TagServiceImpl internal constructor(private val clientOptions: ClientOptions) : TagService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "ce-project-tags-2026-10-09").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): TagService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): TagService =
        TagServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: TagRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaProjectTags =
        // get /v1/organizations/apps/projects/{claude_project_id}/tags
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(params: TagUpdateParams, requestOptions: RequestOptions): BetaProjectTags =
        // post /v1/organizations/apps/projects/{claude_project_id}/tags
        withRawResponse.updateCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        TagService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): TagService.WithRawResponse =
            TagServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaProjectTags> =
            jsonHandler<BetaProjectTags>(clientOptions.jsonMapper)

        override fun retrieve(
            params: TagRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaProjectTags> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: TagRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaProjectTags> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("claudeProjectId", params.claudeProjectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "projects")
                    .addPathParam("claudeProjectId", params._pathParam(0))
                    .addPathSegments("tags")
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

        private val updateHandler: Handler<BetaProjectTags> =
            jsonHandler<BetaProjectTags>(clientOptions.jsonMapper)

        override fun update(
            params: TagUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaProjectTags> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: TagUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaProjectTags> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("claudeProjectId", params.claudeProjectId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "apps", "projects")
                    .addPathParam("claudeProjectId", params._pathParam(0))
                    .addPathSegments("tags")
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
    }
}
