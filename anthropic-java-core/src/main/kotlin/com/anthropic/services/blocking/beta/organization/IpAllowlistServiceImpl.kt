package com.anthropic.services.blocking.beta.organization

import com.anthropic.core.ClientOptions
import com.anthropic.core.RequestOptions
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
import com.anthropic.models.beta.organization.ipallowlist.BetaIpAllowlist
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistRetrieveParams
import com.anthropic.models.beta.organization.ipallowlist.IpAllowlistUpdateParams
import java.util.function.Consumer

class IpAllowlistServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    IpAllowlistService {

    companion object {

        private val DEFAULT_HEADERS =
            Headers.builder().put("anthropic-beta", "admin-ip-allowlist-2026-10-22").build()
    }

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): IpAllowlistService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): IpAllowlistService =
        IpAllowlistServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: IpAllowlistRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaIpAllowlist =
        // get /v1/organizations/ip_allowlist
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: IpAllowlistUpdateParams,
        requestOptions: RequestOptions,
    ): BetaIpAllowlist =
        // post /v1/organizations/ip_allowlist
        withRawResponse.updateCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        IpAllowlistService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): IpAllowlistService.WithRawResponse =
            IpAllowlistServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaIpAllowlist> =
            jsonHandler<BetaIpAllowlist>(clientOptions.jsonMapper)

        override fun retrieve(
            params: IpAllowlistRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaIpAllowlist> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: IpAllowlistRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaIpAllowlist> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "ip_allowlist")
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

        private val updateHandler: Handler<BetaIpAllowlist> =
            jsonHandler<BetaIpAllowlist>(clientOptions.jsonMapper)

        override fun update(
            params: IpAllowlistUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaIpAllowlist> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: IpAllowlistUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaIpAllowlist> {
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "ip_allowlist")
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
