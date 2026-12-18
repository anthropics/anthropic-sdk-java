package com.anthropic.services.async.beta.organization.academy

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCallAsync
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepareAsync
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPageAsync
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPageResponse
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListParams
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

class EnrollmentServiceAsyncImpl internal constructor(private val clientOptions: ClientOptions) :
    EnrollmentServiceAsync {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): EnrollmentServiceAsync.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EnrollmentServiceAsync =
        EnrollmentServiceAsyncImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: EnrollmentListParams,
        requestOptions: RequestOptions,
    ): CompletableFuture<EnrollmentListPageAsync> =
        // get /v1/organizations/academy/enrollments
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EnrollmentServiceAsync.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EnrollmentServiceAsync.WithRawResponse =
            EnrollmentServiceAsyncImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<EnrollmentListPageResponse> =
            jsonHandler<EnrollmentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: EnrollmentListParams,
            requestOptions: RequestOptions,
        ): CompletableFuture<HttpResponseFor<EnrollmentListPageAsync>> =
            listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: EnrollmentListParams,
            requestOptions: RequestOptions,
        ): HttpCallAsync<EnrollmentListPageAsync> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "academy", "enrollments")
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
                            EnrollmentListPageAsync.builder()
                                .service(EnrollmentServiceAsyncImpl(clientOptions))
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
