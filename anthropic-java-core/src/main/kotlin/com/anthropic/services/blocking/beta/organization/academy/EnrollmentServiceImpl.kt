package com.anthropic.services.blocking.beta.organization.academy

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
import com.anthropic.core.handlers.errorBodyHandler
import com.anthropic.core.handlers.errorHandler
import com.anthropic.core.handlers.jsonHandler
import com.anthropic.core.http.HttpCall
import com.anthropic.core.http.HttpMethod
import com.anthropic.core.http.HttpRequest
import com.anthropic.core.http.HttpResponse
import com.anthropic.core.http.HttpResponse.Handler
import com.anthropic.core.http.HttpResponseFor
import com.anthropic.core.http.parseable
import com.anthropic.core.opentelemetry.ApiCallClient
import com.anthropic.core.prepare
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPage
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListPageResponse
import com.anthropic.models.beta.organization.academy.enrollments.EnrollmentListParams
import java.util.function.Consumer

class EnrollmentServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    EnrollmentService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): EnrollmentService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): EnrollmentService =
        EnrollmentServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(
        params: EnrollmentListParams,
        requestOptions: RequestOptions,
    ): EnrollmentListPage =
        // get /v1/organizations/academy/enrollments
        withRawResponse.listCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        EnrollmentService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): EnrollmentService.WithRawResponse =
            EnrollmentServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val listHandler: Handler<EnrollmentListPageResponse> =
            jsonHandler<EnrollmentListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: EnrollmentListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<EnrollmentListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: EnrollmentListParams,
            requestOptions: RequestOptions,
        ): HttpCall<EnrollmentListPage> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "academy", "enrollments")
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
                            EnrollmentListPage.builder()
                                .service(EnrollmentServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }
    }
}
