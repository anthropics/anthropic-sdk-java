package com.anthropic.services.async.beta.userprofiles

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.checkRequired
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.Headers
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.thenParse
import com.anthropic.core.opentelemetry.traceApiCallAsync
import com.anthropic.core.opentelemetry.traceRawApiCallAsync
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.userprofiles.eligibilitylists.BetaEligibilityList
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListDownloadParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListPageAsync
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListPageResponse
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListListParams
import com.anthropic.models.beta.userprofiles.eligibilitylists.EligibilityListRetrieveParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class EligibilityListServiceAsyncImpl
internal constructor(private val clientOptions: ClientOptions) : EligibilityListServiceAsync {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "platform-efs-attestation-2026-11-05").build()
    }

    private val withRawResponse: EligibilityListServiceAsync.WithRawResponse by lazy {
        WithRawResponseImpl(clientOptions)
    }

    override fun withRawResponse(): EligibilityListServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(
        modifier: Consumer<ClientOptions.Builder>
    ): EligibilityListServiceAsync =
        EligibilityListServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: EligibilityListRetrieveParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<BetaEligibilityList> =
        // get /v1/user_profiles/eligibility_lists/{eligibility_list_id}
        withRawResponse().retrieve(params, requestOptions).thenParse()

    override fun list(
        params: EligibilityListListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<EligibilityListListPageAsync> =
        // get /v1/user_profiles/eligibility_lists
        withRawResponse().list(params, requestOptions).thenParse()

    override fun download(
        params: EligibilityListDownloadParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<HttpResponse> =
        // get /v1/user_profiles/eligibility_lists/{eligibility_list_id}/content
        withRawResponse().download(params, requestOptions)

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EligibilityListServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EligibilityListServiceAsync.WithRawResponse =
            EligibilityListServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaEligibilityList> =
            jsonHandler<BetaEligibilityList>(clientOptions.jsonMapper)

        override fun retrieve(
            params: EligibilityListRetrieveParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<BetaEligibilityList>> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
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
        }

        private val listHandler: Handler<EligibilityListListPageResponse> =
            jsonHandler<EligibilityListListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: EligibilityListListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EligibilityListListPageAsync>> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "user_profiles", "eligibility_lists")
                    .putAllHeaders(DEFAULT_HEADERS)
                    .build()
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response ->
                        errorHandler.handle(response).parseable {
                            response
                                .use { listHandler.handle(it) }
                                .also {
                                    if (requestOptions.responseValidation().get()) {
                                        it.validate()
                                    }
                                }
                                .let {
                                    EligibilityListListPageAsync.builder()
                                        .service(EligibilityListServiceAsyncImpl(clientOptions))
                                        .streamHandlerExecutor(clientOptions.streamHandlerExecutor)
                                        .params(params)
                                        .response(it)
                                        .build()
                                }
                        }
                    }
            }
        }

        override fun download(
            params: EligibilityListDownloadParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponse> {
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
                    .prepareAsync(clientOptions, params)
            val requestOptions =
                requestOptions
                    .applyDefaults(RequestOptions.from(clientOptions))
                    .withQualifiers(mapOf("beta" to "true"))
            return traceRawApiCallAsync(clientOptions, params) { client ->
                request
                    .thenComposeAsync(
                        { client.executeAsync(it, requestOptions) },
                        clientOptions.completionExecutor,
                    )
                    .thenApply { response -> errorHandler.handle(response) }
            }
        }
    }
}
