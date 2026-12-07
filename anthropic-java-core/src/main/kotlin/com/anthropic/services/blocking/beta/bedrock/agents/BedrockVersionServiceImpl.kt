package com.anthropic.services.blocking.beta.bedrock.agents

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
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListPage
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListPageResponse
import com.anthropic.models.beta.bedrock.agents.versions.BedrockVersionListParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class BedrockVersionServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    BedrockVersionService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "managed-agents-2026-04-01").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): BedrockVersionService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): BedrockVersionService =
        BedrockVersionServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: BedrockVersionListParams,
        requestOptions: RequestOptions,
    ): BedrockVersionListPage =
        // get /v1/agents/{agent_id}/versions
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        BedrockVersionService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): BedrockVersionService.WithRawResponse =
            BedrockVersionServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<BedrockVersionListPageResponse> =
            jsonHandler<BedrockVersionListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: BedrockVersionListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BedrockVersionListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: BedrockVersionListParams,
            requestOptions: RequestOptions,
        ): HttpCall<BedrockVersionListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("agentId", params.agentId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "agents")
                    .addPathParam("agentId", params._pathParam(0))
                    .addPathSegments("versions")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true", "bedrock" to "true"))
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
                            BedrockVersionListPage.builder()
                                .service(BedrockVersionServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
