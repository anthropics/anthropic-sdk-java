package com.anthropic.services.blocking.beta.organization.rbacgroups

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
import com.anthropic.models.beta.organization.rbacgroups.members.BetaDeletedRbacGroupMember
import com.anthropic.models.beta.organization.rbacgroups.members.BetaRbacGroupMember
import com.anthropic.models.beta.organization.rbacgroups.members.MemberAddParams
import com.anthropic.models.beta.organization.rbacgroups.members.MemberListPage
import com.anthropic.models.beta.organization.rbacgroups.members.MemberListPageResponse
import com.anthropic.models.beta.organization.rbacgroups.members.MemberListParams
import com.anthropic.models.beta.organization.rbacgroups.members.MemberRemoveParams
import java.util.function.Consumer
import kotlin.jvm.optionals.getOrNull

class MemberServiceImpl internal constructor(private val clientOptions: ClientOptions) :
    MemberService {

    private val withRawResponse by lazy { WithRawResponseImpl(clientOptions) }

    override fun withRawResponse(): MemberService.WithRawResponse = withRawResponse

    override fun withOptions(modifier: Consumer<ClientOptions.Builder>): MemberService =
        MemberServiceImpl(clientOptions.toBuilder().apply(modifier::accept).build())

    override fun list(params: MemberListParams, requestOptions: RequestOptions): MemberListPage =
        // get /v1/organizations/rbac_groups/{rbac_group_id}/members
        withRawResponse.listCall(params, requestOptions).read()

    override fun add(params: MemberAddParams, requestOptions: RequestOptions): BetaRbacGroupMember =
        // post /v1/organizations/rbac_groups/{rbac_group_id}/members
        withRawResponse.addCall(params, requestOptions).read()

    override fun remove(
        params: MemberRemoveParams,
        requestOptions: RequestOptions,
    ): BetaDeletedRbacGroupMember =
        // delete /v1/organizations/rbac_groups/{rbac_group_id}/members/{user_id}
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
            checkRequired("rbacGroupId", params.rbacGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.GET)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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

        private val addHandler: Handler<BetaRbacGroupMember> =
            jsonHandler<BetaRbacGroupMember>(clientOptions.jsonMapper)

        override fun add(
            params: MemberAddParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaRbacGroupMember> = addCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun addCall(
            params: MemberAddParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaRbacGroupMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("rbacGroupId", params.rbacGroupId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.POST)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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
                                "anthropic.organization.rbac_group.member.id",
                                it._userId(),
                            )
                        }
                }
            }
        }

        private val removeHandler: Handler<BetaDeletedRbacGroupMember> =
            jsonHandler<BetaDeletedRbacGroupMember>(clientOptions.jsonMapper)

        override fun remove(
            params: MemberRemoveParams,
            requestOptions: RequestOptions,
        ): HttpResponseFor<BetaDeletedRbacGroupMember> = removeCall(params, requestOptions).send()

        @JvmSynthetic
        internal fun removeCall(
            params: MemberRemoveParams,
            requestOptions: RequestOptions,
        ): HttpCall<BetaDeletedRbacGroupMember> {
            // We check here instead of in the params builder because this can be specified
            // positionally or in the params class.
            checkRequired("userId", params.userId().getOrNull())
            val request =
                HttpRequest.builder()
                    .method(HttpMethod.DELETE)
                    .baseUrl(clientOptions.baseUrl())
                    .addPathSegments("v1", "organizations", "rbac_groups")
                    .addPathParam("rbacGroupId", params._pathParam(0))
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
