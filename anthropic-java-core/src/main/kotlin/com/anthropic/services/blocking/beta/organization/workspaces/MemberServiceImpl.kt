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
import com.anthropic.models.beta.organization.workspaces.BetaWorkspaceMember
import com.anthropic.models.beta.organization.workspaces.members.MemberAddParams
import com.anthropic.models.beta.organization.workspaces.members.MemberListPage
import com.anthropic.models.beta.organization.workspaces.members.MemberListPageResponse
import com.anthropic.models.beta.organization.workspaces.members.MemberListParams
import com.anthropic.models.beta.organization.workspaces.members.MemberRemoveParams
import com.anthropic.models.beta.organization.workspaces.members.MemberRemoveResponse
import com.anthropic.models.beta.organization.workspaces.members.MemberRetrieveParams
import com.anthropic.models.beta.organization.workspaces.members.MemberUpdateParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class MemberServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    MemberService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): MemberService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemberService =
        MemberServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun retrieve(
        params: MemberRetrieveParams,
        requestOptions: RequestOptions,
    ): BetaWorkspaceMember =
        // get /v1/organizations/workspaces/{workspace_id}/members/{user_id}
        withRawResponse.retrieveCall(params, requestOptions).read()

    override fun update(
        params: MemberUpdateParams,
        requestOptions: RequestOptions,
    ): BetaWorkspaceMember =
        // post /v1/organizations/workspaces/{workspace_id}/members/{user_id}
        withRawResponse.updateCall(params, requestOptions).read()

    override fun list(params: MemberListParams, requestOptions: RequestOptions): MemberListPage =
        // get /v1/organizations/workspaces/{workspace_id}/members
        withRawResponse.listCall(params, requestOptions).read()

    override fun add(params: MemberAddParams, requestOptions: RequestOptions): BetaWorkspaceMember =
        // post /v1/organizations/workspaces/{workspace_id}/members
        withRawResponse.addCall(params, requestOptions).read()

    override fun remove(
        params: MemberRemoveParams,
        requestOptions: RequestOptions,
    ): MemberRemoveResponse =
        // delete /v1/organizations/workspaces/{workspace_id}/members/{user_id}
        withRawResponse.removeCall(params, requestOptions).read()

    class WithRawResponseImpl internal constructor(private val clientOptions: ClientOptions) :
        MemberService.WithRawResponse {

        private val errorHandler: Handler<HttpResponse> =
            errorHandler(errorBodyHandler(clientOptions.jsonMapper))

        override fun withOptions(
            modifier: Consumer<ClientOptions.Builder>
        ): MemberService.WithRawResponse =
            MemberServiceImpl.WithRawResponseImpl(
                clientOptions.toBuilder().apply(modifier::accept).build()
            )

        private val retrieveHandler: Handler<BetaWorkspaceMember> =
            jsonHandler<BetaWorkspaceMember>(clientOptions.jsonMapper)

        override fun retrieve(
            params: MemberRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaWorkspaceMember> = retrieveCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun retrieveCall(
            params: MemberRetrieveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaWorkspaceMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("members")
                    .addPathParam("userId", params._pathParam(1))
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

        private val updateHandler: Handler<BetaWorkspaceMember> =
            jsonHandler<BetaWorkspaceMember>(clientOptions.jsonMapper)

        override fun update(
            params: MemberUpdateParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaWorkspaceMember> = updateCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun updateCall(
            params: MemberUpdateParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaWorkspaceMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("members")
                    .addPathParam("userId", params._pathParam(1))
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

        private val listHandler: Handler<MemberListPageResponse> =
            jsonHandler<MemberListPageResponse>(clientOptions.jsonMapper)

        override fun list(
            params: MemberListParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemberListPage> = listCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun listCall(
            params: MemberListParams,
            requestOptions: RequestOptions,
        ): HttpCall<MemberListPage> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workspaceId", params.workspaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("members")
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
                            MemberListPage.builder()
                                .service(MemberServiceImpl(clientOptions))
                                .params(params)
                                .response(it)
                                .build()
                        }
                }
            }
        }

        private val addHandler: Handler<BetaWorkspaceMember> =
            jsonHandler<BetaWorkspaceMember>(clientOptions.jsonMapper)

        override fun add(
            params: MemberAddParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaWorkspaceMember> = addCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun addCall(
            params: MemberAddParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaWorkspaceMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("workspaceId", params.workspaceId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("members")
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
                        .use { addHandler.handle(it) }
                        .also {
                            if (requestOptions.responseValidation().get()) {
                                it.validate()
                            }
                        }
                        .also {
                            client.recordCreatedId(
                                "anthropic.organization.workspace.member.id",
                                it._userId(),
                            )
                        }
                }
            }
        }

        private val removeHandler: Handler<MemberRemoveResponse> =
            jsonHandler<MemberRemoveResponse>(clientOptions.jsonMapper)

        override fun remove(
            params: MemberRemoveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<MemberRemoveResponse> = removeCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun removeCall(
            params: MemberRemoveParams,
            requestOptions: RequestOptions,
        ): HttpCall<MemberRemoveResponse> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "workspaces")
                    .addPathParam("workspaceId", params._pathParam(0))
                    .addPathSegments("members")
                    .addPathParam("userId", params._pathParam(1))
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
                        .use { removeHandler.handle(it) }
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
