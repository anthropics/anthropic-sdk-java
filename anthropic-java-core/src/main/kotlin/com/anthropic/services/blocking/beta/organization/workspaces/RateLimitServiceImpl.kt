package com.anthropic.services.blocking.beta.organization.workspaces

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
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
import com.anthropic.models.beta.organization.workspaces.ratelimits.BetaWorkspaceRateLimit
import com.anthropic.models.beta.organization.workspaces.ratelimits.RateLimitListPage
import com.anthropic.models.beta.organization.workspaces.ratelimits.RateLimitListPageResponse
import com.anthropic.models.beta.organization.workspaces.ratelimits.RateLimitListParams
import com.anthropic.models.beta.organization.workspaces.ratelimits.RateLimitUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class RateLimitServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    RateLimitService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): RateLimitService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): RateLimitService =
        RateLimitServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun update(
        params: RateLimitUpdateParams,
        requestOptions: RequestOptions,
    ): BetaWorkspaceRateLimit =
        // post /v1/organizations/workspaces/{workspace_id}/rate_limits/{rate_limit_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(
        params: RateLimitListParams,
        requestOptions: RequestOptions,
    ): RateLimitListPage =
        // get /v1/organizations/workspaces/{workspace_id}/rate_limits
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        RateLimitService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): RateLimitService.WithRawResponse =
            RateLimitServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val updateHandler: Handler<BetaWorkspaceRateLimit> =
            jsonHandler<BetaWorkspaceRateLimit>(clientOptions.jsonMapper)

        override fun update(
            params: RateLimitUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaWorkspaceRateLimit> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: RateLimitUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaWorkspaceRateLimit> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("rateLimitId", params.rateLimitId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("rate_limits")
                    .addPathParam("rateLimitId", params._pathParam(1))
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

        private val listHandler: Handler<RateLimitListPageResponse> =
            jsonHandler<RateLimitListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: RateLimitListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<RateLimitListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: RateLimitListParams,
            requestOptions: RequestOptions,
        ): HttpCall<RateLimitListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workspaceId", params.workspaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("rate_limits")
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
                            RateLimitListPage.builder()
                                .service(RateLimitServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
