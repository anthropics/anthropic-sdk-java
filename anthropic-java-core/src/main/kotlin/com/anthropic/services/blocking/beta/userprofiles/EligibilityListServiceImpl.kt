package com.anthropic.services.blocking.beta.userprofiles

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
import com.anthropic.core.opentelemetry.traceRawApiCall
import com.anthropic.core.prepare
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityList
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListDownloadParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListPage
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListPageResponse
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListRetrieveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class EligibilityListServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    EligibilityListService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "platform-efs-attestation-2026-11-05").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): EligibilityListService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EligibilityListService =
        EligibilityListServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: EligibilityListRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaEligibilityList =
        // get /v1/user_profiles/eligibility_lists/{eligibility_list_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun list(
        params: EligibilityListListParams,
        requestOptions: RequestOptions,
    ): EligibilityListListPage =
        // get /v1/user_profiles/eligibility_lists
        withRawResponse.listCall(params, requestOptions).read()

    override fun download(
        params: EligibilityListDownloadParams,
        requestOptions: RequestOptions,
    ): HttpResponse =
        // get /v1/user_profiles/eligibility_lists/{eligibility_list_id}/content
        withRawResponse().download(params, requestOptions)

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EligibilityListService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EligibilityListService.WithRawResponse =
            EligibilityListServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaEligibilityList> =
            jsonHandler<BetaEligibilityList>(clientOptions.jsonMapper)

        override fun retrieve(
            params: EligibilityListRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaEligibilityList> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: EligibilityListRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaEligibilityList> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("eligibilityListId", params.eligibilityListId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles", "eligibility_lists")
                    .addPathParam("eligibilityListId", params._pathParam(0))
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

        private val listHandler: Handler<EligibilityListListPageResponse> =
            jsonHandler<EligibilityListListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: EligibilityListListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EligibilityListListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: EligibilityListListParams,
            requestOptions: RequestOptions,
        ): HttpCall<EligibilityListListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles", "eligibility_lists")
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
                            EligibilityListListPage.builder()
                                .service(EligibilityListServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        override fun download(
            params: EligibilityListDownloadParams,
            requestOptions: RequestOptions,
        ): HttpResponse {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("eligibilityListId", params.eligibilityListId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles", "eligibility_lists")
                    .addPathParam("eligibilityListId", params._pathParam(0))
                    .addPathSegments("content")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .putHeader("Accept", "application/binary")
                    .build()
                    .prepare(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceRawApiCall(clientOptions, params) { client ->
                val response = client.execute(request, requestOptions)
                errorHandler.handle(response)
            }
        }
    }
}
